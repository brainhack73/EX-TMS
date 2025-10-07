<template>
  <v-dialog v-model="isVisible" max-width="1000">
    <v-card class="rounded-lg">
      <v-card-title
        class="d-flex justify-space-between align-center pa-2 bg-primary"
        style="min-height: 48px"
      >
        <span class="text-subtitle-1 font-weight-bold text-white">{{
          t('board.boardDtAdd.title')
        }}</span>
        <v-btn
          icon="mdi-close"
          variant="text"
          color="white"
          size="small"
          @click="close"
        ></v-btn>
      </v-card-title>

      <v-card-text class="pa-6">
        <v-row>
          <v-col cols="12" class="d-flex align-center gap-4">
            <v-col cols="4">
              <v-select
                v-model="selectedBoardId"
                :items="appStore.board"
                item-title="boardName"
                item-value="id"
                :label="t('board.boardDtAdd.boardType')"
                density="comfortable"
                variant="outlined"
                hide-details
                class="flex-grow-1"
              >
              </v-select>
            </v-col>
            <v-text-field
              v-model="title"
              :placeholder="t('board.boardDtAdd.enterTitle')"
              density="comfortable"
              variant="outlined"
              hide-details
              class="flex-grow-1"
            ></v-text-field>

            <v-checkbox
              v-if="boardNoticeYn === 'Y'"
              v-model="noticeYn"
              :true-value="'Y'"
              :false-value="'N'"
              :label="t('board.boardDtAdd.noticeYn')"
              density="comfortable"
              hide-details
              color="primary"
            ></v-checkbox>
          </v-col>

          <v-col cols="12" class="mt-4">
            <div class="text-subtitle-2 mb-2">
              {{ t('board.boardDtAdd.content') }}
            </div>
            <CustomEditer
              editorHeight="400"
              editorWidth="952"
              :modelValue="content"
              @update:modelValue="content = $event"
            ></CustomEditer>
          </v-col>

          <v-col v-if="boardAttachYn === 'Y'" cols="12" class="mt-4">
            <div class="text-subtitle-2 mb-2">
              {{ t('board.boardDtAdd.attachment') }}
            </div>
            <FileUploader v-model="uploadedFiles" :max-files="5" />
          </v-col>
        </v-row>
      </v-card-text>

      <v-card-actions class="pa-4 bg-grey-lighten-4">
        <v-spacer />
        <v-btn
          variant="flat"
          color="primary"
          @click="saveList()"
          :loading="appStore.progress"
          >{{ t('common.save') }}</v-btn
        >
        <v-btn
          variant="outlined"
          color="grey-darken-1"
          @click="close"
          class="px-6 ml-2"
          >{{ t('common.close') }}</v-btn
        >
      </v-card-actions>
    </v-card>
  </v-dialog>

  <!-- 
  테이블과 페이징을 사용하는 예시 코드:
  
  <v-data-table
    :headers="tableHeaders"
    :items="boardList"
    :loading="loading"
    :items-per-page="itemsPerPage"
    :page="page"
    :items-per-page-options="itemsPerPageOptions"
    :items-per-page-text="t('board.boardDtAdd.table.pagination.itemsPerPageText')"
    :page-text="t('board.boardDtAdd.table.pagination.pageTextFormat')"
    class="elevation-1"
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
        <div class="text-grey">{{ t('board.boardDtAdd.table.noData') }}</div>
      </div>
    </template>

    <template v-slot:item.noticeYn="{ item }">
      <v-chip
        :color="item.noticeYn === 'Y' ? 'primary' : 'grey'"
        :text="item.noticeYn === 'Y' ? t('board.boardDtAdd.table.headers.noticeYn') : ''"
        size="small"
      ></v-chip>
    </template>

    <template v-slot:item.actions="{ item }">
      <v-btn
        icon="mdi-eye"
        variant="text"
        size="small"
        @click="viewDetail(item)"
        color="primary"
      ></v-btn>
      <v-btn
        icon="mdi-pencil"
        variant="text"
        size="small"
        @click="editItem(item)"
        color="warning"
      ></v-btn>
      <v-btn
        icon="mdi-delete"
        variant="text"
        size="small"
        @click="deleteItem(item)"
        color="error"
      ></v-btn>
    </template>
  </v-data-table>
  -->
</template>

<script setup>
import { ref, reactive, watch, computed, inject } from 'vue'
import { useAppStore } from '@/stores/app'
import { useToastStore } from '@/stores/useToastStore'
import FileUploader from '@/components/common/FileUploader.vue'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()
const useToast = useToastStore()
const api = inject('$api')

const appStore = useAppStore()
const props = defineProps({
  value: {
    type: Boolean,
    default: false,
  },
  boardId: {
    type: Number,
    default: null,
  },
  boardType: {
    type: String,
    default: '',
  },
  boardNoticeYn: {
    type: String,
    default: 'N',
  },
  boardCommentYn: {
    type: String,
    default: 'N',
  },
  boardAttachYn: {
    type: String,
    default: 'N',
  },
})

const isVisible = ref(props.value)
const emit = defineEmits(['close'])
const title = ref('')
const content = ref('')
const noticeYn = ref('N')
const closeType = ref('')
const uploadedFiles = ref([])
const selectedBoardId = ref(null)
const boardNoticeYn = ref(props.boardNoticeYn)
const boardAttachYn = ref(props.boardAttachYn)
const boardCommentYn = ref(props.boardCommentYn)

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

