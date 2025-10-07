<template>
  <!-- Login Component -->
  <div class="d-flex justify-center align-center" style="margin-top: -10%">
    <v-col cols="12" sm="3" md="3" xl="2">
      <v-card elevation="16">
        <div class="pa-10">
          <div style="text-align: center" class="mb-10 mt-5">
            <h1>{{ $t('auth.loginTitle') }}</h1>
          </div>
          <span class="ml-0">{{ $t('common.loginRequired') }}</span>
          <v-row class="ma-0 pa-0 mt-5">
            <v-col cols="12" class="ma-0 pa-0">
              <v-row class="ma-0 pa-0">
                <v-col cols="12" class="ma-0 pa-0">
                  <v-text-field
                    :label="$t('common.loginId')"
                    type="text"
                    :rules="userIdRule"
                    v-model="loginForm.username"
                    prepend-inner-icon="mdi-account"
                    hide-details
                    variant="solo-filled"
                  ></v-text-field>
                </v-col>
                <v-col cols="12" class="text-h1 ma-0 pa-0 mt-3">
                  <v-text-field
                    class="ma-0 pa-0"
                    :rules="userPassRule"
                    v-model="loginForm.password"
                    prepend-inner-icon="mdi-lock"
                    hide-details
                    variant="solo-filled"
                    type="password"
                    :label="$t('common.password')"
                    @keyup.enter="getLoginCnt"
                  ></v-text-field>
                </v-col>
                <v-col cols="12" class="ma-0 pa-0">
                  <v-btn
                    @click="getLoginCnt"
                    color="primary"
                    block
                    size="60"
                    class="mt-5 font-weight-bold"
                  >
                    {{ $t('common.login') }}
                  </v-btn>
                </v-col>
                <v-col cols="12" class="ma-0 pa-0">
                  <v-btn
                    @click="openModal"
                    color="secondary"
                    block
                    size="60"
                    class="mt-2 font-weight-bold"
                  >
                    {{ $t('common.signUp') }}
                  </v-btn>
                </v-col>
                <v-col cols="12" class="ma-0 pa-0">
                  <v-btn
                    v-if="companyStore.companyInfo?.comIdYn === 'Y'"
                    @click="openJoinCompanyPopup"
                    color="secondary"
                    block
                    size="60"
                    class="mt-2 font-weight-bold"
                  >
                    {{ $t('common.companySignUp') }}
                  </v-btn>
                </v-col>
              </v-row>
            </v-col>
          </v-row>
        </div>
      </v-card>
    </v-col>
  </div>
  <joinMembershipPopup
    v-if="isModalJoinMembershipOpen"
    :value="isModalJoinMembershipOpen"
    :policy="policy"
    @close="closeModal()"
  />
  <joinCompanyPopup
    v-if="isModalJoinCompanyOpen"
    :value="isModalJoinCompanyOpen"
    @close="closeJoinCompanyModal()"
  />
</template>
<script setup>
import { ref, inject } from 'vue'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'
const { t } = useI18n()
const useToast = useToastStore()
import { useAppStore } from '@/stores/app'
import { useRouter } from 'vue-router'
import JoinMembershipPopup from '@/components/joinMembershipPopup.vue'
import JoinCompanyPopup from '@/components/joinCompanyPopup.vue'
import { useCompanyStore } from '@/stores/companyStore'
const appStore = useAppStore()
const router = useRouter()
const companyStore = useCompanyStore()
const api = inject('$api')
const loginForm = ref({
  username: '',
  password: '',
})
const props = defineProps({
  policy: {
    type: Object,
    required: true,
  },
})

const userIdRule = ref([])
const userPassRule = ref([])
const isModalJoinCompanyOpen = ref(false)
const openJoinCompanyPopup = () => {
  isModalJoinCompanyOpen.value = true
}
const closeJoinCompanyModal = () => {
  isModalJoinCompanyOpen.value = false
}
const isModalJoinMembershipOpen = ref(false)
const openModal = () => {
  //console.log(`Opening modal: ${value}`)
  isModalJoinMembershipOpen.value = true
}
const closeModal = () => {
  //console.log(`Closing modal: ${value}`)
  isModalJoinMembershipOpen.value = false
}
const submitLogin = async () => {
  // let validate = await loginForm.value?.validate()

  try {
    const response = await api.post('/login', loginForm.value)

    if (response.status === 'OK') {
      localStorage.setItem('token', response.data.token)
      localStorage.setItem('siteId', response.data.siteId)
      appStore.setIsLoggedIn(true)
      location.href = '/'
    } else {
      appStore.setIsLoggedIn(false)
      localStorage.clear()
      useToast.error(t('common.checkIdPassword'))
    }
  } catch (error) {
    useToast.error(t('common.checkIdPassword'))
  } finally {
    console.log('loginForm', loginForm.value)
  }
}

const loginCnt = ref(0)
const getLoginCnt = async () => {
  try {
    const response = await api.post('/policy/logincnt', loginForm.value)
    if (response.status === 'OK') {
      loginCnt.value = response.data

      // console.log('loginCnt', loginCnt.value)
      // console.log('props.policy.loginMaxLimit', props.policy.loginMaxLimit)
      if (loginCnt.value >= props.policy.loginMaxLimit) {
        useToast.error(t('common.loginMaxLimitMessage'))
        return
      } else {
        submitLogin()
      }
    }
  } catch (error) {
    useToast.error(t('common.checkIdPassword'))
  } finally {
    console.log('loginForm', loginForm.value)
  }
}
</script>

<style scoped>
.v-input__label {
  font-size: 20px !important; /* 원하는 크기로 조정, !important로 우선순위 지정 */
}
</style>
