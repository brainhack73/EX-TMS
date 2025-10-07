<template>
  <!-- Login Component -->

  <!-- <img
    src="@/assets/background1.jpg"
    style="
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      opacity: 0.8;
    "
  /> -->

  <div class="d-flex justify-center align-center" style="margin-top: 15%">
    <v-col cols="12" sm="3" md="3" xl="2">
      <v-card elevation="16">
        <div class="pa-10">
          <div style="text-align: center" class="mb-10 mt-5">
            <h1>Login...</h1>
          </div>
          <span class="ml-0">로그인 후 이용가능 합니다.</span>
          <v-row class="ma-0 pa-0 mt-5">
            <v-col cols="12" class="ma-0 pa-0">
              <v-row class="ma-0 pa-0">
                <v-col cols="12" class="ma-0 pa-0">
                  <v-text-field
                    label="Login Id"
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
                    label="Password"
                  ></v-text-field>
                </v-col>
                <v-col cols="12" class="ma-0 pa-0">
                  <v-btn
                    @click="submitLogin"
                    color="blue lighten-1 text-capitalize"
                    block
                    size="60"
                    class="mt-10 font-weight-bold"
                  >
                    LOGIN
                  </v-btn>
                </v-col>
                <v-col cols="12" class="ma-0 pa-0">
                  <v-btn
                    @click="openModal"
                    color="secondary"
                    block
                    size="60"
                    class="mt-10 font-weight-bold"
                  >
                    회원가입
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
    @close="closeModal()"
  />
</template>
<script setup>
import { useToastStore } from '@/stores/useToastStore'
const useToast = useToastStore()
import { useAppStore } from '@/stores/app'
import { useRouter } from 'vue-router'
import JoinMembershipPopup from '@/components/joinMembershipPopup.vue'
const Toast = useToast
const appStore = useAppStore()
const router = useRouter()
const loginForm = ref({
  username: '',
  password: '',
})

const userIdRule = ref([])
const userPassRule = ref([])

const api = inject('$api')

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
  // 유효
  const response = await api.post('/login', loginForm.value)
  console.log(response.data)
  if (response.status === 'OK') {
    console.log('response.data', response.data)
    localStorage.setItem('token', response.data.token)
    localStorage.setItem('siteId', response.data.siteId)
    appStore.setIsLoggedIn(true)
    location.href = '/'
  } else {
    appStore.setIsLoggedIn(false)
    localStorage.clear()
    alert(response.data.message)
    Toast.error(response.data.message)
  }
}
</script>

<style scoped>
.v-input__label {
  font-size: 20px !important; /* 원하는 크기로 조정, !important로 우선순위 지정 */
}
</style>
