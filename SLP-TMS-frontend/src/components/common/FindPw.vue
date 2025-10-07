<template>
  <!-- Login Component -->
  <div class="d-flex justify-center align-center" style="margin-top: -10%">
    <v-col cols="12" sm="3" md="3" xl="2">
      <v-card elevation="16">
        <div class="pa-10">
          <div style="text-align: center" class="mb-10 mt-5">
            <h1>{{ $t('common.findPasswordTitle') }}</h1>
          </div>
          <span class="ml-0"
            >{{ $t('common.findPasswordDescription') }}<br
          /></span>
          <span class="ml-0">{{ $t('common.enterInfoBelow') }}</span>
          <v-row class="ma-0 pa-0 mt-5">
            <v-col cols="12" class="ma-0 pa-0">
              <v-row class="ma-0 pa-0">
                <v-col cols="12" class="ma-0 pa-0">
                  <v-text-field
                    :label="$t('common.idEmailLabel')"
                    type="text"
                    :rules="userIdRule"
                    v-model="findPwForm.usrId"
                    prepend-inner-icon="mdi-email-outline"
                    hide-details
                    variant="solo-filled"
                  ></v-text-field>
                </v-col>
                <v-col cols="12" class="text-h1 ma-0 pa-0 mt-3">
                  <v-text-field
                    class="ma-0 pa-0"
                    :rules="userPassRule"
                    v-model="findPwForm.usrNm"
                    prepend-inner-icon="mdi-account"
                    hide-details
                    variant="solo-filled"
                    :label="$t('common.nameLabel')"
                  ></v-text-field>
                </v-col>
                <v-col cols="12" class="ma-0 pa-0">
                  <v-btn
                    @click="sendNewPw"
                    color="primary"
                    block
                    size="60"
                    class="mt-5 font-weight-bold"
                    :loading="loading"
                    :disabled="loading"
                  >
                    <template v-slot:loader>
                      <v-progress-circular
                        indeterminate
                        color="white"
                        size="20"
                      ></v-progress-circular>
                    </template>
                    {{ $t('common.sendPasswordEmailButton') }}
                  </v-btn>
                </v-col>
                <v-row>
                  <v-col cols="6" class="d-flex justify-start">
                    <v-btn
                      variant="text"
                      color="black"
                      width="45%"
                      style="color: black"
                      @click="openFindIdDialog"
                    >
                      <span style="color: red">*</span
                      >{{ $t('common.findIdButton') }}
                    </v-btn>
                  </v-col>
                  <v-col cols="6" class="d-flex justify-start">
                    <v-btn
                      variant="text"
                      color="black"
                      width="45%"
                      style="color: black"
                      @click="openLoginDialog"
                    >
                      <span style="color: red">*</span
                      >{{ $t('common.loginButton') }}
                    </v-btn>
                  </v-col>
                </v-row>
              </v-row>
            </v-col>
          </v-row>
          <div v-if="errorMessage" class="mt-4" style="color: red">
            <p>{{ errorMessage }}</p>
          </div>
        </div>
      </v-card>
    </v-col>
  </div>
</template>
<script setup>
import { ref, inject } from 'vue'
import { useI18n } from 'vue-i18n'
import { useToastStore } from '@/stores/useToastStore'
import { useAppStore } from '@/stores/app'

const { t } = useI18n()
const useToast = useToastStore()
const appStore = useAppStore()

const userIdRule = ref([])
const userPassRule = ref([])
const loading = ref(false) // 로딩 조건
const emit = defineEmits([
  'openFindIdDialog',
  'openLoginDialogAndCloseFindPwDialog',
])
const findPwForm = ref({
  usrId: '',
  usrNm: '',
})
const errorMessage = ref('')

const api = inject('$api')
const openFindIdDialog = () => {
  emit('openFindIdDialog')
}
const openLoginDialog = () => {
  emit('openLoginDialogAndCloseFindPwDialog')
}

const validateEmail = (email) => {
  const re = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
  return re.test(email)
}

const sendNewPw = async () => {
  errorMessage.value = ''
  loading.value = true
  if (!validateEmail(findPwForm.value.usrId)) {
    errorMessage.value = t('common.invalidEmailFormat')
    return
  }

  try {
    const userResponse = await api.post('/user/check/id', findPwForm.value)
    if (!userResponse.data) {
      useToast.error(t('common.userInfoNotExists'))
      return
    }
    useToast.success(t('common.newPasswordEmailSent'))
  } catch (error) {
    useToast.error(t('common.passwordSendError'))
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.v-input__label {
  font-size: 20px !important; /* 원하는 크기로 조정, !important로 우선순위 지정 */
}
</style>
