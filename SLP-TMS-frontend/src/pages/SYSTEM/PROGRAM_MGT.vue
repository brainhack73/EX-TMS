<template>
  <v-card flat class="ma-0 pa-0" elevation="3">
    <v-card-title>
      <PageTitle :title="t('programMgt.title')" />
    </v-card-title>
    <v-form>
      <v-row class="ma-3">
        <v-col cols="12" md="4">
          <v-text-field
            v-model="prgObject.prgCd"
            :counter="6"
            :maxlength="6"
            :label="t('programMgt.programCode')"
            :rules="[rules.required]"
            required
            variant="solo-filled"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="4">
          <v-text-field
            v-model="prgObject.prgNm"
            :label="t('programMgt.programName')"
            :rules="[rules.required]"
            required
            variant="solo-filled"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="4">
          <v-text-field
            v-model="prgObject.prgDesc"
            :label="t('programMgt.programDescription')"
            required
            variant="solo-filled"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="8">
          <v-text-field
            v-model="prgObject.prgUrl"
            :label="t('programMgt.programUrl')"
            :rules="[rules.required]"
            required
            variant="solo-filled"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="4">
          <v-switch
            v-model="prgObject.isUse"
            color="primary"
            :label="t('programMgt.useStatus')"
            :true-value="'Y'"
            :false-value="'N'"
          ></v-switch>
        </v-col>
      </v-row>
    </v-form>
    <v-card-actions>
      <v-spacer></v-spacer>
      <v-btn color="secondary" @click="clearForm" variant="flat">{{
        t('programMgt.reset')
      }}</v-btn>
      <v-btn color="primary" @click="saveItem" variant="flat">{{
        t('programMgt.save')
      }}</v-btn>
    </v-card-actions>
  </v-card>
  <v-card flat class="mt-3 pa-0" elevation="3">
    <template v-slot:text>
      <v-text-field
        v-model="search"
        :label="t('programMgt.search')"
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
        fixed-header
        :loading="loading"
        height="calc(100vh - 730px)"
        class="custom-header"
        v-model:page="page"
        v-model:items-per-page="itemsPerPage"
        :items-per-page-options="itemsPerPageOptions"
        page-text="{0}-{1} / {2}"
        :items-per-page-text="$t('common.itemsPerPageText')"
      >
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
        <template v-slot:item="{ index, item }">
          <tr @click="setFormData(item)">
            <td class="text-center">{{ index + 1 }}</td>
            <td class="text-center">{{ item.prgCd }}</td>
            <td class="text-center">{{ item.prgNm }}</td>
            <td class="text-center">{{ item.prgUrl }}</td>
            <td class="text-center">
              <v-chip :color="item.isUse === 'Y' ? 'primary' : 'error'">
                {{ item.isUse }}
              </v-chip>
            </td>
            <td class="text-center">{{ formatDate(item.frstRgstDttm) }}</td>
            <td class="text-center">{{ formatDate(item.lstChgDttm) }}</td>
            <td class="text-center">{{ item.remark }}</td>
            <td class="text-center">
              <v-btn
                color="error"
                size="large"
                variant="text"
                icon="mdi-trash-can-outline"
                class="mr-4"
                @click.stop="requestDelete(item)"
              ></v-btn>
            </td>
          </tr>
        </template>
      </v-data-table>
    </div>
  </v-card>
  <v-dialog v-model="dialog" max-width="500">
    <v-card>
      <v-card-title class="headline">{{ t('programMgt.update') }}</v-card-title>
      <v-card-text>{{ t('programMgt.updateConfirmMessage') }}</v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="green darken-1" text @click="confirmUpdate">{{
          t('programMgt.confirm')
        }}</v-btn>
        <v-btn color="red darken-1" text @click="dialog = false">{{
          t('programMgt.cancel')
        }}</v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
  <v-dialog v-model="confirmDelete" max-width="500">
    <v-card>
      <v-card-title class="headline">{{
        t('programMgt.deleteConfirm')
      }}</v-card-title>
      <v-card-text>{{ t('programMgt.deleteConfirmMessage') }}</v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="green darken-1" text @click="deleteItem">{{
          t('programMgt.confirm')
        }}</v-btn>
        <v-btn color="red darken-1" text @click="confirmDelete = false">{{
          t('programMgt.cancel')
        }}</v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>

