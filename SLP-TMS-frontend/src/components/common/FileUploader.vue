<template>
  <div>
    <div
      class="drop-zone"
      @dragover.prevent
      @drop.prevent="handleDrop"
      @click="triggerFileInput"
    >
      <input
        ref="fileInput"
        type="file"
        multiple
        accept="*/*"
        class="d-none"
        @change="handleFileChange"
      />
      <div class="text-center py-4">
        <v-icon icon="mdi-cloud-upload" size="large" class="mb-2"></v-icon>
        <div>파일을 여기에 드래그하거나 클릭하여 선택하세요</div>
        <div class="text-caption text-grey mt-1">
          최대 {{ maxFiles }}개 파일 첨부 가능
        </div>
      </div>
    </div>

    <div v-if="uploadedFiles.length > 0" class="mt-2">
      <v-chip
        v-for="(file, index) in uploadedFiles"
        :key="file.name + file.size + file.lastModified"
        class="ma-1"
        closable
        @click:close.stop="removeFile(index)"
      >
        {{ file.name }}
        <span class="text-caption text-grey ml-1"
          >({{ formatFileSize(file.size) }})</span
        >
      </v-chip>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useToastStore } from '@/stores/useToastStore'

const useToast = useToastStore()
const fileInput = ref(null)

const props = defineProps({
  modelValue: {
    type: Array,
    default: () => [],
  },
  maxFiles: {
    type: Number,
    default: 5,
  },
})

const emit = defineEmits(['update:modelValue'])

const uploadedFiles = ref([])

const triggerFileInput = () => {
  fileInput.value.click()
}

const handleFileChange = (event) => {
  const files = Array.from(event.target.files)
  if (files.length > props.maxFiles) {
    useToast.error(`최대 ${props.maxFiles}개의 파일만 업로드할 수 있습니다.`)
    event.target.value = null
    return
  }
  uploadedFiles.value = files
  emit('update:modelValue', files)
  event.target.value = null
}

const handleDrop = (event) => {
  const files = Array.from(event.dataTransfer.files)
  if (files.length > props.maxFiles) {
    useToast.error(`최대 ${props.maxFiles}개의 파일만 업로드할 수 있습니다.`)
    return
  }
  uploadedFiles.value = files
  emit('update:modelValue', files)
}

const removeFile = (index) => {
  console.log(index)
  console.log(uploadedFiles.value)
  uploadedFiles.value.splice(index, 1)
  console.log(uploadedFiles.value)
  emit('update:modelValue', uploadedFiles.value)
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
.drop-zone {
  border: 2px dashed rgba(0, 0, 0, 0.12);
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.drop-zone:hover {
  border-color: rgba(0, 0, 0, 0.24);
  background-color: rgba(0, 0, 0, 0.02);
}
</style>
