<template>
  <!-- Login Component -->
  <div class="d-flex justify-center align-center" style="margin-top: -10%">
    <v-col cols="12" sm="3" md="3" xl="2">
      <v-card elevation="16">
        <div class="pa-10">
          <div style="text-align: center" class="mb-10 mt-5">
            <h1>{{ $t('common.findId') }}</h1>
          </div>
          <span class="ml-0">{{ $t('common.findIdDescription') }}<br /></span>
          <span class="ml-0">{{ $t('common.enterInfoBelow') }}</span>
          <v-row class="ma-0 pa-0 mt-5">
            <v-col cols="12" class="ma-0 pa-0">
              <v-row class="ma-0 pa-0">
                <v-col cols="12" class="ma-0 pa-0">
                  <v-text-field
                    :label="$t('common.name')"
                    type="text"
                    :rules="userIdRule"
                    v-model="findIdInfoForm.usrNm"
                    prepend-inner-icon="mdi-account"
                    hide-details
                    variant="solo-filled"
                  ></v-text-field>
                </v-col>
                <v-col cols="12" class="text-h1 ma-0 pa-0 mt-3">
                  <v-text-field
                    class="ma-0 pa-0"
                    :rules="userPassRule"
                    v-model="findIdInfoForm.usrHhpNo"
                    prepend-inner-icon="mdi-phone"
                    hide-details
                    variant="solo-filled"
                    :label="$t('common.mobileNumber')"
                  ></v-text-field>
                </v-col>
                <v-col cols="12" class="ma-0 pa-0">
                  <v-btn
                    color="primary"
                    block
                    size="60"
                    class="mt-5 font-weight-bold"
                    @click="findIdData"
                  >
                    {{ $t('common.enter') }}
                  </v-btn>
                </v-col>
                <v-col
                  cols="12"
                  class="ma-0 pa-0"
                  v-if="foundId && !errorMessage"
                >
                  <v-btn
                    color="success"
                    block
                    size="60"
                    class="mt-3 font-weight-bold"
                    @click="sendNewPassword"
                    :loading="isSendingPassword"
                  >
                    {{ $t('common.sendNewPassword') }}
                  </v-btn>
                </v-col>
                <v-row>
                  <v-col cols="6" class="d-flex justify-start">
                    <v-btn
                      variant="text"
                      color="black"
                      width="45%"
                      style="color: black"
                      @click="openLoginDialog"
                    >
                      <span style="color: red">* </span>{{ $t('common.login') }}
                    </v-btn>
                  </v-col>
                  <v-col cols="6" class="d-flex justify-start">
                    <v-btn
                      variant="text"
                      color="black"
                      width="45%"
                      style="color: black"
                      @click="fnFindPwDialog"
                    >
                      <span style="color: red">* </span
                      >{{ $t('common.findPassword') }}
                    </v-btn>
                  </v-col>
                </v-row>
              </v-row>
            </v-col>
          </v-row>
          <!-- 아이디 또는 에러 메시지를 표시할 영역 -->
          <v-col cols="12" class="ma-0 pa-0 mt-3">
            <div v-if="errorMessage" class="error-message">
              <v-alert
                type="error"
                variant="tonal"
                density="compact"
                class="mb-0"
              >
                {{ errorMessage }}
              </v-alert>
            </div>
            <div v-if="foundId && !errorMessage" class="found-id-container">
              <v-alert
                type="success"
                variant="tonal"
                density="compact"
                class="mb-0"
              >
                <div class="d-flex align-center">
                  <span class="font-weight-bold mr-2"
                    >{{ $t('common.id') }}:</span
                  >
                  <span>{{ foundId }}</span>
                </div>
              </v-alert>
            </div>
          </v-col>
        </div>
      </v-card>
    </v-col>
  </div>
</template>
<script setup>
import { useToastStore } from '@/stores/useToastStore'
const useToast = useToastStore()
import { useAppStore } from '@/stores/app'
import { ref, computed } from 'vue'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()

