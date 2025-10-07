<template>
  <v-dialog v-model="isVisible" max-width="500px" persistent>
    <v-card>
      <v-card-title class="d-flex align-start">
        <div
          class="mt-2 mr-2"
          style="
            background: linear-gradient(to right, #0277bd, #01579b);
            height: 14px;
            width: 14px;
          "
        ></div>
        <span class="headline">{{ title + ' 시간 등록' }}</span>
      </v-card-title>
      <v-card-text>
        <v-row>
          <v-col>
            <v-text-field
              v-model="startTime"
              label="시작 시간"
              type="time"
              required
              hint="24시간 형식 (예: 13:00)"
              persistent-hint
              @input="formatTime"
            ></v-text-field>
            <v-text-field
              v-model="endTime"
              label="종료 시간"
              type="time"
              required
              hint="24시간 형식 (예: 18:00)"
              persistent-hint
              @input="formatTime"
            ></v-text-field>
          </v-col>
        </v-row>
      </v-card-text>
      <v-card-actions>
        <v-spacer />
        <v-btn
          class="mr-1"
          variant="flat"
          color="primary"
          @click="fetchSaveUserCharLimitTime"
          style="height: 40px; width: 100px"
          >저장
        </v-btn>
        <v-btn
          variant="flat"
          color="accent"
          @click="close"
          style="height: 40px; width: 100px"
        >
          취소
        </v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>

<script setup>
import { ref, watch, defineEmits, defineProps } from 'vue'
const api = inject('$api')
import { useToastStore } from '@/stores/useToastStore'
const useToast = useToastStore()
import { useAppStore } from '@/stores/app'
const appStore = useAppStore()
const loading = ref(false)
const props = defineProps({
  value: {
    type: Boolean,
    default: false,
  },
  service: {
    type: String,
    default: '',
    required: true,
  },
  siteId: {
    type: String,
    default: '',
    required: true,
  },
  uid: {
    type: String,
    default: '',
    required: true,
  },
  title: {
    type: String,
    default: '',
    required: true,
  },
})

const emit = defineEmits(['close', 'submit'])

const isVisible = ref(props.value)
const startTime = ref('')
const endTime = ref('')

watch(
  () => props.value,
  (newValue) => {
    isVisible.value = newValue
  }
)

const close = () => {
  isVisible.value = false
  emit('close', { closeType: 'close', service: props.service })
}

const submit = () => {
  if (startTime.value && endTime.value) {
    emit('submit', { start: startTime.value, end: endTime.value })
    close()
  }
}

const formatTime = (event) => {
  const inputTime = event.target.value
  const timePattern = /^(?:[01]\d|2[0-3]):?[0-5]\d$/ // 24시간 형식 정규 표현식
  if (!timePattern.test(inputTime)) {
    // 유효하지 않은 입력  초기화
    event.target.value = ''
  }
}

const closeType = ref('')
const fetchSaveUserCharLimitTime = async () => {
  if (startTime.value === '' || endTime.value === '') {
    useToast.error('시간을 입력해주세요')
    return
  }

  try {
    appStore.setProgress(true)
    const params = ref({
      startTime: startTime.value,
      endTime: endTime.value,
      siteId: props.siteId,
      limitType: props.service,
      m030S: props.uid,
      crId: '',
    })

    // api 인스턴스를 사용하여 POST 요청
    const response = await api.post('/f1001/saveLimitTime', params.value)

    if (response.status === 'OK') {
      useToast.success(response.message)
      closeType.value = 'SUCCESS'
    } else {
      useToast.error(response.message)
      closeType.value = 'FAIL'
    }
  } catch (err) {
    console.log(err)
    console.log('Failed to create post')
  } finally {
    appStore.setProgress(false)
    emit('close', { closeType: closeType.value, service: props.service })
  }
}
</script>

<style scoped>
/* 필요시 스타일 추가 */
</style>
