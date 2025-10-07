<template>
  <v-row>
    <v-col cols="12">
      <!-- 질문 영역만 표시 -->
      <v-card variant="outlined">
        <v-card-title class="d-flex align-center pa-4 bg-grey-lighten-4">
          <v-chip color="primary" size="small" class="mr-2">Q</v-chip>
          <v-text-field
            :model-value="title"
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
        </v-card-title>

        <v-card-text class="pa-4">
          <CustomEditer
            editorHeight="300"
            :model-value="content"
            @update:model-value="$emit('update:content', $event)"
            class="editor-container"
            :placeholder="$t('board.enterQuestionContent')"
          ></CustomEditer>

          <div v-if="boardAttachYn === 'Y'" class="mt-4 pt-4 border-t">
            <v-file-input
              :model-value="file"
              @update:model-value="$emit('update:file', $event)"
              :label="$t('board.attachedFiles')"
              density="comfortable"
              variant="outlined"
              prepend-icon="mdi-paperclip"
              hide-details
            ></v-file-input>
          </div>
        </v-card-text>
      </v-card>
    </v-col>
  </v-row>
</template>

<script setup>
import { useI18n } from 'vue-i18n'

const { t } = useI18n()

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
</script>

<style scoped>
.editor-container {
  border: 1px solid rgba(0, 0, 0, 0.12);
  border-radius: 4px;
  background-color: white;
  width: 100%;
  overflow: hidden;
}
.border-t {
  border-top: 1px solid rgba(0, 0, 0, 0.12);
}
</style>
