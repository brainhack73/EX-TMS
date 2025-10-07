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

        <span class="headline">{{ title }}</span>
      </v-card-title>
      <v-card-text>
        <v-row class="mt-0">
          <v-col cols="3" class="d-flex align-center">
            <v-label
              class="font-weight-bold local-css-in-details"
              style="white-space: normal"
            >
              등록 파일명
            </v-label>
          </v-col>
          <v-col cols="9">
            <v-text-field
              class="mr-1 gl-input-label"
              v-model="setFilename"
              full-width
              hide-details
              readonly
            ></v-text-field>
          </v-col>
        </v-row>
        <v-row>
          <v-col>
            <v-container class="mt-0">
              <DropZone @files-selected="handleFiles"></DropZone>
            </v-container>
          </v-col>
        </v-row>
      </v-card-text>
      <v-card-actions>
        <v-spacer />
        <v-btn
          class="mr-1"
          variant="flat"
          color="primary"
          @click="saveFile"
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
import DropZone from '@/components/DropZone.vue'
import { ref, reactive } from 'vue'
import { useAppStore } from '@/stores/app'
import { useToastStore } from '@/stores/useToastStore'
const useToast = useToastStore()
const api = inject('$api')

const appStore = useAppStore()

const props = defineProps({
  value: {
    type: Boolean,
    default: false,
  },
  title: {
    type: String,
    default: '',
  },
  fileId: {
    type: String,
    default: '',
  },
  id: {
    type: String,
    default: '',
  },
  type: {
    type: String,
    default: '',
  },
  userGbn: {
    type: String,
    default: '',
  },
  siteId: {
    type: String,
    default: '',
  },
  alarmtype: {
    type: String,
    default: '',
  },
})

const isVisible = ref(props.value)
const setFilename = ref(props.fileId)

watch(
  () => props.fileId,
  (newFileId) => {
    setFilename.value = newFileId
  }
)

const closeType = ref('')
const saveFile = async () => {
  try {
    appStore.setProgress(true)
    let params = {
      fileId: setFilename.value,
      type: props.type,
      id: props.id,
      userGbn: props.userGbn,
      siteId: props.siteId,
      mdId: 'testadmin1',
      crId: 'testadmin1',
      alarmUseYn: 'Y',
      alarmtype: props.alarmtype,
    }
    // api 인스턴스를  사용하여 POST 요청
    const response = await api.post('/f1006/saveAlarmInfo', params)

    if (response.status === 'OK') {
      useToast.success('저장되었습니다.')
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
    emit('close', { closeType: closeType.value })
  }
}

const emit = defineEmits(['close', 'submit'])

const close = () => {
  isVisible.value = false
  emit('close')
}

const handleFiles = (files) => {
  if (files.length > 0) {
    setFilename.value = files[0].name
  }
}

watch(props.value, (newValue) => {
  isVisible.value = newValue
})
</script>

<style></style>
