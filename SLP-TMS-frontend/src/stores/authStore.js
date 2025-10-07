import { defineStore } from 'pinia'

export const useAuthStore = defineStore('auth', {
  state: () => ({
    token: localStorage.getItem('token') || null, // 초기 토큰은 로컬 스토리지에서 가져옵니다
    reToken: localStorage.getItem('reToken') || null, // 초기 토큰은 로컬 스토리지에서 가져옵니다
  }),

  actions: {
    setToken(token, reToken) {
      this.token = token
      this.reToken = reToken
      localStorage.setItem('token', token) // 로컬 스토리지에 토큰 저장
      localStorage.setItem('reToken', reToken) // 로컬 스토리지에 토큰 저장
    },

    removeToken() {
      this.token = null
      this.reToken = null
      localStorage.removeItem('token')
      localStorage.removeItem('reToken')
    },
  },
})