const loading = ref(false) // 로딩 조건
const userIdRule = ref([
  (v) => !!v || t('common.enterName'),
  (v) => v.length >= 2 || t('common.nameMinLength'),
])
const userPassRule = ref([
  (v) => !!v || t('common.enterMobileNumber'),
  (v) =>
    /^01([0|1|6|7|8|9])-?([0-9]{3,4})-?([0-9]{4})$/.test(v) ||
    t('common.invalidPhoneFormat'),
])
const errorMessage = ref('')
const api = inject('$api')
const emit = defineEmits([
  'openFindPwDialog',
  'openLoginDialogAndCloseFindIdDialog',
])
const findIdInfoForm = ref({
  usrNm: '',
  usrHhpNo: '',
})
const foundId = ref('')
const isSendingPassword = ref(false)

const fnFindPwDialog = () => {
  console.log('findPw')
  emit('closeFindIdDialog')
}
const openLoginDialog = () => {
  emit('openLoginDialogAndCloseFindIdDialog')
}
const findIdData = async () => {
  try {
    loading.value = true
    // 입력값 검증
    if (!findIdInfoForm.value.usrNm || !findIdInfoForm.value.usrHhpNo) {
      errorMessage.value = t('common.enterNameAndMobile')
      return
    }

    // 전화번호 형식 검증
    const phoneRegex = /^01([0|1|6|7|8|9])-?([0-9]{3,4})-?([0-9]{4})$/
    if (!phoneRegex.test(findIdInfoForm.value.usrHhpNo)) {
      errorMessage.value = t('common.invalidPhoneFormat')
      return
    }

    const response = await api.post('/user/find/id', findIdInfoForm.value)

    if (!response.data || !Array.isArray(response.data)) {
      errorMessage.value = t('common.invalidServerResponse')
      return
    }

    if (response.data.length === 0) {
      errorMessage.value = t('common.noMatchingId')
      foundId.value = ''
    } else if (response.data.length > 1) {
      errorMessage.value = t('common.multipleIdsFound')
      foundId.value = ''
    } else {
      errorMessage.value = ''
      foundId.value = response.data[0].id.usrId
      useToast.success(t('common.idFound'))
    }
  } catch (error) {
    console.error('아이디 찾기 실패:', error)
    errorMessage.value = t('common.serverError')
    foundId.value = ''
  } finally {
    loading.value = false
  }
}

// 임의의 패스워드 생성 함수
const generateRandomPassword = () => {
  const length = 12 // 패스워드 길이
  const charset =
    'abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*'
  let password = ''

  // 최소 1개 이상의 대문자, 소문자, 숫자, 특수문자를 포함하도록 보장
  password += 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'[Math.floor(Math.random() * 26)] // 대문자
  password += 'abcdefghijklmnopqrstuvwxyz'[Math.floor(Math.random() * 26)] // 소문자
  password += '0123456789'[Math.floor(Math.random() * 10)] // 숫자
  password += '!@#$%^&*'[Math.floor(Math.random() * 8)] // 특수문자

  // 나머지 길이만큼 랜덤 문자 추가
  for (let i = password.length; i < length; i++) {
    password += charset[Math.floor(Math.random() * charset.length)]
  }

  // 패스워드 문자 순서 섞기
  return password
    .split('')
    .sort(() => Math.random() - 0.5)
    .join('')
}

const sendNewPassword = async () => {
  try {
    isSendingPassword.value = true
    const newPassword = generateRandomPassword()

    const response = await api.post('/user/update/password', {
      usrId: foundId.value,
      usrHhpNo: findIdInfoForm.value.usrHhpNo,
      newPassword: newPassword,
    })

    if (response.status === 'OK') {
      useToast.success(t('common.newPasswordSent'))
    } else {
      errorMessage.value = response.message || t('common.passwordSendFailed')
    }
  } catch (error) {
    console.error('비밀번호 전송 실패:', error)
    errorMessage.value = t('common.passwordSendError')
  } finally {
    isSendingPassword.value = false
  }
}
</script>

<style scoped>
.v-input__label {
  font-size: 20px !important; /* 원하는 크기로 조정, !important로 우선순위 지정 */
}

.error-message {
  color: #ff5252;
  font-size: 14px;
}

.found-id-container {
  background-color: #f5f5f5;
  border-radius: 4px;
  padding: 8px;
}

.found-id-container span {
  font-size: 16px;
}
</style>