// 테이블 헤더 정의 (부모 컴포넌트에서 사용할 수 있도록)
const tableHeaders = computed(() => [
  {
    title: t('board.boardDtAdd.table.headers.number'),
    key: 'number',
    align: 'center',
    sortable: false,
  },
  {
    title: t('board.boardDtAdd.table.headers.title'),
    key: 'title',
    align: 'start',
    sortable: true,
  },
  {
    title: t('board.boardDtAdd.table.headers.author'),
    key: 'author',
    align: 'center',
    sortable: false,
  },
  {
    title: t('board.boardDtAdd.table.headers.createdDate'),
    key: 'createdDate',
    align: 'center',
    sortable: true,
  },
  {
    title: t('board.boardDtAdd.table.headers.viewCount'),
    key: 'viewCount',
    align: 'center',
    sortable: false,
  },
  {
    title: t('board.boardDtAdd.table.headers.noticeYn'),
    key: 'noticeYn',
    align: 'center',
    sortable: false,
  },
  {
    title: t('board.boardDtAdd.table.headers.actions'),
    key: 'actions',
    align: 'center',
    sortable: false,
  },
])

const initPopup = () => {
  title.value = ''
  content.value = ''
  noticeYn.value = 'N'
  closeType.value = ''
  uploadedFiles.value = []
  selectedBoardId.value = props.boardId
}

const saveList = async () => {
  try {
    // 유효성 검사
    if (!selectedBoardId.value) {
      useToast.error(t('board.boardDtAdd.validation.boardTypeRequired'))
      return
    }
    if (!title.value.trim()) {
      useToast.error(t('board.boardDtAdd.validation.titleRequired'))
      return
    }
    if (!content.value.trim()) {
      useToast.error(t('board.boardDtAdd.validation.contentRequired'))
      return
    }

    appStore.setProgress(true)
    const formData = new FormData()

    // 기본 데이터 추가
    formData.append('upId', appStore.user.userId)
    formData.append('frstUsrId', appStore.user.userId)
    formData.append('boardId', selectedBoardId.value)
    formData.append('boardType', props.boardType)
    formData.append('title', title.value)
    formData.append('cont', content.value)
    formData.append('noticeYn', noticeYn.value)
    formData.append('delYn', 'N')

    // 파일이 있는 경우 추가
    if (uploadedFiles.value && uploadedFiles.value.length > 0) {
      uploadedFiles.value.forEach((fileItem, index) => {
        formData.append(`file[${index}]`, fileItem)
      })
    }

    const response = await api.post('/board/dt/item/save', formData, {
      headers: {
        'Content-Type': 'multipart/form-data',
      },
    })

    if (response.status === 'OK') {
      useToast.success(t('board.boardDtAdd.saveSuccess'))
      closeType.value = 'SUCCESS'
      close()
    } else {
      useToast.error(response.message)
      closeType.value = 'FAIL'
    }
  } catch (err) {
    console.error('게시글 저장 실패:', err)
    useToast.error(t('board.boardDtAdd.saveFailed'))
  } finally {
    appStore.setProgress(false)
  }
}

const close = () => {
  isVisible.value = false
  emit('close', { closeType: closeType.value })
}

watch(
  () => props.value,
  (newValue) => {
    isVisible.value = newValue
    if (newValue) {
      initPopup()
    }
  }
)

watch(
  () => selectedBoardId.value,
  (newId) => {
    const selectedBoard = appStore.board.find((b) => b.id === Number(newId))
    console.log('selectedBoard', selectedBoard)
    if (selectedBoard) {
      boardNoticeYn.value = selectedBoard.noticeYn || 'N'
      boardAttachYn.value = selectedBoard.attachYn || 'N'
      boardCommentYn.value = selectedBoard.commentYn || 'N'
    }
  },
  { immediate: true }
)

watch(
  () => isVisible.value,
  (newValue) => {
    if (!newValue) {
      emit('close', { closeType: closeType.value })
    }
  }
)

// 부모 컴포넌트에서 사용할 수 있도록 export
defineExpose({
  tableHeaders,
  page,
  itemsPerPage,
  itemsPerPageOptions,
})
</script>

<style scoped>
.gap-4 {
  gap: 16px;
}

:deep(.toastui-editor-defaultUI) {
  border: none;
}

:deep(.toastui-editor-toolbar) {
  padding: 8px;
  border-bottom: 1px solid rgba(0, 0, 0, 0.12);
}

:deep(.toastui-editor-main) {
  min-height: 400px;
}

:deep(.toastui-editor-main-container) {
  width: 100% !important;
}

:deep(.toastui-editor) {
  width: 100% !important;
}

:deep(.toastui-editor-md-container) {
  width: 100% !important;
}

:deep(.toastui-editor-ww-container) {
  width: 100% !important;
}

:deep(.file-input-custom) {
  border: 1px solid rgba(0, 0, 0, 0.12);
  border-radius: 4px;
}

:deep(.file-input-custom .v-field__input) {
  padding: 8px;
}

:deep(.file-input-custom .v-field__outline) {
  display: none;
}
</style>
