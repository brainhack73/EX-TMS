<template>
  <v-card class="fill-height">
    <v-card-title class="d-flex justify-space-between align-center">
      <PageTitle :title="t('boardMgt.title')" />
      <v-btn color="primary" prepend-icon="mdi-plus" @click="openAddDialog">
        {{ t('boardMgt.addBoard') }}
      </v-btn>
    </v-card-title>

    <v-card-text>
      <v-data-table
        :headers="boardHeaders"
        :items="boards"
        :search="boardSearch"
        hover
        :loading="loading"
        height="calc(67vh - 0px)"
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

        <template v-slot:item="{ item }">
          <tr @click="editBoard(item)">
            <td class="text-center">{{ item.id }}</td>
            <td class="text-center">{{ item.boardName }}</td>
            <td class="text-center">{{ item.description }}</td>
            <td class="text-center">{{ item.boardType }}</td>
            <td style="text-align: center; vertical-align: middle">
              <v-checkbox
                v-model="item.useYn"
                :true-value="'Y'"
                :false-value="'N'"
                hide-details
                density="compact"
                color="primary"
                @change="handleUseYnChange(item)"
                @click.stop
                class="d-inline-flex justify-center ma-0 pa-0"
              ></v-checkbox>
            </td>
            <td style="text-align: center; vertical-align: middle">
              <v-checkbox
                v-model="item.noticeYn"
                :true-value="'Y'"
                :false-value="'N'"
                hide-details
                density="compact"
                color="primary"
                @change="handleNoticeYnChange(item)"
                @click.stop
                class="d-inline-flex justify-center ma-0 pa-0"
              ></v-checkbox>
            </td>
            <td style="text-align: center; vertical-align: middle">
              <v-checkbox
                v-model="item.commentYn"
                :true-value="'Y'"
                :false-value="'N'"
                hide-details
                density="compact"
                color="primary"
                @change="handleCommentYnChange(item)"
                @click.stop
                class="d-inline-flex justify-center ma-0 pa-0"
              ></v-checkbox>
            </td>
            <td style="text-align: center; vertical-align: middle">
              <v-checkbox
                v-model="item.attachYn"
                :true-value="'Y'"
                :false-value="'N'"
                hide-details
                density="compact"
                color="primary"
                @change="handleAttachYnChange(item)"
                @click.stop
                class="d-inline-flex justify-center ma-0 pa-0"
              ></v-checkbox>
            </td>
            <td class="text-center">{{ formatDate(item.frstRgstDttm) }}</td>
            <td class="text-center">{{ formatDate(item.lstChgDttm) }}</td>
            <td class="text-center">
              <v-btn
                color="error"
                size="large"
                variant="text"
                icon="mdi-trash-can-outline"
                class="mr-4"
                @click.stop="confirmDelete(item)"
              ></v-btn>
            </td>
          </tr>
        </template>
      </v-data-table>
    </v-card-text>
  </v-card>

  <!-- 게시판 추가/수정 다이얼로그 -->
  <v-dialog v-model="dialog" max-width="600">
    <v-card>
      <v-card-title class="text-h5">
        {{ isEdit ? t('boardMgt.editBoard') : t('boardMgt.addBoard') }}
      </v-card-title>
      <v-card-text>
        <v-form ref="form" v-model="valid">
          <v-container>
            <v-row>
              <v-col cols="12">
                <v-text-field
                  v-model="formData.boardName"
                  :label="t('boardMgt.boardName')"
                  :rules="[(v) => !!v || t('boardMgt.boardNameRequired')]"
                  required
                ></v-text-field>
              </v-col>
              <v-col cols="12">
                <v-text-field
                  v-model="formData.description"
                  :label="t('boardMgt.description')"
                ></v-text-field>
              </v-col>
              <v-col cols="12">
                <v-select
                  v-model="formData.boardType"
                  :items="boardTypes"
                  item-title="title"
                  item-value="value"
                  :label="t('boardMgt.boardType')"
                  :rules="[(v) => !!v || t('boardMgt.boardTypeRequired')]"
                  required
                ></v-select>
              </v-col>
              <v-col cols="6">
                <v-checkbox
                  v-model="formData.useYn"
                  :label="t('boardMgt.useYn')"
                  :true-value="'Y'"
                  :false-value="'N'"
                ></v-checkbox>
              </v-col>
              <v-col cols="6">
                <v-checkbox
                  v-model="formData.noticeYn"
                  :label="t('boardMgt.noticeYn')"
                  :true-value="'Y'"
                  :false-value="'N'"
                ></v-checkbox>
              </v-col>
              <v-col cols="6">
                <v-checkbox
                  v-model="formData.commentYn"
                  :label="t('boardMgt.commentYn')"
                  :true-value="'Y'"
                  :false-value="'N'"
                ></v-checkbox>
              </v-col>
              <v-col cols="6">
                <v-checkbox
                  v-model="formData.attachYn"
                  :label="t('boardMgt.attachYn')"
                  :true-value="'Y'"
                  :false-value="'N'"
                ></v-checkbox>
              </v-col>
            </v-row>
          </v-container>
        </v-form>
      </v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="grey-darken-1" variant="flat" @click="dialog = false">
          {{ t('common.cancel') }}
        </v-btn>
        <v-btn
          color="primary"
          variant="flat"
          @click="saveBoard"
          :loading="loading"
          :disabled="!valid"
        >
          {{ t('common.save') }}
        </v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>

  <!-- 삭제 확인 다이얼로그 -->
  <v-dialog v-model="deleteDialog" max-width="400">
    <v-card>
      <v-card-title class="text-h5">
        {{ t('boardMgt.deleteConfirm') }}
      </v-card-title>
      <v-card-text> {{ t('boardMgt.deleteConfirmMessage') }} </v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn
          color="grey-darken-1"
          variant="text"
          @click="deleteDialog = false"
        >
          {{ t('common.cancel') }}
        </v-btn>
        <v-btn
          color="error"
          variant="text"
          @click="deleteBoard"
          :loading="loading"
        >
          {{ t('common.delete') }}
        </v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>

