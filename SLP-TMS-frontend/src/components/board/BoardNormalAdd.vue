<template>
  <v-row>
    <v-col cols="12">
      <v-card variant="outlined">
        <v-card-title class="d-flex align-center pa-4 bg-grey-lighten-4">
          <v-text-field
            :value="title"
            @input="$emit('update:title', $event.target.value)"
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
        </v-card-title>

        <v-card-text class="pa-4">
          <CustomEditer
            editorHeight="500"
            :model-value="content"
            @update:model-value="$emit('update:content', $event)"
            class="editor-container"
            :placeholder="$t('board.enterContent')"
          ></CustomEditer>

          <div v-if="boardAttachYn === 'Y'" class="mt-4 pt-4 border-t">
            <v-file-input
              :model-value="file"
              @update:model-value="handleFileUpdate"
              :label="$t('board.attachedFile1')"
              density="comfortable"
              variant="outlined"
              prepend-icon="mdi-paperclip"
              hide-details
              multiple
              chips
              counter
              show-size
              accept="*/*"
              :clearable="true"
              :hint="
                $t('board.maxFilesHint', {
                  max: MAX_FILES,
                  current: uploadedFiles.length,
                })
              "
              persistent-hint
            ></v-file-input>

            <!-- 업로드된 파일 목록 -->
            <v-list
              v-if="uploadedFiles.length > 0"
              class="bg-grey-lighten-4 rounded mt-2"
            >
              <v-list-item
                v-for="(file, index) in uploadedFiles"
                :key="index"
                class="py-2"
              >
                <template v-slot:prepend>
                  <v-icon icon="mdi-file"></v-icon>
                </template>
                <v-list-item-title class="text-body-2">
                  {{ file.name }}
                  <span class="text-caption text-grey"
                    >({{ formatFileSize(file.size) }})</span
                  >
                </v-list-item-title>
                <template v-slot:append>
                  <v-btn
                    icon="mdi-close"
                    variant="text"
                    size="small"
                    @click="removeFile(index)"
                  ></v-btn>
                </template>
              </v-list-item>
            </v-list>
          </div>
        </v-card-text>
      </v-card>
    </v-col>
  </v-row>
</template>

<script setup>
import { ref } from 'vue'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()
const useToast = useToastStore()

const props = defineProps({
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
  file: {
    type: [File, null],
    default: null,
  },
})

const emit = defineEmits([
  'update:title',
  'update:content',
  'update:noticeYn',
  'update:file',
])

const uploadedFiles = ref([])
const MAX_FILES = 5

const handleFileUpdate = (newFiles) => {
  if (newFiles) {
    // FileList를 배열로 변환
    const filesArray = Array.from(newFiles)

    // 현재 파일 수와 새로 추가될 파일 수의 합이 최대 개수를 초과하는지 확인
    if (uploadedFiles.value.length + filesArray.length > MAX_FILES) {
      useToast.error(t('board.maxFilesExceeded', { max: MAX_FILES }))
      // 초과하는 파일만큼 제거
      const remainingSlots = MAX_FILES - uploadedFiles.value.length
      if (remainingSlots > 0) {
        const validFiles = filesArray.slice(0, remainingSlots)
        uploadedFiles.value = [...uploadedFiles.value, ...validFiles]
        emit('update:file', uploadedFiles.value)
        useToast.info(t('board.filesAdded', { count: remainingSlots }))
      }
      return
    }

    // 기존 파일과 새 파일을 합침
    uploadedFiles.value = [...uploadedFiles.value, ...filesArray]
    emit('update:file', uploadedFiles.value)
  }
}

const removeFile = (index) => {
  uploadedFiles.value.splice(index, 1)
  emit('update:file', [...uploadedFiles.value])
}

const formatFileSize = (bytes) => {
  if (bytes === 0) return '0 Bytes'
  const k = 1024
  const sizes = ['Bytes', 'KB', 'MB', 'GB']
  const i = Math.floor(Math.log(bytes) / Math.log(k))
  return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i]
}
</script>

<style scoped>
.editor-container {
  width: 100%;
  background-color: white;
}
.border-t {
  border-top: 1px solid rgba(0, 0, 0, 0.12);
}
</style>
