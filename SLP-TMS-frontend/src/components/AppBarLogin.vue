<template>
  <v-app-bar :elevation="1" color="#ffffff" style="height: 70px">
    <template v-slot:prepend>
      <!--<v-app-bar-nav-icon @click="toggleSidebar"></v-app-bar-nav-icon>-->
      <!-- <v-app-bar-title class="v-app-bar-title__content"> -->
      <router-link to="/" class="mr-15">
        <!-- {{ appStore.title }} -->
        <img
          :src="logo"
          alt="Logo"
          style="height: 54px; margin-left: 15px; margin-top: 7px"
        />
      </router-link>
      <!-- </v-app-bar-title> -->
    </template>

    <div class="d-flex align-center mr-4 mt-2">
      <v-img
        :src="koreaFlag"
        alt="Korean"
        class="flag-btn"
        :class="{ inactive: selectedLang !== 'ko' }"
        width="32"
        height="32"
        cover
        @click="selectLang('ko')"
      />
      <v-img
        :src="americaFlag"
        alt="English"
        class="flag-btn"
        :class="{ inactive: selectedLang !== 'en' }"
        width="32"
        height="32"
        cover
        @click="selectLang('en')"
      />
    </div>
  </v-app-bar>
  <v-dialog v-model="logoutDialog" max-width="400">
    <v-card>
      <v-card-title>로그아웃</v-card-title>
      <v-card-text> 로그아웃 하시겠습니까? </v-card-text>
      <v-card-actions>
        <v-btn @click="logoutDialog = false">취소</v-btn>
        <v-btn @click="logout">로그아웃</v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>

<script setup>
import { useAppStore } from '../stores/app'
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { setLocale, getCurrentLocale } from '../plugins/i18n'
import logo from '@/assets/images/logo.jpg'
import americaFlag from '@/assets/americaFlag.png'
import koreaFlag from '@/assets/koreaFlag.png'

const appStore = useAppStore()
const router = useRouter()
const { locale } = useI18n()

console.log(appStore.title)

//const logoutDialog = ref(false)
const toggleSidebar = () => {
  appStore.toggleSidebar()
}

const openNotice = () => {
  router.push('/system/board_list?boardId=1')
}

/*const logout = () => {
  logoutDialog.value = false
  localStorage.clear()
  location.href = '/login/manage_login'
}*/

const selectedLang = ref(getCurrentLocale())

const selectLang = (lang) => {
  selectedLang.value = lang
  setLocale(lang)
  locale.value = lang
}
</script>
<style>
.v-app-bar-title__content {
  width: 210px !important;
}

.v-toolbar__prepend {
  width: 250px !important;
}

.flag-btn {
  border-radius: 50%;
  margin-left: 8px;
  cursor: pointer;
  transition: filter 0.2s ease, opacity 0.2s ease;
  opacity: 1;
}
.flag-btn:first-child {
  margin-left: 0;
}

.flag-btn.inactive {
  opacity: 0.4;
  filter: grayscale(100%);
}

.notice-wrapper {
  display: flex;
  align-items: center;
  margin-top: 7px;
  transition: all 0.3s ease;
}

/* PC 기본 위치 유지 */
.notice-text {
  margin-left: 4px;
  font-size: 14px;
}

.notice-bell .v-icon {
  font-size: 20px;
}

/* 모바일/태블릿: 텍스트 숨기고 종 아이콘 태극기 왼쪽으로 이동 */
@media (max-width: 1023px) {
  .notice-text {
    display: none;
  }

  .notice-wrapper {
    position: absolute;
    right: 90px; /* 태극기 영역과 간격 조정 */
    top: 9px;
  }

  .notice-bell .v-icon {
    font-size: 22px;
  }
}
</style>
