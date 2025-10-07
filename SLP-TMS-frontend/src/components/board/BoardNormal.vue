<template>
  <v-row>
    <!-- 게시글 영역 -->
    <v-col cols="8">
      <v-row>
        <v-col cols="12">
          <!-- 보기 모드 헤더 정보 -->
          <div v-if="!isEditMode" class="d-flex flex-column mb-4">
            <div class="d-flex align-center mb-2">
              <h2 class="text-h6 font-weight-bold mb-0">{{ title }}</h2>
              <v-chip v-if="noticeYn" color="primary" size="small" class="ml-2">
                {{ $t('board.notice') }}
              </v-chip>
            </div>
            <div class="d-flex align-center text-grey">
              <span class="mr-4"
                >{{ $t('board.author') }}: {{ boardItem.crId }}</span
              >
              <span class="mr-4"
                >{{ $t('board.viewCount') }}: {{ boardItem.viewCnt }}</span
              >
              <!-- <span class="mr-4">추천수: {{ boardItem.likeCnt }}</span> -->
              <span>{{ formatDate(boardItem.frstRgstDttm) }}</span>
              <v-spacer></v-spacer>
              <v-btn
                :color="likeYn === 'Y' ? 'primary' : 'grey'"
                variant="text"
                class="ml-2"
                @click="$emit('like', likeYn === 'Y')"
              >
                <v-icon
                  :icon="
                    likeYn === 'Y' ? 'mdi-thumb-up' : 'mdi-thumb-up-outline'
                  "
                  class="mr-1"
                ></v-icon>
                {{ $t('board.recommend') }}
              </v-btn>
            </div>
            <v-divider :class="isEditMode ? 'my-4' : ''"></v-divider>
          </div>

          <!-- 수정 모드 제목 입력 -->
          <div v-else class="d-flex align-center gap-4">
            <v-text-field
              :model-value="title"
              @update:model-value="$emit('update:title', $event)"
              :placeholder="$t('board.enterTitle')"
              density="comfortable"
              variant="outlined"
              hide-details
              class="flex-grow-1"
            ></v-text-field>

            <v-checkbox
              v-if="boardNoticeYn === 'Y'"
              :model-value="noticeYn"
              @update:model-value="$emit('update:noticeYn', $event)"
              :true-value="'Y'"
              :false-value="'N'"
              :label="$t('board.notice')"
              density="comfortable"
              hide-details
              color="primary"
              class="ml-4"
            ></v-checkbox>
          </div>
        </v-col>

        <v-col cols="12" class="mt-4">
          <CustomEditer
            v-if="isEditMode"
            editorHeight="500"
            :model-value="content"
            @update:model-value="$emit('update:content', $event)"
            class="editor-container"
          ></CustomEditer>
          <div v-else class="content-view" v-html="content"></div>
        </v-col>

        <v-col cols="12" class="mt-4">
          <v-divider class="mb-4" />
          <div class="d-flex flex-column">
            <div class="d-flex align-center mb-2">
              <v-icon icon="mdi-paperclip" class="mr-2"></v-icon>
              <span class="font-weight-bold">{{
                $t('board.attachedFiles')
              }}</span>
            </div>
            <v-list
              v-if="boardAttachYn === 'Y' && attachedFiles.length > 0"
              class="bg-grey-lighten-4 rounded"
            >
              <v-list-item
                v-for="(file, index) in attachedFiles"
                :key="index"
                class="py-2"
              >
                <template v-slot:prepend>
                  <!-- <v-icon
                    :icon="getFileIcon(file.fileName)"
                    class="mr-2"
                  ></v-icon> -->
                </template>
                <v-list-item-title class="text-body-2">
                  <span class="text-caption"
                    >{{ file.fileName }} ({{ formatFileSize(file.size) }})</span
                  >
                </v-list-item-title>
                <template v-slot:append>
                  <v-btn
                    variant="text"
                    color="primary"
                    size="small"
                    @click="downloadFile(file.fileKey, file.fileName)"
                  >
                    {{ $t('common.download') }}
                  </v-btn>
                </template>
              </v-list-item>
            </v-list>
            <v-list v-else class="bg-grey-lighten-4 rounded">
              <v-list-item>
                <v-list-item-title>
                  {{ $t('board.noAttachedFiles') }}
                </v-list-item-title>
              </v-list-item>
            </v-list>
          </div>
        </v-col>
      </v-row>
    </v-col>

    <!-- 댓글 영역 -->
    <v-col cols="4" class="border-l" style="min-height: 920px">
      <div class="d-flex flex-column mb-4">
        <v-textarea
          :model-value="comment"
          @update:model-value="$emit('update:comment', $event)"
          :placeholder="$t('board.enterComment')"
          density="comfortable"
          variant="outlined"
          hide-details
          rows="3"
          class="mb-2 comment-textarea"
          no-resize
        ></v-textarea>
        <div class="d-flex justify-end">
          <v-btn
            color="primary"
            variant="flat"
            @click="$emit('saveComment')"
            :loading="loading"
            size="small"
          >
            {{ $t('common.registerComment') }}
          </v-btn>
        </div>
      </div>

      <div class="comment-list" style="overflow-y: auto">
        <v-card
          v-for="(item, index) in comments"
          :key="index"
          class="mb-3"
          variant="outlined"
        >
          <v-card-text class="pa-3">
            <div class="d-flex align-center mb-2">
              <v-avatar color="primary" size="36" class="mr-2">
                <span class="text-white">{{
                  item.userId ? item.userId.charAt(0) : '?'
                }}</span>
              </v-avatar>
              <div class="flex-grow-1">
                <div class="d-flex align-center">
                  <span class="font-weight-bold">{{
                    item.userId || $t('board.unknown')
                  }}</span>
                  <v-spacer></v-spacer>
                  <span class="text-caption text-grey">
                    {{ item.frstRgstDttm ? formatDate(item.frstRgstDttm) : '' }}
                  </span>
                </div>
              </div>
            </div>
            <div class="comment-content pl-10">
              {{ item.comment || '' }}
            </div>
          </v-card-text>
          <v-card-actions class="pa-0">
            <v-spacer></v-spacer>
            <v-btn
              v-if="item.userId === currentUserId"
              icon="mdi-delete-outline"
              variant="text"
              color="grey"
              size="x-small"
              density="comfortable"
              class="mr-1"
              @click="$emit('deleteComment', item.id)"
            ></v-btn>
          </v-card-actions>
        </v-card>
      </div>
    </v-col>
  </v-row>
