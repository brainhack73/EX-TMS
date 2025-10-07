// Utilities
import { defineStore } from 'pinia'
import { config } from '@/stores/config'

// Pinia store 정의
export const useAppStore = defineStore('app', {
  state: () => ({
    title: 'SLP',
    isLoggedIn: false,
    apiUrl: config.apiUrl,
    houseCd: '100',
    siteId: '',
    comCd: 'SLP01',
    user: {
      userId: '',
      userName: '',
    },
    isSidebarOpen: false,
    loading: false,
    progress: false,
    error: null,
    role: '',
    posts: [], // posts 상태 추가
    path: [],
    selectedMenu: {
      mainMenus: '',
      subMenus: '',
      items: '',
    },
    menu: [],
    board: [],
    notices: [],
  }),
  actions: {
    setNotices(notices) {
      this.notices = notices
    },
    setAppData(payload) {
      console.log('setAppData', payload)
      this.role = payload.role
      this.siteId = payload.siteId
      this.menu = payload.menus
      this.user.userId = payload.userId
      this.user.userName = payload.userName
      this.board = payload.board
      this.houseCd = payload.houseCd
      this.comCd = payload.comCd
      this.notices = payload.noticeList
      this.isSidebarOpen = true
    },

    // 사이드바 토글
    toggleSidebar() {
      this.isSidebarOpen = !this.isSidebarOpen
    },

    // 사이드바 토글
    setProgress(value) {
      this.progress = value
    },

    setSiteId(siteId) {
      this.siteId = siteId
    },

    setIsLoggedIn(isLoggedIn) {
      console.log('setIsLoggedIn', isLoggedIn)
      this.isLoggedIn = isLoggedIn
    },

    updateSelectedMenu(payload) {
      this.selectedMenu = {
        ...this.selectedMenu,
        ...payload,
      }
    },

    getBoardTypes() {
      return this.boardTypes
    },

    // 스토어 초기화
    resetStore() {
      this.title = 'SLP'
      this.isLoggedIn = false
      this.apiUrl = config.apiUrl
      this.houseCd = ''
      this.siteId = ''
      this.comCd = ''
      this.user = {
        userId: '',
        userName: '',
      }
      this.isSidebarOpen = true
      this.loading = false
      this.progress = false
      this.error = null
      this.role = ''
      this.posts = []
      this.path = []
      this.selectedMenu = {
        mainMenus: '',
        subMenus: '',
        items: '',
      }
      this.menu = []
      this.board = []
    },
  },
  persist: true, // LocalStorage에 저장됨 (새로고침해도 유지)
})
