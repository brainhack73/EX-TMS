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
        :model-value="formattedDateFrom"
        append-inner-icon="mdi-calendar"
        variant="solo-filled"
        density="comfortable"
        readonly
        hide-details
        :disabled="disabled"
      ></v-text-field>
    </template>
    <!-- style="height: 40px; min-width: 180px; max-width: 180px" -->

    <v-date-picker
      v-model="selectedDateFrom"
      :id="props.id"
      :color="color"
      v-if="isMenuOpenFrom"
      class="date-picker"
    ></v-date-picker>
  </v-menu>
</template>

<script setup>
import { ref, computed, watch, defineProps, defineEmits, onMounted } from 'vue'

// Props 정의
const props = defineProps([
  'fromLabel',
  'color',
  'modelValueFrom',
  'id',
  'right',
  'left',
  'disabled',
])
const emit = defineEmits(['update:modelValueFrom'])

const isMenuOpenFrom = ref(null)
const selectedDateFrom = ref(
  props.modelValueFrom ? new Date(props.modelValueFrom) : null
)

onMounted(() => {
  isMenuOpenFrom.value = true
  isMenuOpenFrom.value = false
})

// 날짜 포맷팅
const formattedDateFrom = computed(() => {
  return selectedDateFrom.value
    ? selectedDateFrom.value.toLocaleDateString('en-CA')
    : ''
})

watch(selectedDateFrom, (newDate) => {
  emit('update:modelValueFrom', newDate)
})

// modelValueFrom 값이 변경될 때마다 확인
watch(
  () => props.modelValueFrom,
  (newValue) => {
    console.log('modelValueFrom changed:', newValue)
    selectedDateFrom.value = newValue
  }
)

const activePicker = ref(null)
// 선택기 열기
const openDatePicker = () => {
  isMenuOpenFrom.value = true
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
