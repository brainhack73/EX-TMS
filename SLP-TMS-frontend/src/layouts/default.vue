<template>
  <v-app v-if="appStore.isLoggedIn">
    <ProcessDialog :loading="appStore.progress" type="linear" />
    <AppBar />
    <v-navigation-drawer v-model="isSidebarOpen" color="#142036">
      <SideBar />
    </v-navigation-drawer>
    <!-- 사이드바 옆에 항상 떠있는 토글 버튼 -->
    <div
      class="sidebar-tab-btn"
      @click="isSidebarOpen = !isSidebarOpen"
      :class="{ collapsed: !isSidebarOpen }"
    >
      <v-icon color="white">{{
        isSidebarOpen ? 'mdi-chevron-left' : 'mdi-chevron-right'
      }}</v-icon>
    </div>

    <v-main :style="route.name === '/' ? 'background-color: white' : ''">
      <v-breadcrumbs
        v-if="route.name !== '/'"
        bg-color="white"
        :items="menuPaths"
        class="font-weight-bold text-h6"
        activeColor="red"
        divider-color="red"
        style="min-height: 32px; margin-left: 18px"
      />

      <!-- Dashboard일 땐 v-container 없이 보이기 -->
      <router-view v-if="route.name === '/'" />

      <!-- 나머지 페이지는 v-container로 감싸기 -->
      <v-container fluid v-else>
        <router-view />
      </v-container>
    </v-main>

    <!-- <AppFooter /> -->
  </v-app>

  <v-app v-else>
    <AppBarLogin />
    <v-navigation-drawer v-model="isSidebarOpen" color="#142036">
      <SideBarGuest />
    </v-navigation-drawer>
    <!-- 사이드바 옆에 항상 떠있는 토글 버튼 -->
    <div
      class="sidebar-tab-btn"
      @click="isSidebarOpen = !isSidebarOpen"
      :class="{ collapsed: !isSidebarOpen }"
    >
      <v-icon color="white">{{
        isSidebarOpen ? 'mdi-chevron-left' : 'mdi-chevron-right'
      }}</v-icon>
    </div>
    <v-main :style="route.name === '/' ? 'background-color: white' : ''">
      <!-- Dashboard일 땐 v-container 없이 보이기 -->
      <router-view v-if="route.name === '/'" />

      <!-- 나머지 페이지는 v-container로 감싸기 -->
      <v-container fluid v-else>
        <router-view />
      </v-container>
    </v-main>
    <!-- <AppFooter /> -->
  </v-app>
</template>

<script setup>
import { computed, onMounted, onUnmounted } from 'vue'
import { useAppStore } from '../stores/app'
import { useRoute } from 'vue-router'
import { useToastStore } from '@/stores/useToastStore'
const useToast = useToastStore()
const route = useRoute()
const api = inject('$api')
const loading = ref(false)

const appStore = useAppStore()
let savePath = appStore.selectedMenu.items

const menuPaths = computed((item) => {
  // 새로운 메뉴 선택시
  if (savePath != appStore.selectedMenu.items) {
    let path = []
    path.push(appStore.selectedMenu.mainMenus)
    if (appStore.selectedMenu.subMenus) {
      path.push(appStore.selectedMenu.subMenus)
    }
    if (appStore.selectedMenu.items) {
      path.push(appStore.selectedMenu.items)
      savePath = appStore.selectedMenu.items
    }
    // 새로운 경로를 localStorage에 저장
    localStorage.setItem('menuPath', JSON.stringify(path))
    return path
  }

  // 새로고침시 저장된 경로 불러오기
  const savedPath = JSON.parse(localStorage.getItem('menuPath'))
  if (savedPath) {
    return savedPath
  }

  return item
})

// 초기 데이터 로드 함수 추가
const fetchInitData = async () => {
  try {
    appStore.setProgress(true)
    const response = await api.post('/com/init', {})

    if (response.status === 'OK') {
      // 초기 데이터 설정
      console.log(response.data)
      appStore.setAppData(response.data)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    useToast.error('초기 데이터를 불러오는데 실패했습니다.')
  } finally {
    appStore.setProgress(false)
  }
}

// computed에 getter와 setter 추가하여 v-model과 양방향 바인딩
const isSidebarOpen = computed({
  get: () => appStore.isSidebarOpen,
  set: (value) => appStore.toggleSidebar(value),
})

// 화면 크기에 따라 사이드바 상태 변경하는 함수
const handleResize = () => {
  if (window.innerWidth < 1280 && appStore.isSidebarOpen) {
    appStore.toggleSidebar(false)
  }
}

// 창 크기 변경에 따른 이벤트 리스너 등록
onMounted(() => {
  // 저장된 경로가 있다면 불러와서 적용
  const savedPath = JSON.parse(localStorage.getItem('menuPath'))
  if (savedPath && savedPath.length > 0) {
    savePath = savedPath[savedPath.length - 1]
  }

  if (appStore.isLoggedIn) {
    fetchInitData()
  }
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
})
</script>

<style scoped>
.v-main {
  padding-top: 70px !important;
  height: calc(100vh - 70px);
  overflow-y: auto;
}

.v-navigation-drawer {
  top: 70px !important;
}

.sidebar-tab-btn {
  position: absolute;
  top: 70px;
  left: 256px;
  width: 20px;
  height: 69px;
  background: #19202a;
  border-top-right-radius: 8px;
  border-bottom-right-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  z-index: 2000;
  transition: left 0.2s ease;
}

.sidebar-tab-btn.collapsed {
  left: 0;
  transition: left 0.01s ease;
}
</style>
