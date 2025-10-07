<template>
  <v-col class="d-flex align-center justify-start ma-0 pa-0">
    <v-icon v-if="isCircle" icon="mdi-circle" :color="color"></v-icon>
    <v-icon v-else class="ma-0 pa-0" icon="mdi-square" :color="color"> </v-icon>
    <span class="ml-1 font-weight-bold text-h6">{{ title }}</span>
    <v-spacer v-if="isClear"></v-spacer>
    <v-btn
      v-if="isClear"
      icon="mdi-refresh"
      color="secondary"
      @click="handleInit"
      variant="text"
      size="small"
      class="mr-2"
    >
    </v-btn>
  </v-col>
</template>

<script setup>
const props = defineProps({
  title: {
    type: String,
    required: true,
  },
  color: {
    type: String,
    default: 'primary',
  },
  isCircle: {
    type: Boolean,
    default: false,
  },
  isClear: {
    type: Boolean,
    default: false,
  },
})

const emit = defineEmits(['init'])

const handleInit = () => {
  emit('init') // 부모 컴포넌트의 init 함수 호출
}
</script>
