<template>
  <v-row>
    <v-col cols="12">
      <!-- 질문 영역 -->
      <v-card class="mb-4" variant="outlined">
        <v-card-title class="d-flex align-center pa-4 bg-grey-lighten-4">
          <v-chip color="primary" size="small" class="mr-2">Q</v-chip>
          <template v-if="isEditMode">
            <v-text-field
              :model-value="boardItem.title"
              @update:model-value="$emit('update:title', $event)"
              :placeholder="$t('board.enterQuestionTitle')"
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
          </template>
          <template v-else>
            <h2 class="text-h6 font-weight-bold mb-0">{{ boardItem.title }}</h2>
            <v-chip
              v-if="noticeYn === 'Y'"
              color="primary"
              size="small"
              class="ml-2"
            >
              {{ $t('board.notice') }}
            </v-chip>
            <v-spacer></v-spacer>
            <span class="text-caption text-grey">
              {{ formatDate(boardItem.frstRgstDttm) }}
            </span>
          </template>
        </v-card-title>

        <v-card-text class="pa-4">
          <div class="d-flex align-center text-grey mb-4">
            <span class="mr-4"
              >{{ $t('board.author') }}: {{ boardItem.crId }}</span
            >
            <span class="mr-4"
              >{{ $t('board.viewCount') }}: {{ boardItem.viewCnt }}</span
            >
            <v-chip
              :color="boardItem.answerYn === 'Y' ? 'success' : 'warning'"
              size="small"
            >
              {{
                boardItem.answerYn === 'Y'
                  ? $t('board.answerCompleted')
                  : $t('board.answerWaiting')
              }}
            </v-chip>
          </div>

          <div v-if="isEditMode">
            <CustomEditer
              editorHeight="300"
              :model-value="content"
              @update:model-value="$emit('update:content', $event)"
              class="editor-container"
            ></CustomEditer>
          </div>
          <div v-else class="content-view qna-content" v-html="content"></div>

          <div
            v-if="boardAttachYn === 'Y' && attachedFiles.length > 0"
            class="mt-4 pt-4 border-t"
          >
            <div class="d-flex flex-column">
              <div class="d-flex align-center mb-2">
                <v-icon icon="mdi-paperclip" class="mr-2"></v-icon>
                <span class="font-weight-bold">{{
                  $t('board.attachedFiles')
                }}</span>
              </div>
              <v-list class="bg-grey-lighten-4 rounded">
                <v-list-item
                  v-for="(file, index) in attachedFiles"
                  :key="index"
                  class="py-2"
                >
                  <template v-slot:prepend>
                    <v-icon
                      :icon="getFileIcon(file.fileName)"
                      class="mr-2"
                    ></v-icon>
                  </template>
                  <v-list-item-title class="text-body-2">
                    <span class="text-caption"
                      >{{ file.fileName }} ({{
                        formatFileSize(file.size)
                      }})</span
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
            </div>
          </div>
        </v-card-text>
      </v-card>

      <!-- 댓글(답변) 입력 영역 -->
      <v-card v-if="isAdmin" class="mt-4" variant="outlined">
        <v-card-title class="d-flex align-center pa-4 bg-grey-lighten-4">
          <h3 class="text-h6 font-weight-bold mb-0">
            {{ $t('board.writeAnswer') }}
          </h3>
        </v-card-title>

        <v-card-text class="pa-4">
          <div class="mb-4">
            <v-textarea
              :model-value="comment"
              @update:model-value="$emit('update:comment', $event)"
              :placeholder="$t('board.enterAnswer')"
              variant="outlined"
              rows="4"
              auto-grow
              hide-details
            ></v-textarea>
          </div>
          <div class="d-flex justify-end">
            <v-btn
              color="primary"
              @click="$emit('saveComment')"
              :loading="loading"
              :disabled="!comment"
            >
              {{ $t('board.registerAnswer') }}
            </v-btn>
          </div>
        </v-card-text>
      </v-card>

      <!-- 답변 영역 -->
      <v-card variant="outlined" class="mt-4">
        <v-card-title class="d-flex align-center pa-4 bg-grey-lighten-4">
          <v-chip color="success" size="small" class="mr-2">A</v-chip>
          <h3 class="text-h6 font-weight-bold mb-0">
            {{ $t('board.answer') }}
          </h3>
        </v-card-title>

        <v-card-text class="pa-4">
          <div v-if="comments && comments.length > 0">
            <div v-for="(comment, index) in comments" :key="index" class="mb-4">
              <div class="d-flex align-center text-grey mb-2">
                <span class="mr-4"
                  >{{ $t('board.answerer') }}:
                  {{
                    comment.frstRgstUsrId ||
                    comment.crId ||
                    comment.userId ||
                    comment.user ||
                    $t('board.unknown')
                  }}</span
                >
                <span>{{
                  formatDate(
                    comment.frstRgstDttm ||
                      comment.createDate ||
                      comment.createdAt
                  )
                }}</span>
                <v-spacer></v-spacer>
                <v-btn
                  v-if="
                    (comment.frstRgstUsrId ||
                      comment.crId ||
                      comment.userId ||
                      comment.user) === currentUserId || isAdmin
                  "
                  variant="text"
                  color="error"
                  size="small"
                  @click="$emit('deleteComment', comment.id)"
                >
                  {{ $t('common.delete') }}
                </v-btn>
              </div>
              <div
                class="qna-content pa-3 bg-grey-lighten-5 rounded"
                v-html="comment.comment"
              ></div>
            </div>
          </div>
          <div
            v-else-if="boardItem.answerYn !== 'Y'"
            class="text-center pa-8 text-grey"
          >
            {{ $t('board.noAnswerYet') }}
          </div>
        </v-card-text>
      </v-card>
    </v-col>
  </v-row>
</template>

<script setup>
import { ref, inject } from 'vue'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'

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
  isAdmin: {
    type: Boolean,
    default: false,
  },
  file: {
    type: [File, null],
    default: null,
  },
  loading: {
    type: Boolean,
    default: false,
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
  currentUserId: {
    type: String,
    default: '',
  },
})

const emit = defineEmits([
  'update:title',
  'update:content',
  'update:noticeYn',
  'update:file',
  'download',
  'update:comment',
  'saveComment',
  'deleteComment',
])

const formatDate = (date) => {
  return new Date(date).toLocaleString()
}

const formatFileSize = (bytes) => {
  if (bytes === 0) return '0 Bytes'
  const k = 1024
  const sizes = ['Bytes', 'KB', 'MB', 'GB']
  const i = Math.floor(Math.log(bytes) / Math.log(k))
  return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i]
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
.content-view,
.qna-content,
.editor-container {
  max-height: 300px;
  overflow-y: auto;
  overflow-x: auto;
}
.content-view {
  padding: 16px;
  border: 1px solid rgba(0, 0, 0, 0.12);
  border-radius: 4px;
  min-height: 200px;
  background-color: white;
  overflow-x: auto;
}
.qna-content {
  min-height: 200px;
  overflow-x: auto;
}
.editor-container {
  border: 1px solid rgba(0, 0, 0, 0.12);
  border-radius: 4px;
  background-color: white;
  width: 100%;
  overflow: hidden;
  max-height: 300px;
  overflow-y: auto;
  overflow-x: auto;
}
.border-t {
  border-top: 1px solid rgba(0, 0, 0, 0.12);
}
</style>
