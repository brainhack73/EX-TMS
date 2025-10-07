<template>
  <v-app>
    <v-main>
      <router-view />
    </v-main>
  </v-app>
</template>

<script setup>
import { onMounted } from 'vue'
import { useCompanyStore } from '@/stores/companyStore'
import { inject } from 'vue'

const api = inject('$api')
const companyStore = useCompanyStore()

onMounted(async () => {
  // URL과 파라미터를 직접 지정하여 초기화
  await companyStore.initializeCompanyData(api, '/com/company', {
    // 필요한 파라미터를 여기에 추가
  })
})
</script>

<style>
html,
body {
  overflow: hidden;
  height: 100%;
  margin: 0;
  padding: 0;
}

#app {
  height: 100vh;
  overflow: hidden;
}
</style>
