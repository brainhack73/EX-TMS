<template>
  <v-card flat class="ma-0 pa-0" elevation="3">
    <v-col class="d-flex align-center justify-start">
      <pageTitle :title="t('companyMgt.companyApprMgt')" />
      <v-spacer></v-spacer>
      <v-icon
        icon="mdi-refresh"
        color="secondary"
        variant="flat"
        size="large"
        @click="fetchList"
      ></v-icon>
    </v-col>

    <v-container fluid>
      <v-row>
        <v-col cols="12" md="4">
          <v-select
            v-model="condition.bizFldCd"
            :items="bizFldList"
            :label="t('companyMgt.businessField')"
            :item-title="(item) => item.codeNm"
            :item-value="(item) => item.code"
            variant="solo-filled"
            hide-details
            multiple
          />
        </v-col>

        <v-col cols="12" md="4">
          <v-text-field
            v-model="condition.comNm"
            :counter="6"
            :maxlength="6"
            :label="t('companyMgt.companyName')"
            required
            variant="solo-filled"
          ></v-text-field>
        </v-col>

        <v-col cols="12" md="4"> </v-col>
      </v-row>
    </v-container>
  </v-card>
  <v-card flat class="mt-3 pa-0" elevation="3">
    <v-row class="ma-3">
      <v-col
        cols="12"
        md="4"
        class="ma-0 pa-0 d-flex align-center justify-start ml-1 mt-1 pt-1"
      >
        <v-btn-group
          variant="outlined"
          divided
          elevation="3"
          style="border-radius: 5px; margin-top: -3px; height: 54px"
        >
          <v-text-field
            style="left: -3px; border-radius: 0"
            v-model="search"
            rounded="0"
            :label="t('companyMgt.filterAllData')"
            prepend-inner-icon="mdi-filter-outline"
            size="30"
            single-line
            class="rounded-0"
          ></v-text-field>
          <v-btn
            icon="mdi-microsoft-excel"
            color="green"
            @click="downloadExcel(t('companyMgt.companyApprMgt'))"
          ></v-btn>
          <!-- <v-btn
            icon="mdi-table-arrow-down"
            color="green"
            @click="downloadExcel"
          ></v-btn>
          <v-btn
            icon="mdi-table-arrow-up"
            color="green"
            @click="downloadExcel"
          ></v-btn> -->
        </v-btn-group>
      </v-col>
      <v-spacer></v-spacer>
      <div class="mt-3">
        <v-btn
          color="white"
          density="compact"
          elevation="3"
          variant="flat"
          size="large"
          class="ml-2"
          @click="selectList"
          >{{ t('companyMgt.search') }}</v-btn
        >
      </div>
    </v-row>
    <div class="ma-4">
      <v-data-table
        height="calc(100vh - 550px)"
        class="ma-0 pa-0"
        item-value="idx"
        :loading="loading"
        :search="search"
        items-per-page="-1"
        :headers="headers"
        :items="companyList"
        fixed-header
        v-model:page="page"
        v-model:items-per-page="itemsPerPage"
        :items-per-page-options="itemsPerPageOptions"
        page-text="{0}-{1} / {2}"
        :items-per-page-text="$t('common.itemsPerPageText')"
      >
        <template v-slot:no-data>
          <div
            class="text-center py-4"
            style="width: 100%; position: absolute; left: 0; right: 0"
          >
            <v-icon
              icon="mdi-alert-circle-outline"
              color="grey"
              size="large"
              class="mb-2"
            ></v-icon>
            <div class="text-grey">{{ $t('common.noData') }}</div>
          </div>
        </template>
        <template v-slot:headers="{}">
          <template v-for="header in headers" :key="header.key">
            <th
              class="text-center bg-primary"
              style="height: 50px"
              :style="{ width: header.width }"
            >
              {{ header.title }}
            </th>
          </template>
        </template>
        <template v-slot:item="{ index, item }">
          <tr>
            <td class="text-center">{{ index + 1 }}</td>
            <td class="text-center">
              <a
                href="#"
                @click.prevent="openCompanyDetail(item)"
                class="text-primary"
              >
                {{ item.comNm }}
              </a>
            </td>
            <td class="text-center">{{ item.bizFldNm }}</td>
            <td class="text-center">{{ item.usrNm }}</td>
            <td class="text-center">{{ item.usrHhpNo }}</td>
          </tr>
        </template>
      </v-data-table>
    </div>
  </v-card>
  <CompanyApprDtl
    :company="company"
    :value="showCompanyDetail"
    @close="closeCompanyDetail"
    @refreshList="refreshList"
  />
</template>
<script setup>
const api = inject('$api')
import { useAppStore } from '@/stores/app'
import { ref, watch, onMounted } from 'vue'
import { formatDate } from '@/utils'
import { useToastStore } from '@/stores/useToastStore'
import CompanyApprDtl from './COMPANY_APPR_DTL.vue'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()
const useToast = useToastStore()
import ExcelJS from 'exceljs'
const appStore = useAppStore()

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

