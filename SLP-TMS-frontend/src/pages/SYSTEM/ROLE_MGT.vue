<template>
  <v-card flat class="ma-0 pa-0" elevation="3">
    <v-card-title>
      <PageTitle :title="t('roleManagement.title')" />
    </v-card-title>
    <v-form>
      <v-row class="ma-3">
        <v-col cols="12" md="4">
          <v-text-field
            v-model="valueObject.roleName"
            :label="t('roleManagement.roleName')"
            :rules="[rules.required]"
            required
            variant="solo-filled"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="8">
          <v-text-field
            v-model="valueObject.description"
            :label="t('roleManagement.roleDescription')"
            required
            variant="solo-filled"
          ></v-text-field>
        </v-col>
      </v-row>
    </v-form>
    <v-card-actions>
      <v-spacer></v-spacer>
      <v-btn color="secondary" @click="clearForm" variant="flat">{{
        t('roleManagement.clear')
      }}</v-btn>
      <v-btn color="primary" @click="saveItem" variant="flat">{{
        t('roleManagement.save')
      }}</v-btn>
    </v-card-actions>
  </v-card>
  <v-card flat class="ma-0 mt-3 pa-0" elevation="3">
    <template v-slot:text>
      <v-text-field
        v-model="search"
        :label="t('roleManagement.search')"
        prepend-inner-icon="mdi-magnify"
        variant="outlined"
        hide-details
        single-line
      ></v-text-field>
    </template>

    <div class="ma-3">
      <v-data-table
        :headers="headers"
        :items="list"
        :search="search"
        hover
        :loading="loading"
        height="calc(100vh - 620px)"
        class="custom-header"
        v-model:page="page"
        v-model:items-per-page="itemsPerPage"
        :items-per-page-options="itemsPerPageOptions"
        :page-text="t('common.pageText')"
        :items-per-page-text="t('common.itemsPerPageText')"
      >
        <template v-slot:item="{ index, item }">
          <tr @click="setFormData(item)">
            <td class="text-center">{{ index + 1 }}</td>
            <td class="text-center">{{ item.id }}</td>
            <td class="text-center">{{ item.roleName }}</td>
            <td class="text-center">{{ item.description }}</td>
            <td class="text-center">
              <v-btn
                variant="text"
                color="error"
                @click="requestDelete(item)"
                icon="mdi-trash-can-outline"
              ></v-btn>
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
  <v-dialog v-model="dialog" max-width="500">
    <v-card>
      <v-card-title class="headline">{{
        t('roleManagement.update')
      }}</v-card-title>
      <v-card-text>{{ t('roleManagement.updateMessage') }}</v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="green darken-1" text @click="confirmUpdate">{{
          t('roleManagement.confirm')
        }}</v-btn>
        <v-btn color="red darken-1" text @click="dialog = false">{{
          t('roleManagement.cancel')
        }}</v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
  <v-dialog v-model="confirmDelete" max-width="500">
    <v-card>
      <v-card-title class="headline">{{
        t('roleManagement.deleteConfirm')
      }}</v-card-title>
      <v-card-text>{{ t('roleManagement.deleteMessage') }}</v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="green darken-1" text @click="deleteItem">{{
          t('roleManagement.confirm')
        }}</v-btn>
        <v-btn color="red darken-1" text @click="confirmDelete = false">{{
          t('roleManagement.cancel')
        }}</v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>

<script setup>
const api = inject('$api')
import { useAppStore } from '@/stores/app'
import { ref, computed } from 'vue'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()
const useToast = useToastStore()
const appStore = useAppStore()

const list = ref([])

const valueObject = ref({
  id: '',
  roleName: '',
  description: '',
})

const search = ref('')
const dialog = ref(false)
const loading = ref(false)
const confirmDelete = ref(false)
let itemToDelete = null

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

const rules = {
  required: (value) => !!value || t('common.requiredField'),
}

const fetchList = async () => {
  try {
    loading.value = true
    const response = await api.post('/role/list', {})

    if (response.status === 'OK') {
      list.value = Array.isArray(response.data) ? response.data : []
      console.log(list.value)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}
fetchList()

const headers = computed(() => [
  {
    title: t('roleManagement.headers.number'),
    align: 'center',
    key: 'No',
    sortable: true,
  },
  {
    title: t('roleManagement.headers.roleCode'),
    align: 'center',
    key: 'id',
    sortable: true,
  },
  {
    title: t('roleManagement.headers.roleName'),
    align: 'center',
    key: 'roleName',
    sortable: true,
  },
  {
    title: t('roleManagement.headers.roleDescription'),
    align: 'center',
    key: 'description',
    sortable: true,
  },
  {
    title: t('roleManagement.headers.delete'),
    align: 'center',
    key: 'delete',
    sortable: false,
  },
])

const requestDelete = (item) => {
  itemToDelete = item
  confirmDelete.value = true
}

const deleteItem = async () => {
  if (!itemToDelete) return

  try {
    const response = await api.post('/role/delete', {
      id: itemToDelete.id,
    })
    if (response.status === 'OK') {
      useToast.success(t('roleManagement.messages.deleted'))
      fetchList() // 삭제 후 목록을 다시 불러옵니다.
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to delete item')
    useToast.error(t('roleManagement.messages.deleteFailed'))
  } finally {
    confirmDelete.value = false
    itemToDelete = null
  }
}

const toggleUse = (item) => {
  // 사용 여부 변경 로직을 여기에 추가하세요.
  console.log('Toggling use for item:', item)
}

const setFormData = (item) => {
  valueObject.value = { ...item }
}

const clearForm = () => {
  valueObject.value = {
    id: '',
    roleName: '',
    description: '',
  }
}

const saveItem = async () => {
  // 필수값 체크
  if (!valueObject.value.roleName) {
    useToast.error(t('roleManagement.messages.requiredField'))
    return
  }

  try {
    appStore.setProgress(true)
    const response = await api.post('/role/save', valueObject.value)

    if (response.status === 'OK') {
      useToast.success(t('roleManagement.messages.saved'))
      fetchList() // 저장 후 목록을 다시 불러옵니다.
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to save item')
    useToast.error(t('roleManagement.messages.saveFailed'))
  } finally {
    appStore.setProgress(false)
  }
}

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