<script setup>
const api = inject('$api')
import { useAppStore } from '@/stores/app'
import { ref, computed } from 'vue'
import { formatDate } from '@/utils'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()
const useToast = useToastStore()
const appStore = useAppStore()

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

const list = ref([])

const prgObject = ref({
  prg_cd: '',
  prg_nm: '',
  prg_url: '',
  prg_desc: '',
  is_use: '',
})

const search = ref('')
const dialog = ref(false)
const loading = ref(false)
const confirmDelete = ref(false)
let itemToDelete = null

const rules = {
  required: (value) => !!value || t('programMgt.requiredField'),
}

const fetchList = async () => {
  try {
    loading.value = true
    const response = await api.post('/prg/list', {})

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

// 헤더를 computed로 변경하여 반응형으로 만들기
const headers = computed(() => [
  {
    title: 'No',
    align: 'center',
    key: 'No',
    sortable: true,
  },
  {
    title: t('programMgt.programCode'),
    align: 'center',
    key: 'prgCd',
    sortable: true,
  },
  {
    title: t('programMgt.programName'),
    align: 'center',
    key: 'prgNm',
    sortable: true,
  },
  {
    title: t('programMgt.programUrl'),
    align: 'center',
    key: 'prgUrl',
    sortable: true,
  },
  {
    title: t('programMgt.useStatus'),
    align: 'center',
    key: 'isUse',
    sortable: false,
  },
  {
    title: t('programMgt.registrationTime'),
    align: 'center',
    key: 'frstRgstDttm',
    sortable: true,
  },
  {
    title: t('programMgt.modificationTime'),
    align: 'center',
    key: 'lstChgDttm',
    sortable: true,
  },
  {
    title: t('programMgt.remark'),
    align: 'center',
    key: 'remark',
    sortable: false,
  },
  {
    title: t('programMgt.delete'),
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
    const response = await api.post('/prg/delete', {
      prgCd: itemToDelete.prgCd,
    })
    if (response.status === 'OK') {
      useToast.success(t('programMgt.deleteSuccess'))
      fetchList() // 삭제 후 목록을 다시 불러옵니다.
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to delete item')
    useToast.error(t('programMgt.deleteFailed'))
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
  prgObject.value = { ...item }
}

const clearForm = () => {
  prgObject.value = {
    prg_cd: '',
    prg_nm: '',
    prg_url: '',
    prg_desc: '',
    is_use: '',
  }
}

const saveItem = async () => {
  // 필수값 체크
  if (
    !prgObject.value.prgCd ||
    !prgObject.value.prgNm ||
    !prgObject.value.prgUrl
  ) {
    useToast.error(t('programMgt.requiredFieldsMessage'))
    return
  }

  // 프로그램 코드 중복 체크
  const isDuplicate = list.value.some(
    (item) => item.prgCd === prgObject.value.prgCd
  )

  if (isDuplicate) {
    dialog.value = true // 중복 확인 다이얼로그 표시
    return
  }

  if (prgObject.value.isUse !== 'Y') {
    prgObject.value.isUse = 'N'
  }

  await saveData()
}

// 새로운 함수 추가
const saveData = async () => {
  try {
    appStore.setProgress(true)
    const response = await api.post('/prg/save', prgObject.value)

    if (response.status === 'OK') {
      useToast.success(t('programMgt.saveSuccess'))
      fetchList()
      clearForm()
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to save item')
    useToast.error(t('programMgt.saveFailed'))
  } finally {
    appStore.setProgress(false)
  }
}

// 업데이트 확인 시 실행될 함수
const confirmUpdate = async () => {
  dialog.value = false
  await saveData()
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