<script setup>
const api = inject('$api')
import { useAppStore } from '@/stores/app'
import { ref, onMounted, computed } from 'vue'
import { formatDate } from '@/utils'
import { useToastStore } from '@/stores/useToastStore'
const useToast = useToastStore()
import { useI18n } from 'vue-i18n'
const { t } = useI18n()
const appStore = useAppStore()

const toast = useToast
const loading = ref(false)
const boards = ref([])
const boardSearch = ref('')
const dialog = ref(false)
const isEdit = ref(false)
const valid = ref(false)
const form = ref(null)
const deleteDialog = ref(false)
const selectedBoard = ref(null)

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

const boardTypes = computed(() => [
  { title: t('boardMgt.boardTypes.BOARD'), value: 'BOARD' },
  { title: t('boardMgt.boardTypes.FAQ'), value: 'FAQ' },
])

const formData = ref({
  uid: null,
  boardName: '',
  description: '',
  boardType: '',
  useYn: 'Y',
  noticeYn: 'N',
  commentYn: 'N',
  attachYn: 'N',
})

const resetForm = () => {
  formData.value = {
    uid: null,
    boardName: '',
    description: '',
    boardType: '',
    useYn: 'Y',
    noticeYn: 'N',
    commentYn: 'N',
    attachYn: 'N',
    delYn: 'N',
  }
  if (form.value) {
    form.value.resetValidation()
  }
}

const openAddDialog = () => {
  isEdit.value = false
  resetForm()
  dialog.value = true
}

const editBoard = (item) => {
  isEdit.value = true
  formData.value = { ...item }
  dialog.value = true
}

