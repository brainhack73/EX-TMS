<template>
  <v-dialog v-model="dialog" max-width="40%">
    <v-card class="bg-background pa-2">
      <v-card-title class="d-flex align-center justify-start bg-primary">
        <span class="ml-1 font-weight-bold text-h6">{{
          $t('projectSearch.title')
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
              :label="$t('projectSearch.filterAllData')"
              prepend-inner-icon="mdi-filter-outline"
              variant="outlined"
              density="comfortable"
              hide-details
              single-line
              @input="filterProjectList"
            ></v-text-field>
          </v-col>
          <v-spacer></v-spacer>
        </v-row>
        <div class="ma-2">
          <v-data-table
            :headers="headers"
            :items="safeFilteredProjectList"
            :loading="loading"
            hover
            height="calc(100vh - 640px)"
            v-model:page="page"
            v-model:items-per-page="itemsPerPage"
            :items-per-page-options="itemsPerPageOptions"
            page-text="{0}-{1} / {2}"
            :items-per-page-text="$t('common.itemsPerPageText')"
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
                <td class="text-center">{{ item.prjId }}</td>
                <td class="text-center">{{ item.prjNm }}</td>
                <td class="text-center">{{ item.statusNm }}</td>
                <td class="text-center">{{ formattedStrtDt(item.strtDt) }}</td>
                <td class="text-center">{{ formattedStrtDt(item.endDt) }}</td>
              </tr>
            </template>
          </v-data-table>
        </div>
      </v-card>
    </v-card>
  </v-dialog>
</template>

<script setup>
import { ref, computed, inject } from 'vue'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()
const useToast = useToastStore()
const api = inject('$api')
const toast = useToast
const dialog = ref(false)
const loading = ref(false)
const searchKeyword = ref('')
const projectList = ref([])
const filteredProjectList = ref([]) // 필터링된 회사 목록

// 페이징 관련 변수
const page = ref(1)
const itemsPerPage = ref(10) // 기본값
const itemsPerPageOptions = computed(() => [
  { value: 5, title: '5' },
  { value: 10, title: '10' },
  { value: 20, title: '20' },
  { value: 50, title: '50' },
  { value: -1, title: t('common.itemsPerPageAllText') },
])
const headers = computed(() => [
  {
    title: t('projectSearch.projectId'),
    key: 'prjId',
    align: 'center',
    sortable: true,
  },
  {
    title: t('projectSearch.projectName'),
    key: 'prjNm',
    align: 'center',
    sortable: true,
  },
  {
    title: t('projectSearch.status'),
    key: 'statusNm',
    align: 'center',
    sortable: true,
  },
  {
    title: t('projectSearch.startDate'),
    key: 'strtDt',
    align: 'center',
    sortable: true,
  },
  {
    title: t('projectSearch.endDate'),
    key: 'endDt',
    align: 'center',
    sortable: true,
  },
])

const emit = defineEmits(['select'])

const openDialog = async () => {
  dialog.value = true
  await searchProject()
}

const closeDialog = () => {
  dialog.value = false
  searchKeyword.value = ''
  projectList.value = []
  filteredProjectList.value = [] // 필터링된 목록 초기화
  page.value = 1 // 페이지 초기화
}

const searchProject = async () => {
  try {
    loading.value = true
    const response = await api.post('/welder/project/list', {
      keyword: searchKeyword.value,
    })

    if (response.status === 'OK') {
      console.log('API 응답:', response.data.data)

      // 응답 데이터가 배열인지 확인
      if (Array.isArray(response.data.data)) {
        projectList.value = response.data.data
        filteredProjectList.value = response.data.data
      } else {
        // 배열이 아닌 경우 빈 배열로 설정하거나 배열로 변환
        console.error('API가 배열을 반환하지 않았습니다:', response.data.data)
        projectList.value = []
        filteredProjectList.value = []
      }
    } else {
      toast.error(response.message)
      projectList.value = []
      filteredProjectList.value = []
    }
  } catch (error) {
    console.error('프로젝트 검색 중 오류 발생:', error)
    projectList.value = []
    filteredProjectList.value = []
  } finally {
    loading.value = false
  }
}

const filterProjectList = () => {
  const keyword = searchKeyword.value.normalize('NFD') // 정규화
  filteredProjectList.value = projectList.value.filter((project) => {
    const matchesKeyword =
      (project.prjId && project.prjId.normalize('NFD').includes(keyword)) ||
      (project.prjNm && project.prjNm.normalize('NFD').includes(keyword)) ||
      (project.statusNm &&
        project.statusNm.normalize('NFD').includes(keyword)) ||
      (project.strtDt && project.strtDt.toString().includes(keyword)) ||
      (project.endDt && project.endDt.toString().includes(keyword))

    return matchesKeyword
  })
}

const selectCompany = (item) => {
  console.log(item)
  emit('select', {
    prjId: item.prjId,
    prjNm: item.prjNm,
    houseCd: item.houseCd,
    comCd: item.comCd,
    strtDt: item.strtDt,
    endDt: item.endDt,
    status: item.status,
    statusNm: item.statusNm,
  })
  closeDialog()
}

const formattedStrtDt = (dateString) => {
  if (!dateString) return '' // 날짜가 없거나 유효하지 않은 경우 빈 문자열 반환

  // yyyymmdd 형식의 문자열을 yyyy-mm-dd 형식으로 변환
  const year = dateString.slice(0, 4) // 연도
  const month = dateString.slice(4, 6) // 월
  const day = dateString.slice(6, 8) // 일

  return `${year}-${month}-${day}` // yyyy-mm-dd 형식으로 반환
}

// 데이터가 없을 때에도 항상 배열을 반환하도록 computed 속성 추가
const safeFilteredProjectList = computed(() => {
  return Array.isArray(filteredProjectList.value)
    ? filteredProjectList.value
    : []
})

defineExpose({
  openDialog,
})
</script>
