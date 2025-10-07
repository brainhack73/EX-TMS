<template>
  <v-container class="pa-4 pb-4 d-flex align-center justify-center">
    <v-card
      class="drop-zone pb-4"
      elevation="2"
      @dragover.prevent="dragActive = true"
      @dragleave.prevent="dragActive = false"
      @drop.prevent="handleDrop"
      :class="{ 'is-dragover': dragActive }"
    >
      <!-- Hidden file input for file selection -->
      <input
        type="file"
        ref="fileInput"
        class="d-none"
        @change="handleFileSelect"
      />

      <v-icon size="64" color="grey lighten-1">mdi-cloud-upload</v-icon>
      <v-card-text class="text-center">
        <p>파일을 선택하거나 여기에 끌어놓아 주세요.</p>
      </v-card-text>
      <v-btn color="primary" @click="$refs.fileInput.click()">
        파일 선택
      </v-btn>
    </v-card>
  </v-container>
</template>

<script>
export default {
  name: 'DragAndDropUpload',
  data() {
    return {
      dragActive: false,
    }
  },
  methods: {
    handleDrop(event) {
      this.dragActive = false
      const files = event.dataTransfer.files
      if (files.length) {
        this.processFiles(files)
      }
    },
    handleFileSelect(event) {
      const files = event.target.files
      if (files.length) {
        this.processFiles(files)
      }
    },
    processFiles(files) {
      // 파일 처리 로직
      this.$emit('files-selected', files) // 부모 컴포넌트로 파일 전달
    },
  },
}
</script>

<style scoped>
.drop-zone {
  width: 100%;
  max-width: 400px;
  height: 200px;
  border: 2px dashed grey;
  border-radius: 8px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.drop-zone.is-dragover {
  background-color: #f0f0f0;
}
</style>