const saveBoard = async () => {
  if (!valid.value) return

  try {
    loading.value = true
    const url = '/board/mgt/save'
    const response = await api.post(url, {
      ...formData.value,
      up_dt: new Date(),
    })

    if (response.status === 'OK') {
      toast.success(
        isEdit.value ? t('boardMgt.editSuccess') : t('boardMgt.addSuccess')
      )
      dialog.value = false
      boards.value = Array.isArray(response.data) ? response.data : []
      resetForm()
      // await fetchList()
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.error('게시판 저장 실패', err)
    toast.error(t('boardMgt.saveFailed'))
  } finally {
    loading.value = false
  }
}

const boardHeaders = computed(() => [
  { title: 'ID', key: 'uid', align: 'center', width: '80' },
  { title: t('boardMgt.boardName'), key: 'boardName', align: 'center' },
  { title: t('boardMgt.description'), key: 'description', align: 'center' },
  { title: t('boardMgt.boardType'), key: 'boardType', align: 'center' },
  { title: t('boardMgt.useYn'), key: 'useYn', align: 'center', width: '180' },
  {
    title: t('boardMgt.noticeYn'),
    key: 'noticeYn',
    align: 'center',
    width: '180',
  },
  {
    title: t('boardMgt.commentYn'),
    key: 'commentYn',
    align: 'center',
    width: '180',
  },
  {
    title: t('boardMgt.attachYn'),
    key: 'attachYn',
    align: 'center',
    width: '180',
  },
  {
    title: t('boardMgt.createDate'),
    key: 'frstRgstDttm',
    align: 'center',
    width: '180',
  },
  {
    title: t('boardMgt.modifyDate'),
    key: 'lstChgDttm',
    align: 'center',
    width: '180',
  },
  { title: t('common.delete'), key: 'actions', align: 'center', width: '80' },
])

const fetchList = async () => {
  try {
    loading.value = true
    const response = await api.post('/board/mgt/list', {})

    if (response.status === 'OK') {
      boards.value = Array.isArray(response.data) ? response.data : []
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.error('게시판 목록 조회 실패', err)
    toast.error(t('boardMgt.fetchFailed'))
  } finally {
    loading.value = false
  }
}

const handleUseYnChange = async (item) => {
  try {
    loading.value = true
    const response = await api.post('/board/mgt/save', {
      ...item,
      useYn: item.useYn,
    })

    if (response.status === 'OK') {
      toast.success(t('boardMgt.saveSuccess'))
      await fetchList()
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.error('게시판 수정 실패', err)
    toast.error(t('boardMgt.updateFailed'))
  } finally {
    loading.value = false
  }
}

const handleNoticeYnChange = async (item) => {
  try {
    loading.value = true
    const response = await api.post('/board/mgt/save', {
      ...item,
      noticeYn: item.noticeYn,
    })

    if (response.status === 'OK') {
      toast.success(t('boardMgt.saveSuccess'))
      await fetchList()
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.error('게시판 수정 실패', err)
    toast.error(t('boardMgt.updateFailed'))
  } finally {
    loading.value = false
  }
}

const handleCommentYnChange = async (item) => {
  try {
    loading.value = true
    const response = await api.post('/board/mgt/save', {
      ...item,
      commentYn: item.commentYn,
    })

    if (response.status === 'OK') {
      toast.success(t('boardMgt.saveSuccess'))
      await fetchList()
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.error('게시판 수정 실패', err)
    toast.error(t('boardMgt.updateFailed'))
  } finally {
    loading.value = false
  }
}

const handleAttachYnChange = async (item) => {
  try {
    loading.value = true
    const response = await api.post('/board/mgt/save', {
      ...item,
      attachYn: item.attachYn,
    })

    if (response.status === 'OK') {
      toast.success(t('boardMgt.saveSuccess'))
      await fetchList()
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.error('게시판 수정 실패', err)
    toast.error(t('boardMgt.updateFailed'))
  } finally {
    loading.value = false
  }
}

const confirmDelete = (item) => {
  console.log(item)
  selectedBoard.value = item
  deleteDialog.value = true
}

const deleteBoard = async () => {
  try {
    loading.value = true
    const response = await api.post('/board/mgt/delete', {
      id: selectedBoard.value.id,
    })

    if (response.status === 'OK') {
      toast.success(t('boardMgt.deleteSuccess'))
      deleteDialog.value = false
      await fetchList()
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.error('게시판 삭제 실패', err)
    toast.error(t('boardMgt.deleteFailed'))
  } finally {
    loading.value = false
  }
}

// 초기 데이터 로드
onMounted(() => {
  fetchList()
})
</script>

<style scoped>
.custom-header :deep(th) {
  background-color: rgb(var(--v-theme-primary)) !important;
  color: white !important;
  font-weight: bold !important;
  white-space: nowrap;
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
