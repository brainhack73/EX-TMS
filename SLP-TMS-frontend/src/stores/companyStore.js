import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useCompanyStore = defineStore('company', () => {
  const companyInfo = ref(null)
  const loading = ref(false)
  const initialized = ref(false)

  const initializeCompanyData = async (api, url) => {
    if (initialized.value) return

    try {
      loading.value = true
      const response = await api.get(url)

      if (response.status === 'OK') {
        companyInfo.value = response.data
        initialized.value = true
      }
    } catch (err) {
      console.error('Failed to initialize company data:', err)
    } finally {
      loading.value = false
    }
  }

  const resetStore = () => {
    companyInfo.value = null
    initialized.value = false
  }

  return {
    companyInfo,
    loading,
    initialized,
    initializeCompanyData,
    resetStore,
  }
})
