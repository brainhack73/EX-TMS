<template>
  <v-row class="d-flex align-center no-gutters">
    <!-- From date picker -->
    <v-col cols="12" md="5">
      <!-- cols 속성 변경 -->
      <v-menu
        v-model="isMenuOpenFrom"
        :close-on-content-click="false"
        :offset-y="true"
      >
        <template v-slot:activator="{ props }">
          <v-text-field
            v-bind="props"
            :label="label"
            :model-value="formattedDateFrom"
            append-inner-icon="mdi-calendar"
            readonly
            @click="openDatePicker('from')"
          ></v-text-field>
        </template>

        <v-date-picker
          locale="ko"
          v-model="selectedDateFrom"
          hide-actions
          :color="color"
          v-if="activePicker === 'from'"
          @input="onDateChangeFrom"
          class="date-picker"
        ></v-date-picker>
      </v-menu>
    </v-col>

    <!-- Separator -->
    <v-col cols="auto" class="d-flex align-center">
      <label class="mb-4"> ~ </label>
    </v-col>

    <!-- To date picker -->
    <v-col cols="12" md="5">
      <!-- cols 속성 변경 -->
      <v-menu
        v-model="isMenuOpenTo"
        :close-on-content-click="false"
        :offset-y="true"
      >
        <template v-slot:activator="{ props }">
          <v-text-field
            v-bind="props"
            :label="label"
            :model-value="formattedDateTo"
            append-inner-icon="mdi-calendar"
            readonly
            @click="openDatePicker('to')"
          ></v-text-field>
        </template>

        <v-date-picker
          locale="ko"
          v-model="selectedDateTo"
          hide-actions
          :color="color"
          v-if="activePicker === 'to'"
          @input="onDateChangeTo"
          class="date-picker"
        ></v-date-picker>
      </v-menu>
    </v-col>
  </v-row>
</template>

<script setup>
import { ref, computed, watch, defineProps, defineEmits } from 'vue'

// Props 정의
const props = defineProps(['label', 'color', 'modelValueFrom', 'modelValueTo'])
const emit = defineEmits(['update:modelValueFrom', 'update:modelValueTo'])

const isMenuOpenTo = ref(false)

const isMenuOpenFrom = ref(false)
const selectedDateFrom = ref(props.modelValueFrom)
const selectedDateTo = ref(props.modelValueTo)
const activePicker = ref(null) // 현재 활성화된 날짜 선택기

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
    selectedDateFrom.value = newDate
  }
)

watch(
  () => props.modelValueTo,
  (newDate) => {
    selectedDateTo.value = newDate
  }
)

// 날짜 변경 시 이벤트 처리
const onDateChangeFrom = (newDate) => {
  selectedDateFrom.value = newDate
  emit('update:modelValueFrom', newDate) // 즉시 부모로 이벤트 전달
}

const onDateChangeTo = (newDate) => {
  selectedDateTo.value = newDate
  emit('update:modelValueTo', newDate) // 즉시 부모로 이벤트 전달
}

// 선택기 열기
const openDatePicker = (picker) => {
  activePicker.value = picker // 활성 선택기 설정

  if (picker == 'from') {
    isMenuOpenFrom.value = true // 메뉴 열기
  } else {
    isMenuOpenTo.value = true // 메뉴 열기
  }
}
</script>

<style>
.date-picker {
  min-width: 300px; /* 원하는 너비 설정 */
}
.v-overlay__content:has(> .v-date-picker) {
  min-width: auto !important;
}
.v-picker-title {
  padding: 0 !important;
}
</style>
