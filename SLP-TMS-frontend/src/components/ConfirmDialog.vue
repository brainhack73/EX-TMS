<template>
  <v-dialog v-model="isVisible" max-width="550px" persistent>
    <v-card min-height="250px">
      <div>
        <PageTitle :title="title" class="bg-primary pa-2" color="white" />
      </div>

      <v-card-text>
        <p class="text-h6">{{ message }}</p>
      </v-card-text>
      <v-card-actions>
        <v-spacer />
        <v-btn
          class="mr-2"
          variant="flat"
          color="primary"
          @click="confirmAction"
          style="height: 40px; width: 80px"
          >{{ confirmText }}
        </v-btn>
        <v-btn
          variant="flat"
          color="error"
          @click="cancelAction"
          style="height: 40px; width: 80px"
          >{{ cancelText }}
        </v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>

<script setup>
import { ref, watch, defineEmits, defineProps } from 'vue'

const props = defineProps({
  value: {
    type: Boolean,
    default: false,
  },
  title: {
    type: String,
    default: '확인',
  },
  message: {
    type: String,
    default: '정말로 이 작업을 수행하시겠습니까?',
  },
  confirmText: {
    type: String,
    default: '확인',
  },
  cancelText: {
    type: String,
    default: '취소',
  },
  confirmFunction: {
    type: Function,
    default: null,
  },
  cancelFunction: {
    type: Function,
    default: null,
  },
})

const emit = defineEmits(['close', 'confirm'])

const isVisible = ref(props.value)

watch(
  () => props.value,
  (newValue) => {
    isVisible.value = newValue
  }
)

const confirmAction = () => {
  if (props.confirmFunction) {
    props.confirmFunction() // 수정: props에서 함수 호출
  }
  emit('confirm')
  isVisible.value = false
}

const cancelAction = () => {
  if (props.cancelFunction) {
    props.cancelFunction() // 수정: props에서 함수 호출
  }
  emit('close')
  isVisible.value = false
}
</script>

<style scoped>
/* 필요시 스타일 추가 */
</style>