</template>

<script setup>
import { ref } from 'vue'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'
import { inject } from 'vue'

const { t } = useI18n()
const useToast = useToastStore()
const api = inject('$api')

const props = defineProps({
  boardItem: {
    type: Object,
    required: true,
  },
  title: {
    type: String,
    required: true,
  },
  content: {
    type: String,
    required: true,
  },
  noticeYn: {
    type: String,
    default: 'N',
  },
  boardNoticeYn: {
    type: String,
    default: 'N',
  },
  boardAttachYn: {
    type: String,
    default: 'N',
  },
  isEditMode: {
    type: Boolean,
    default: false,
  },
  newAttachedFile: {
    type: [File, null],
    default: null,
  },
  attachedFiles: {
    type: Array,
    default: () => [],
  },
  comment: {
    type: String,
    default: '',
  },
  comments: {
    type: Array,
    default: () => [],
  },
  loading: {
    type: Boolean,
    default: false,
  },
  currentUserId: {
    type: String,
    required: true,
  },
  likeYn: {
    type: String,
    default: 'N',
  },
})

const emit = defineEmits([
  'update:title',
  'update:content',
  'update:noticeYn',
  'update:newAttachedFile',
  'update:comment',
  'like',
  'download',
  'saveComment',
  'deleteComment',
])

const newAttachedFiles = ref([])
const MAX_FILES = 5

