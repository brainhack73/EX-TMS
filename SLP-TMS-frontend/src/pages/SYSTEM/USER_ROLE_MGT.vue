<template>
  <v-row class="fill-height">
    <!-- 왼쪽: 사용자 검색 영역 -->
    <v-col cols="6">
      <v-card class="fill-height">
        <v-card-title>
          <PageTitle :title="t('userRoleManagement.title')" />
        </v-card-title>

        <v-text-field
          v-model="userSearch"
          :label="t('userRoleManagement.userSearch')"
          prepend-inner-icon="mdi-magnify"
          variant="outlined"
          hide-details
          single-line
          class="ma-3"
          density="compact"
        ></v-text-field>

        <div class="ma-3">
          <v-data-table
            :headers="userHeaders"
            :items="users"
            :search="userSearch"
            hover
            :loading="loading"
            height="calc(100vh - 395px)"
            class="custom-header"
            v-model:page="page"
            v-model:items-per-page="itemsPerPage"
            :items-per-page-options="itemsPerPageOptions"
            :page-text="`${page}-${Math.min(
              page * itemsPerPage,
              users.length
            )} / ${users.length}`"
            :items-per-page-text="t('common.itemsPerPageText')"
          >
            <template v-slot:item="{ index, item }">
              <tr
                @click="fetchUserRoleList(item)"
                :class="{
                  'selected-row': selectedUser && selectedUser.id === item.id,
                }"
                class="clickable-row"
              >
                <td class="text-center">{{ index + 1 }}</td>
                <td class="text-center">{{ item.id }}</td>
                <td class="text-center">{{ item?.m070User?.siteId }}</td>
                <td class="text-center">{{ item.userId }}</td>
                <td class="text-center">{{ item?.m070User?.accntUser }}</td>
                <td class="text-center">{{ formatDate(item.frstRgstDttm) }}</td>
              </tr>
            </template>
            <template v-slot:no-data>
              <div
                class="text-center py-4"
                style="width: 100%; position: absolute; left: 0; right: 0"
              >
                <v-icon
                  icon="mdi-alert-circle-outline"
                  color="grey"
                  size="large"
                  class="mb-2"
                ></v-icon>
                <div class="text-grey">{{ t('common.noData') }}</div>
              </div>
            </template>
          </v-data-table>
        </div>
      </v-card>
    </v-col>

    <!-- 오른쪽: 권한 관리 영역 -->
    <v-col cols="6">
      <v-card class="fill-height">
        <v-card-title>
          <PageTitle :title="t('userRoleManagement.roleGrant')" />
        </v-card-title>

        <v-text-field
          v-model="roleSearch"
          :label="t('userRoleManagement.roleSearch')"
          prepend-inner-icon="mdi-magnify"
          variant="outlined"
          hide-details
          single-line
          class="ma-3"
          density="compact"
        ></v-text-field>

        <div class="ma-3">
          <v-data-table
            :headers="roleHeaders"
            :items="allRoles"
            :search="roleSearch"
            hover
            :loading="loading2"
            class="custom-header"
            v-model:page="rolePage"
            v-model:items-per-page="roleItemsPerPage"
            :items-per-page-options="roleItemsPerPageOptions"
            :page-text="`${rolePage}-${Math.min(
              rolePage * roleItemsPerPage,
              allRoles.length
            )} / ${allRoles.length}`"
            :items-per-page-text="t('common.itemsPerPageText')"
          >
            <template v-slot:item="{ item }">
              <tr @click="searchRole(item)">
                <td class="text-center">{{ item.id }}</td>
                <td class="text-center">{{ item.roleName }}</td>
                <td class="text-center">{{ item.description }}</td>
                <td style="text-align: center; vertical-align: middle">
                  <v-checkbox
                    v-model="item.useYn"
                    :true-value="'Y'"
                    :false-value="'N'"
                    hide-details
                    density="compact"
                    @change="handleUseYnChange(item)"
                    @click.stop
                    class="d-inline-flex justify-center ma-0 pa-0"
                  ></v-checkbox>
                </td>
              </tr>
            </template>
            <template v-slot:no-data>
              <div
                class="text-center py-4"
                style="width: 100%; position: absolute; left: 0; right: 0"
              >
                <v-icon
                  icon="mdi-alert-circle-outline"
                  color="grey"
                  size="large"
                  class="mb-2"
                ></v-icon>
                <div class="text-grey">{{ t('common.noData') }}</div>
              </div>
            </template>
          </v-data-table>
        </div>
      </v-card>
    </v-col>
  </v-row>
</template>

<script setup>
const api = inject('$api')
import { useAppStore } from '@/stores/app'
import { ref, onMounted, computed } from 'vue'
import { formatDate } from '@/utils'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()
const useToast = useToastStore()
const appStore = useAppStore()

const toast = useToast
const loading = ref(false)
const loading2 = ref(false)
const users = ref([])
const allRoles = ref([])
const userSearch = ref('')
const roleSearch = ref('')

const selectedUser = ref(null)
const roles = ref([])

// 페이징 관련 변수
const page = ref(1)
const itemsPerPage = ref(10)
const itemsPerPageOptions = computed(() => [
  { value: 5, title: '5' },
  { value: 10, title: '10' },
  { value: 20, title: '20' },
  { value: 50, title: '50' },
  { value: -1, title: t('common.itemsPerPageAllText') },
])

const rolePage = ref(1)
const roleItemsPerPage = ref(10)
const roleItemsPerPageOptions = computed(() => [
  { value: 5, title: '5' },
  { value: 10, title: '10' },
  { value: 20, title: '20' },
  { value: 50, title: '50' },
  { value: -1, title: t('common.itemsPerPageAllText') },
])

const userHeaders = computed(() => [
  {
    title: t('userRoleManagement.userHeaders.number'),
    key: 'index',
    align: 'center',
    width: '80',
  },
  {
    title: t('userRoleManagement.userHeaders.uid'),
    key: 'id',
    align: 'center',
    width: '120',
  },
  {
    title: t('userRoleManagement.userHeaders.site'),
    key: 'siteId',
    align: 'center',
    width: '120',
  },
  {
    title: t('userRoleManagement.userHeaders.userId'),
    key: 'userId',
    align: 'center',
  },
  {
    title: t('userRoleManagement.userHeaders.name'),
    key: 'accntUser',
    align: 'center',
  },
  {
    title: t('userRoleManagement.userHeaders.createDate'),
    key: 'frstRgstDttm',
    align: 'center',
  },
])

const roleHeaders = computed(() => [
  {
    title: t('userRoleManagement.roleHeaders.roleId'),
    key: 'id',
    align: 'center',
    width: '120',
  },
  {
    title: t('userRoleManagement.roleHeaders.roleName'),
    key: 'roleName',
    align: 'center',
  },
  {
    title: t('userRoleManagement.roleHeaders.description'),
    key: 'description',
    align: 'center',
  },
  {
    title: t('userRoleManagement.roleHeaders.useYn'),
    key: 'useYn',
    align: 'center',
  },
])

const fetchList = async () => {
  try {
    loading.value = true
    const response = await api.post('/user/list', {})

    if (response.status === 'OK') {
      users.value = Array.isArray(response.data) ? response.data : []
      console.log(users.value)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}

const fetchAllRoleList = async () => {
  try {
    loading.value = true
    const response = await api.post('/role/list', {})

    if (response.status === 'OK') {
      allRoles.value = Array.isArray(response.data) ? response.data : []
      console.log(allRoles.value)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}

const fetchUserRoleList = async (item) => {
  try {
    loading.value = true
    selectedUser.value = item
    const response = await api.post('/user/role/list', { userUid: item.id })

    if (response.status === 'OK') {
      roles.value = Array.isArray(response.data) ? response.data : []
      allRoles.value.forEach((role) => {
        role.useYn = roles.value.some((r) => {
          return r.roleId === role.id
        })
          ? 'Y'
          : 'N'
      })
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}

const handleUseYnChange = async (item) => {
  try {
    loading2.value = true
    const param = {
      userUid: selectedUser.value.id,
      roleId: item.id,
      uid: item?.uid,
    }
    console.log('##### ', param)
    const response = await api.post('/user/role/save', param)

    if (response.status === 'OK') {
      roles.value = Array.isArray(response.data) ? response.data : []
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading2.value = false
  }
}

const searchRole = (item) => {
  // 권한 검색 기능 구현 (필요시 확장)
  console.log('Searching role:', item)
}

// 초기 데이터 로드
onMounted(() => {
  fetchList()
  fetchAllRoleList()
})

// width 클래스를 위한 CSS 변수 추가
</script>

<style scoped>
.custom-header :deep(th) {
  background-color: rgb(var(--v-theme-primary)) !important;
  color: white !important;
  font-weight: bold !important;
}

/* hover 효과도 같이 적용하고 싶다면 */
.custom-header :deep(th:hover) {
  background-color: rgba(var(--v-theme-primary), 0.7) !important;
  transition: background-color 0.3s;
}

/* 정렬 아이콘 색상도 맞춰줍니다 */
.custom-header :deep(.v-data-table-header__sort-icon) {
  color: white !important;
}

/* 테이블 셀 말줄임표 스타일 추가 */
.custom-header :deep(td) {
  max-width: 0;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

/* 특정 컬럼에 대해 다른 너비 설정 */
.custom-header :deep(td:nth-child(1)) {
  /* 번호 컬럼 */
  max-width: 80px;
}

.custom-header :deep(td:nth-child(2)) {
  /* UID 컬럼 */
  max-width: 120px;
}

.custom-header :deep(td:nth-child(3)) {
  /* 사이트 컬럼 */
  max-width: 120px;
}

.custom-header :deep(td:nth-child(4)) {
  /* 사용자명 컬럼 */
  max-width: 150px;
}

.custom-header :deep(td:nth-child(5)) {
  /* 이름 컬럼 */
  max-width: 100px;
}

.custom-header :deep(td:nth-child(6)) {
  /* 생성일 컬럼 */
  max-width: 120px;
}

/* 체크박스 컬럼은 말줄임표 적용하지 않음 */
.custom-header :deep(td:nth-child(4)) {
  max-width: none;
  overflow: visible;
  text-overflow: clip;
  white-space: normal;
}

/* 클릭 가능한 로우 스타일 */
.clickable-row {
  cursor: pointer;
  transition: background-color 0.2s ease;
}

.clickable-row:hover {
  background-color: rgba(var(--v-theme-primary), 0.1) !important;
}

/* 선택된 로우 스타일 */
.selected-row {
  background-color: rgba(var(--v-theme-primary), 0.2) !important;
  border-left: 4px solid rgb(var(--v-theme-primary)) !important;
  font-weight: 500;
}

.selected-row:hover {
  background-color: rgba(var(--v-theme-primary), 0.25) !important;
}

/* 선택된 로우의 텍스트 색상 */
.selected-row td {
  color: rgb(var(--v-theme-primary)) !important;
}
</style>
