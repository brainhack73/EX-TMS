import { defineStore } from 'pinia'
import { config } from './config'

export const useUiStore = defineStore('ui', {
  state: () => ({
    title: config.title,
    isSidebarOpen: true,
    loading: false,
    error: null,
  }),
  actions: {
    toggleSidebar() {
      this.isSidebarOpen = !this.isSidebarOpen
    },
    setLoading(status) {
      this.loading = status
    },
    setError(error) {
      this.error = error
    },
  },
}) 