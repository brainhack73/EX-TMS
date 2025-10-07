<template>
  <!-- From date picker -->
  <v-menu
    class="ma-0 pa-0"
    v-model="isMenuOpenFrom"
    :close-on-content-click="false"
    :offset-y="true"
  >
    <template v-slot:activator="{ props }">
      <v-text-field
        v-bind="props"
        :label="fromLabel"
        :class="left"
        :model-value="formattedDateFrom"
        append-inner-icon="mdi-calendar"
        variant="solo-filled"
        density="comfortable"
        readonly
        @click="openDatePicker('from')"
      ></v-text-field>
    </template>
    <!-- style="height: 40px; min-width: 180px; max-width: 180px" -->

    <v-date-picker
      v-model="selectedDateFrom"
      hide-actions
      :id="props.id"
      :color="color"
      v-if="activePicker === 'from'"
      class="date-picker"
    ></v-date-picker>
  </v-menu>
  <span class="mt-2 ml-2 mr-2"> ~ </span>
  <v-menu
    v-model="isMenuOpenTo"
    :close-on-content-click="false"
    :offset-y="true"
  >
    <template v-slot:activator="{ props }">
      <v-text-field
        v-bind="props"
        :class="right"
        :label="toLabel"
        :model-value="formattedDateTo"
        append-inner-icon="mdi-calendar"
        variant="solo-filled"
        density="comfortable"
        readonly
        @click="openDatePicker('to')"
      ></v-text-field>
    </template>

    <v-date-picker
      v-model="selectedDateTo"
      hide-actions
      :id="props.id"
      :color="color"
      v-if="activePicker === 'to'"
      class="date-picker"
    ></v-date-picker>
  </v-menu>
</template>

<script setup>
import { ref, computed, watch, defineProps, defineEmits } from 'vue'

// Props 정의
const props = defineProps([
  'fromLabel',
  'toLabel',
  'color',
  'modelValueFrom',
  'modelValueTo',
  'id',
  'right',
  'left',
])
const emit = defineEmits(['update:modelValueFrom', 'update:modelValueTo'])

const isMenuOpenFrom = ref(false)
const isMenuOpenTo = ref(false)
const selectedDateFrom = ref(
  props.modelValueFrom ? new Date(props.modelValueFrom) : null
)
const selectedDateTo = ref(
  props.modelValueTo ? new Date(props.modelValueTo) : null
)
const activePicker = ref(null)

// 날짜 포맷팅
const formattedDateFrom = computed(() => {
  return selectedDateFrom.value
    ? selectedDateFrom.value.toLocaleDateString('en-CA')
    : ''
})

const formattedDateTo = computed(() => {
  return selectedDateTo.value
    ? selectedDateTo.value.toLocaleDateString('en-CA')
    : ''
})

// Watchers
watch(
  () => props.modelValueFrom,
  (newDate) => {
    selectedDateFrom.value = newDate ? new Date(newDate) : null
  },
  { immediate: true }
)

watch(
  () => props.modelValueTo,
  (newDate) => {
    selectedDateTo.value = newDate ? new Date(newDate) : null
  },
  { immediate: true }
)

watch(selectedDateFrom, (newDate) => {
  emit('update:modelValueFrom', newDate)
})

watch(selectedDateTo, (newDate) => {
  emit('update:modelValueTo', newDate)
})
// 날짜 변경 시 이벤트
// 처리
// const onDateChangeFrom = (newDate) => {
//   selectedDateFrom.value = newDate
//   emit('update:modelValueFrom', newDate.toISOString().split('T')[0])
// }

// const onDateChangeTo = (newDate) => {
//   selectedDateTo.value = newDate
//   emit('update:modelValueTo', newDate.toISOString().split('T')[0])
// }

// 선택기 열기
const openDatePicker = (picker) => {
  activePicker.value = picker
  if (picker === 'from') {
    isMenuOpenFrom.value = true
  } else {
    isMenuOpenTo.value = true
  }
}
</script>

<style>
.date-picker {
  min-width: 300px;
}
.v-overlay__content:has(> .v-date-picker) {
  min-width: auto !important;
}
.v-picker-title {
  padding: 0 !important;
}
</style>
