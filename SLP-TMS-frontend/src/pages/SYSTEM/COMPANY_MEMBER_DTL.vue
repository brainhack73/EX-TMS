<template>
  <v-dialog v-model="isVisible" max-width="50%" persistent>
    <v-card class="bg-white pa-3">
      <v-card-title class="d-flex align-center justify-start bg-primary">
        <span class="ml-1 font-weight-bold text-h6">{{
          $t('companyMemberDtl.title')
        }}</span>
        <v-spacer></v-spacer>
        <v-icon
          class="ma-0 pa-0"
          icon="mdi-close"
          @click="close"
          color="white"
        ></v-icon>
      </v-card-title>
      <v-row>
        <v-col cols="4">
          <v-card-title>
            <div color="primary" class="d-flex justify-space-between pa-0 pb-0">
              <v-icon
                class="ma-0 pa-0"
                icon="mdi-square"
                color="primary"
              ></v-icon>
              <v-label class="text-h6 font-weight-bold">{{
                $t('companyMemberDtl.userInfo')
              }}</v-label>
              <v-spacer></v-spacer>
            </div>
          </v-card-title>
          <v-card-text class="bg-white">
            <v-row class="mx-auto">
              <v-col cols="12">
                <v-text-field
                  v-model="memberInfo.usrNm"
                  :label="$t('companyMemberDtl.userName')"
                  :placeholder="$t('companyMemberDtl.userNamePlaceholder')"
                  style="font-weight: 1000"
                  variant="outlined"
                  readonly
                >
                </v-text-field>
              </v-col>
              <v-col cols="12">
                <v-text-field
                  ref="emailField"
                  v-model="memberInfo.usrEmail"
                  :label="$t('companyMemberDtl.idEmail')"
                  prepend-inner-icon="mdi-email-outline"
                  variant="outlined"
                  :placeholder="$t('companyMemberDtl.idEmailPlaceholder')"
                  style="font-weight: 1000"
                  readonly
                >
                </v-text-field>
              </v-col>
              <v-col cols="12">
                <v-text-field
                  v-model="memberInfo.usrHhpNo"
                  :label="$t('companyMemberDtl.mobileNumber')"
                  style="font-weight: 1000"
                  variant="outlined"
                  readonly
                >
                </v-text-field>
              </v-col>
              <v-col cols="12">
                <v-text-field
                  v-model="memberInfo.rgtAprvlDttm"
                  :label="$t('companyMemberDtl.registrationDate')"
                  style="font-weight: 1000"
                  variant="outlined"
                  readonly
                >
                </v-text-field>
              </v-col>
              <v-col cols="12">
                <v-text-field
                  v-model="memberInfo.lstLginDttm"
                  :label="$t('companyMemberDtl.recentLogin')"
                  style="font-weight: 1000"
                  variant="outlined"
                  readonly
                >
                </v-text-field>
              </v-col>
              <v-col cols="12">
                <v-text-field
                  v-model="memberInfo.usrStCdNm"
                  :label="$t('companyMemberDtl.status')"
                  style="font-weight: 1000"
                  variant="outlined"
                  readonly
                >
                </v-text-field>
              </v-col>
              <v-col cols="12">
                <v-text-field
                  v-model="memberInfo.comNm"
                  :label="$t('companyMemberDtl.companyName')"
                  style="font-weight: 1000"
                  variant="outlined"
                  readonly
                >
                </v-text-field>
              </v-col>
              <v-col cols="12">
                <v-text-field
                  v-model="memberInfo.admYn"
                  :label="$t('companyMemberDtl.adminYn')"
                  style="font-weight: 1000"
                  variant="outlined"
                  readonly
                >
                </v-text-field>
              </v-col>
            </v-row>
          </v-card-text>
        </v-col>
        <v-col cols="8">
          <v-card-title>
            <div color="primary" class="d-flex justify-space-between pa-0 pb-0">
              <v-icon
                class="ma-0 pa-0"
                icon="mdi-square"
                color="primary"
              ></v-icon>
              <v-label class="text-h6 font-weight-bold">{{
                $t('companyMemberDtl.roleGrant')
              }}</v-label>
              <v-spacer></v-spacer>
            </div>
          </v-card-title>
          <v-card-text class="bg-white"
            ><v-text-field
              v-model="roleSearch"
              :label="$t('companyMemberDtl.roleSearch')"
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
                :loading="loading"
                height="calc(78vh - 380px)"
                class="custom-header"
                items-per-page="-1"
                v-model:page="page"
                v-model:items-per-page="itemsPerPage"
                :items-per-page-options="itemsPerPageOptions"
                :page-text="$t('common.pageTextFormat')"
                :items-per-page-text="$t('common.itemsPerPageText')"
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
                    <div class="text-grey">{{ $t('common.noData') }}</div>
                  </div>
                </template>
              </v-data-table>
            </div>
          </v-card-text>
        </v-col>
        <v-row class="mb-3 mr-3">
          <v-spacer></v-spacer>
          <v-btn
            class="mr-3"
            color="secondary"
            @click="close"
            style="height: 35px; width: 80px"
            >{{ $t('companyMemberDtl.cancel') }}</v-btn
          >
        </v-row>
      </v-row>
    </v-card>
  </v-dialog>
