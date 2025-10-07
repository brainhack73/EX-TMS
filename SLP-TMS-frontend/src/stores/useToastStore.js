// stores/useToastStore.ts
import { defineStore } from 'pinia'
import { useToast } from 'vue-toastification'

export const useToastStore = defineStore('toast', () => {
  const toast = useToast()

  function success(msg) {
    toast.success(msg)
  }

  function error(msg) {
    toast.error(msg)
  }

  function info(msg) {
    toast.info(msg)
  }

  function warning(msg) {
    toast.warning(msg)
  }
  return {
    success,
    error,
    info,
    warning,
  }
})
