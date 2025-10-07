<template>
  <v-select
    :model-value="modelValue"
    @update:model-value="$emit('update:modelValue', $event)"
    :items="codeList"
    :label="label"
    :item-title="(item) => item.codeNm"
    :item-value="(item) => item.code"
    variant="solo-filled"
    density="compact"
    hide-details
    :loading="loading"
  />
</template>

<script setup>
import { ref, onMounted } from 'vue'
const api = inject('$api')
import { useToastStore } from '@/stores/useToastStore'
const useToast = useToastStore()

const props = defineProps({
  modelValue: {
    type: [String, Number],
    default: '',
  },
  label: {
    type: String,
    default: '',
  },
  codeGrp: {
    type: String,
    required: true,
  },
})

const emit = defineEmits(['update:modelValue'])

const codeList = ref([])
const loading = ref(false)

const fetchList = async () => {
  // 필수값 검사

  try {
    const response = await api.post('/CommCode/commCodeDtlList', {
      codeGrp: props.codeGrp,
    })
    if (response.status === 'OK') {
      codeList.value = Array.isArray(response.data?.codeDtlList)
        ? response.data?.codeDtlList
        : []
    }
  } catch (err) {
    console.log('Failed to fetch list')
    useToast.error('데이터 조회에 실패했습니다.')
  } finally {
  }
}

onMounted(() => {
  if (props.codeGrp) {
    fetchList()
  }
})
</script>