</template>

<script setup>
import { defineProps, defineEmits, ref, watch, computed, inject } from 'vue'
import { useAppStore } from '@/stores/app'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()
const useToast = useToastStore()
const api = inject('$api')
const appStore = useAppStore()
const emit = defineEmits(['update:value', 'close'])
const roleSearch = ref('')
const bizList = ref([])
const memberInfo = ref({
  usrNm: '',
  usrEmail: '',
  usrHhpNo: '',
  rgtAprvlDttm: '',
  lstLginDttm: '',
  usrStCdNm: '',
  comNm: '',
  admYn: '',
})

// 페이징 관련 변수
const page = ref(1)
const itemsPerPage = ref(10) // 기본값
const itemsPerPageOptions = computed(() => [
  { value: 5, title: '5' },
  { value: 10, title: '10' },
  { value: 20, title: '20' },
  { value: 50, title: '50' },
  { value: -1, title: t('common.itemsPerPageAllText') },
])

// 반응형 테이블 헤더
const roleHeaders = computed(() => [
  {
    title: t('companyMemberDtl.roleId'),
    key: 'id',
    align: 'center',
    width: '120',
  },
  { title: t('companyMemberDtl.roleName'), key: 'roleName', align: 'center' },
  {
    title: t('companyMemberDtl.roleDescription'),
    key: 'description',
    align: 'center',
  },
  { title: t('companyMemberDtl.useYn'), key: 'useYn', align: 'center' },
])

/*저장시 필요한 데이터 */
/*회사명 팝업 로딩및 팝업 체크 펑션*/

const loading = ref(false)

const emailField = ref(null)
const allRoles = ref([])

const selectedUser = ref(null)
const roles = ref([])
const props = defineProps({
  value: {
    type: Boolean,
    default: false,
  },
  member: {
    type: Object,
    default: () => ({}),
  },
})
const fetchAllRoleList = async () => {
  try {
    loading.value = true
    const response = await api.post('/role/list', {})

    if (response.status === 'OK') {
      allRoles.value = Array.isArray(response.data) ? response.data : []
      console.log(allRoles.value)
      await fetchUserRoleList(memberInfo.value)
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
    console.log('item : ', item)
    loading.value = true
    selectedUser.value = item
    const response = await api.post('/user/role/list', {
      userUid: item.uid,
    })

    if (response.status === 'OK') {
      console.log('response.data : ', response.data)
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
    console.error('Error fetching user role list:', err)
  } finally {
    loading.value = false
  }
}
const handleUseYnChange = async (item) => {
  try {
    loading.value = true
    console.log('item : ', item)
    const param = {
      userUid: selectedUser.value.uid,
      roleId: item.id,
      uid: item?.uid,
    }
    console.log('##### ', param)
    const response = await api.post('/user/role/save', param)

    if (response.status === 'OK') {
      roles.value = Array.isArray(response.data) ? response.data : []
      useToast.success(t('companyMemberDtl.roleGrantComplete'))
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}

/*팝업 비/활성화 체크 */
const isVisible = ref(props.value)
watch(
  () => props.value,
  (newValue) => {
    console.log('newValue props: ', newValue)
    isVisible.value = newValue //
    console.log('props.member : ', props.member)
    memberInfo.value = props.member
    console.log('memberInfo.value : ', memberInfo.value)
    fetchAllRoleList()
  }
)

const close = () => {
  isVisible.value = false
  emit('close')
}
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
  /* ID 컬럼 */
  max-width: 80px;
}

.custom-header :deep(td:nth-child(2)) {
  /* 게시판명 컬럼 */
  max-width: 150px;
}

.custom-header :deep(td:nth-child(3)) {
  /* 설명 컬럼 */
  max-width: 200px;
}

.custom-header :deep(td:nth-child(4)) {
  /* 타입 컬럼 */
  max-width: 100px;
}

/* 체크박스 컬럼은 말줄임표 적용하지 않음 */
.custom-header :deep(td:nth-child(5)),
.custom-header :deep(td:nth-child(6)),
.custom-header :deep(td:nth-child(7)),
.custom-header :deep(td:nth-child(8)) {
  max-width: none;
  overflow: visible;
  text-overflow: clip;
  white-space: normal;
}

/* 날짜 컬럼 */
.custom-header :deep(td:nth-child(9)),
.custom-header :deep(td:nth-child(10)) {
  max-width: 180px;
}

/* 삭제 버튼 컬럼 */
.custom-header :deep(td:nth-child(11)) {
  max-width: 80px;
}
</style>
