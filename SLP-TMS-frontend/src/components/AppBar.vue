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

    <div
      class="notice-wrapper"
      v-if="appStore.notices && appStore.notices.length > 0"
    >
      <v-btn
        icon="mdi-bell"
        class="mb-1 notice-bell"
        size="small"
        @click="openNotice"
      />
      <div class="notice-container">
        <transition name="slide-fade">
          <span class="notice-text" :key="currentNotice">
            [ {{ t('common.notice') }} ] {{ currentNoticeDate }} |
            {{ currentNotice }}
          </span>
        </transition>
      </div>
    </div>
    <v-spacer></v-spacer>
    <!-- <v-btn
      icon="mdi-logout"
      variant="plain"
      @click="logoutDialog = true"
    ></v-btn> -->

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
</template>

<script setup>
import { ref, onMounted, onUnmounted, computed } from 'vue'
import { useAppStore } from '../stores/app'
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { setLocale, getCurrentLocale } from '@/plugins/i18n'
import logo from '@/assets/images/logo.jpg'
import americaFlag from '@/assets/americaFlag.png'
import koreaFlag from '@/assets/koreaFlag.png'
import { formatDate } from '@/utils'

const appStore = useAppStore()
const router = useRouter()
const { t, locale } = useI18n()

const currentNoticeIndex = ref(0)
const currentNotice = ref('')
const currentNoticeDate = ref('')

// 현재 선택된 언어를 반응형으로 관리
const selectedLang = computed(() => locale.value)

const updateNotice = () => {
  if (appStore.notices && appStore.notices.length > 0) {
    const notice = appStore.notices[currentNoticeIndex.value]
    currentNotice.value = notice.title
    currentNoticeDate.value = formatDate(notice.frstRgstDttm)
    currentNoticeIndex.value =
      (currentNoticeIndex.value + 1) % appStore.notices.length
  }
}

let noticeInterval

onMounted(() => {
  updateNotice()
  noticeInterval = setInterval(updateNotice, 5000)
})

onUnmounted(() => {
  if (noticeInterval) {
    clearInterval(noticeInterval)
  }
})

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

const selectLang = (lang) => {
  console.log(
    'AppBar: selectLang called with:',
    lang,
    'current locale:',
    locale.value
  )
  if (lang !== locale.value) {
    setLocale(lang)
    console.log('AppBar: setLocale called with:', lang)

    // 현재 선택된 메뉴들을 찾아서 언어에 맞게 업데이트
    const currentMainMenu = appStore.selectedMenu.mainMenus
    const currentSubMenu = appStore.selectedMenu.subMenus
    const currentItem = appStore.selectedMenu.items

    if (appStore.menu && appStore.menu.length > 0) {
      // 메뉴에서 현재 선택된 메뉴들을 찾기
      const findAndUpdateMenu = (menus) => {
        for (const menu of menus) {
          // 메인 메뉴 업데이트 (level 1)
          if (
            menu.level === 1 &&
            (menu.title === currentMainMenu || menu.enTitle === currentMainMenu)
          ) {
            const newMainMenuName =
              lang === 'en' && menu.enTitle ? menu.enTitle : menu.title
            appStore.updateSelectedMenu({
              mainMenus: newMainMenuName,
            })
          }

          // 서브 메뉴 업데이트 (level 2)
          if (
            menu.level === 2 &&
            (menu.title === currentSubMenu || menu.enTitle === currentSubMenu)
          ) {
            const newSubMenuName =
              lang === 'en' && menu.enTitle ? menu.enTitle : menu.title
            appStore.updateSelectedMenu({
              subMenus: newSubMenuName,
            })
          }

          // 아이템 업데이트 (level 3)
          if (
            menu.level === 3 &&
            (menu.title === currentItem || menu.enTitle === currentItem)
          ) {
            const newItemName =
              lang === 'en' && menu.enTitle ? menu.enTitle : menu.title
            appStore.updateSelectedMenu({
              items: newItemName,
            })
          }

          // 하위 메뉴들도 검색
          if (menu.subMenus) {
            findAndUpdateMenu(menu.subMenus)
          }
        }
      }

      // 메뉴에서 찾기
      findAndUpdateMenu(appStore.menu)

      // 게시판 메뉴에서도 찾기
      if (appStore.board && appStore.board.length > 0) {
        findAndUpdateMenu(appStore.board)
      }
    }
  }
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
  min-width: 500px;
}

.notice-container {
  position: relative;
  height: 24px;
  overflow: hidden;
  margin-left: 4px;
  flex: 1;
}

.notice-text {
  font-size: 14px;
  position: absolute;
  white-space: nowrap;
  left: 0;
  top: 0;
  width: 100%;
}

/* 슬라이드 애니메이션 */
.slide-fade-enter-active {
  transition: all 0.5s ease-out;
}

.slide-fade-leave-active {
  transition: all 0.5s ease-in;
}

.slide-fade-enter-from {
  transform: translateY(100%);
  opacity: 0;
}

.slide-fade-leave-to {
  transform: translateY(-100%);
  opacity: 0;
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
    right: 90px;
    top: 9px;
    min-width: auto;
  }

  .notice-bell .v-icon {
    font-size: 22px;
  }
}
</style>