const loading = ref(false) // 로딩 조건
const companyList = ref([]) // 업체 리스트
const search = ref('') // 검색 조건
const showCompanyDetail = ref(false) // 업체 상세 페이지 표시 여부
const company = ref(null) // 선택된 업체 정보
const closeCompanyDetail = () => {
  showCompanyDetail.value = false
}

const openCompanyDetail = (item) => {
  company.value = item
  showCompanyDetail.value = true
}
const condition = ref({
  bizFldCd: [],
  comNm: '',
})
const bizFldList = ref([]) // 업무분야 리스트
onMounted(() => {
  fetchList()
})
// 화면로드시 초기화
const fetchList = async () => {
  try {
    loading.value = true

    console.log('condition : ', condition)
    const response = await api.post(
      '/company/mgt/initList',
      condition._rawValue
    )

    if (response.status === 'OK') {
      console.log('response.data : ', response.data)
      bizFldList.value = Array.isArray(response.data.bizFldList)
        ? response.data.bizFldList
        : []
      companyList.value = Array.isArray(response.data.companyList)
        ? response.data.companyList
        : []
      console.log('bizFldList.value : ', bizFldList.value)
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}
const refreshList = () => {
  selectList()
}
// 화면로드시 초기화
const selectList = async () => {
  try {
    loading.value = true

    console.log('condition : ', condition)
    const response = await api.post(
      '/company/mgt/selectList',
      condition._rawValue
    )

    if (response.status === 'OK') {
      console.log('response.data : ', response.data)
      companyList.value = Array.isArray(response.data.companyList)
        ? response.data.companyList
        : []
      console.log('bizFldList.value : ', bizFldList.value)
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}
// 헤더 정보 정의 - 반응형으로 변경
const headers = ref([
  { title: t('companyMgt.number'), key: 'idx', width: '30px' },
  { title: t('companyMgt.companyName'), key: 'comNm', width: '100px' },
  { title: t('companyMgt.businessField'), key: 'bizFldNm', width: '100px' },
  { title: t('companyMgt.administratorName'), key: 'usrNm', width: '100px' },
  { title: t('companyMgt.mobileNumber'), key: 'usrHhpNo', width: '100px' },
])

// 언어 변경 시 헤더 업데이트를 위한 watch
watch(
  () => t('companyMgt.number'),
  () => {
    headers.value = [
      { title: t('companyMgt.number'), key: 'idx', width: '30px' },
      { title: t('companyMgt.companyName'), key: 'comNm', width: '100px' },
      { title: t('companyMgt.businessField'), key: 'bizFldNm', width: '100px' },
      {
        title: t('companyMgt.administratorName'),
        key: 'usrNm',
        width: '100px',
      },
      { title: t('companyMgt.mobileNumber'), key: 'usrHhpNo', width: '100px' },
    ]
  }
)

const downloadExcel = async (fileName) => {
  const workbook = new ExcelJS.Workbook()
  const worksheet = workbook.addWorksheet(fileName)

  // 헤더 추가
  worksheet.columns = headers.value.map((header) => ({
    header: header.title,
    key: header.key,
    width: 20, // 원하는 너비 설정
  }))

  // 데이터 추가
  companyList.value.forEach((item, index) => {
    const row = {}
    headers.value.forEach((header) => {
      if (header.key === 'idx') {
        row[header.key] = index + 1
      } else {
        row[header.key] = item[header.key] || ''
      }
    })

    // 새로운 행 추가
    const newRow = worksheet.addRow(row)

    // 데이터가 있는 행의 셀을 가운데 정렬하고 테두리 추가
    newRow.eachCell((cell) => {
      cell.alignment = { horizontal: 'center', vertical: 'middle' } // 가운데 정렬
      cell.border = {
        top: { style: 'thin' },
        left: { style: 'thin' },
        bottom: { style: 'thin' },
        right: { style: 'thin' },
      } // 테두리 추가
    })
  })

  // 헤더 스타일 설정
  headers.value.forEach((header, index) => {
    const cell = worksheet.getCell(1, index + 1) // 첫 번째 행의 헤더 셀
    if (header.text) {
      // 헤더에 글씨가 있는 경우
      cell.fill = {
        type: 'pattern',
        pattern: 'solid',
        fgColor: { argb: '1c88e5' }, // 배경색
      }
      cell.font = {
        color: { argb: 'FFFFFF' }, // 글씨색을 흰색으로 설정
        bold: true,
      }
      cell.alignment = { horizontal: 'center' } // 중앙 정렬
    }
  })

  // 엑셀 파일 생성
  const buffer = await workbook.xlsx.writeBuffer()
  const blob = new Blob([buffer], {
    type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
  })
  const url = window.URL.createObjectURL(blob)
  const link = document.createElement('a')
  link.href = url
  link.setAttribute('download', fileName + '.xlsx') // 다운로드할 파일 이름
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
}
</script>
