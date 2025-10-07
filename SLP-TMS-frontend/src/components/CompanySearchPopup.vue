<template>
  <v-dialog v-model="dialog" max-width="40%">
    <v-card class="bg-background pa-2">
      <v-card-title class="d-flex align-center justify-start bg-primary">
        <span class="ml-1 font-weight-bold text-h6">{{
          $t('company.search')
        }}</span>
        <v-spacer></v-spacer>
        <!-- <v-btn icon="mdi-close" @click="closeDialog"></v-btn> -->

        <v-icon
          class="ma-0 pa-0"
          icon="mdi-close"
          @click="closeDialog"
          color="white"
        ></v-icon>
      </v-card-title>
      <v-card flat class="ma-0 pa-0" elevation="3">
        <v-row class="ma-2">
          <v-col cols="12" md="4" class="align-center ma-1 pa-0 mt-1 pt-1">
            <v-text-field
              class="ma-0 pa-0"
              v-model="searchKeyword"
              :label="$t('company.searchFilter')"
              prepend-inner-icon="mdi-filter-outline"
              variant="outlined"
              density="comfortable"
              hide-details
              single-line
              @input="filterCompanies"
            ></v-text-field>
          </v-col>
          <v-spacer></v-spacer>
        </v-row>
        <div class="ma-2">
          <v-data-table
            :headers="headers"
            :items="filteredCompanies"
            :loading="loading"
            hover
            height="calc(100vh - 640px)"
          >
            <template v-slot:headers="{}">
              <template v-for="header in headers" :key="header.key">
                <th
                  class="text-center bg-primary"
                  style="height: 40px"
                  :style="{ width: header.width }"
                >
                  <span v-html="header.title"></span>
                </th>
              </template>
            </template>
            <template v-slot:item="{ item }">
              <tr @dblclick="selectCompany(item)">
                <td class="text-center">{{ item.comNm }}</td>
                <td class="text-center">{{ item.bsAddr }}</td>
                <td class="text-center">{{ item.repTelNo }}</td>
              </tr>
            </template>
          </v-data-table>
        </div>
      </v-card>
    </v-card>
  </v-dialog>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()
const api = inject('$api')

const dialog = ref(false)
const loading = ref(false)
const searchKeyword = ref('')
const companies = ref([])
const filteredCompanies = ref([]) // 필터링된 회사 목록
const headers = [
  {
    title: t('company.customerName'),
    key: 'comNm',
    align: 'center',
    sortable: true,
  },
  {
    title: t('company.address'),
    key: 'bsAddr',
    align: 'center',
    sortable: true,
  },
  {
    title: t('company.representativePhone'),
    key: 'repTelNo',
    align: 'center',
    sortable: true,
  },
]

const emit = defineEmits(['select'])

const openDialog = async () => {
  dialog.value = true
  await searchCompanies()
}

const closeDialog = () => {
  dialog.value = false
  searchKeyword.value = ''
  companies.value = []
  filteredCompanies.value = [] // 필터링된 목록 초기화
}

const searchCompanies = async () => {
  try {
    loading.value = true
    const response = await api.post('/user/comp/list', {
      keyword: searchKeyword.value,
    })
    companies.value = response.data
    filteredCompanies.value = response.data // 초기 필터링 목록 설정
    if (response.status === 'OK') {
      companies.value = Array.isArray(response.data) ? response.data : []
    } else {
      toast.error(response.message)
    }
  } catch (error) {
    console.error('회사 검색 중 오류 발생:', error)
  } finally {
    loading.value = false
  }
}

const filterCompanies = () => {
  const keyword = searchKeyword.value.toLowerCase()
  filteredCompanies.value = companies.value.filter((company) => {
    return (
      company.comNm.toLowerCase().includes(keyword) ||
      company.bsAddr.toLowerCase().includes(keyword) ||
      company.repTelNo.includes(keyword)
    )
  })
}

const selectCompany = (item) => {
  console.log(item)
  emit('select', {
    comId: item.id.comId,
    comNm: item.comNm,
    houseCd: item.id.houseCd,
  })
  closeDialog()
}

defineExpose({
  openDialog,
})
</script>