const handleFileUpdate = (newFiles) => {
  if (newFiles) {
    // FileList를 배열로 변환
    const filesArray = Array.from(newFiles)

    // 현재 파일 수와 새로 추가될 파일 수의 합이 최대 개수를 초과하는지 확인
    if (newAttachedFiles.value.length + filesArray.length > MAX_FILES) {
      useToast.error(t('board.maxFilesExceeded', { max: MAX_FILES }))
      // 초과하는 파일만큼 제거
      const remainingSlots = MAX_FILES - newAttachedFiles.value.length
      if (remainingSlots > 0) {
        const validFiles = filesArray.slice(0, remainingSlots)
        newAttachedFiles.value = [...newAttachedFiles.value, ...validFiles]
        emit('update:newAttachedFile', newAttachedFiles.value)
        useToast.info(t('board.filesAdded', { count: remainingSlots }))
      }
      return
    }

    // 기존 파일과 새 파일을 합침
    newAttachedFiles.value = [...newAttachedFiles.value, ...filesArray]
    emit('update:newAttachedFile', newAttachedFiles.value)
  }
}

const removeFile = (index) => {
  newAttachedFiles.value.splice(index, 1)
  emit('update:newAttachedFile', [...newAttachedFiles.value])
}

const formatFileSize = (bytes) => {
  if (bytes === 0) return '0 Bytes'
  const k = 1024
  const sizes = ['Bytes', 'KB', 'MB', 'GB']
  const i = Math.floor(Math.log(bytes) / Math.log(k))
  return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i]
}

const formatDate = (date) => {
  return new Date(date).toLocaleString()
}

const getFileIcon = (fileName) => {
  const extension = fileName.split('.').pop().toLowerCase()
  const iconMap = {
    pdf: 'mdi-file-pdf-box',
    doc: 'mdi-file-word',
    docx: 'mdi-file-word',
    xls: 'mdi-file-excel',
    xlsx: 'mdi-file-excel',
    ppt: 'mdi-file-powerpoint',
    pptx: 'mdi-file-powerpoint',
    jpg: 'mdi-file-image',
    jpeg: 'mdi-file-image',
    png: 'mdi-file-image',
    gif: 'mdi-file-image',
    zip: 'mdi-zip-box',
    rar: 'mdi-zip-box',
    txt: 'mdi-file-document',
  }
  return iconMap[extension] || 'mdi-file'
}

const downloadFile = async (fileKey, fileName) => {
  try {
    const response = await api.get(`/fapi/download/${fileKey}`, {
      responseType: 'blob',
      headers: {
        Accept: 'application/octet-stream',
      },
    })

    // Blob URL 생성 및 다운로드
    const url = window.URL.createObjectURL(new Blob([response]))
    const link = document.createElement('a')
    link.href = url
    link.setAttribute('download', fileName)
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
    window.URL.revokeObjectURL(url)
  } catch (error) {
    console.error('파일 다운로드 중 오류 발생:', error)
    useToast.error(t('board.downloadFailed'))
  }
}
</script>

<style scoped>
.border-l {
  border-left: 1px solid rgba(0, 0, 0, 0.12);
}
.comment-content {
  white-space: pre-wrap;
  word-break: break-word;
}
.content-view {
  padding: 0;
  min-height: 500px;
  background-color: white;
  margin: 0;
  max-height: 500px;
  overflow: auto;
}

/* content-view 내부 이미지 스타일 */
.content-view img {
  max-width: 100%;
  max-height: 400px;
  display: block;
  margin: 16px auto;
  object-fit: contain;
}

.comment-textarea :deep(.v-field__input) {
  max-height: 100px !important;
  overflow-y: auto !important;
}
.editor-container {
  border: 1px solid rgba(0, 0, 0, 0.12);
  border-radius: 4px;
  background-color: white;
  width: 100%;
  overflow: hidden;
}
:deep(.toastui-editor-contents) {
  padding: 16px;
  margin: 0;
}

:deep(.toastui-editor-defaultUI) {
  border: none !important;
  margin: 0 !important;
  padding: 0 !important;
}

:deep(.toastui-editor-toolbar) {
  display: none !important;
}

:deep(.toastui-editor-main) {
  margin: 0 !important;
}

:deep(.toastui-editor-main-container) {
  width: 100% !important;
  margin: 0 !important;
}

:deep(.toastui-editor) {
  width: 100% !important;
  margin: 0 !important;
}

:deep(.toastui-editor-md-container) {
  width: 100% !important;
  margin: 0 !important;
}

:deep(.toastui-editor-ww-container) {
  width: 100% !important;
  margin: 0 !important;
}
</style>
