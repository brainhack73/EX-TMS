<template>
  <v-card flat class="ma-0 pa-0" elevation="3">
    <v-col class="d-flex align-center justify-start">
      <pageTitle :title="t('companyMemberMgt.title')" />
      <v-chip
        v-if="userRole"
        :color="userRole === 'PORTAL_ADMIN' ? 'primary' : 'success'"
        size="small"
        class="ml-2"
      >
        {{ userRole === 'PORTAL_ADMIN' ? '포털 관리자' : '회원사 관리자' }}
      </v-chip>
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
          <v-text-field
            v-model="condition.usrNm"
            :counter="6"
            :maxlength="6"
            :label="t('companyMemberMgt.userName')"
            required
            variant="solo-filled"
          ></v-text-field>
        </v-col>
        <v-col cols="12" md="4">
          <v-select
            v-model="condition.usrStCd"
            :items="codeList"
            :label="t('companyMemberMgt.status')"
            :item-title="(item) => item.codeNm"
            :item-value="(item) => item.code"
            variant="solo-filled"
            hide-details
            multiple
          />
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
            :label="t('companyMemberMgt.filterAllData')"
            prepend-inner-icon="mdi-filter-outline"
            size="30"
            single-line
            class="rounded-0"
          ></v-text-field>
          <v-btn
            icon="mdi-microsoft-excel"
            color="green"
            @click="downloadExcel(t('companyMemberMgt.title'))"
          ></v-btn>
        </v-btn-group>
      </v-col>
      <v-spacer></v-spacer>
    </v-row>
    <v-row class="ma-3 mb-0">
      <v-col cols="12" class="d-flex align-center justify-end">
        <v-btn
          color="primary"
          variant="elevated"
          @click="selectList"
          class="mr-2"
        >
          {{ t('companyMemberMgt.search') }}
        </v-btn>
        <v-btn
          color="success"
          variant="elevated"
          @click="updateMemberStatus"
          :disabled="!hasChanges"
          :loading="updateLoading"
        >
          {{ t('companyMemberMgt.update') }}
        </v-btn>
      </v-col>
    </v-row>
    <div class="ma-4">
      <v-data-table
        height="calc(100vh - 550px)"
        class="ma-0 pa-0"
        item-value="idx"
        :loading="loading"
        :search="search"
        :items-per-page="itemsPerPage"
        :items-per-page-options="itemsPerPageOptions"
        v-model:page="page"
        :headers="headers"
        :items="memberList"
        :page-text="t('companyMemberMgt.pageTextFormat')"
        :items-per-page-text="t('companyMemberMgt.itemsPerPageText')"
      >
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
                @click.prevent="openMemberDetail(item)"
                class="text-primary"
              >
                {{ item.usrNm }}
              </a>
            </td>
            <td class="text-center">{{ item.usrEmail }}</td>
            <td v-if="userRole === 'PORTAL_ADMIN'" class="text-center">
              {{ item.comNm }}
            </td>
            <td class="text-center">
              {{ item.usrHhpNo || item.usrHpNo }}
            </td>
            <td class="text-center">{{ item.frstRgstDttm }}</td>
            <td class="text-center">{{ item.lstLginDttm }}</td>
            <td class="text-center">
              <v-select
                v-model="item.usrStCd"
                :items="codeList"
                :item-title="(codeItem) => codeItem.codeNm"
                :item-value="(codeItem) => codeItem.code"
                variant="outlined"
                density="compact"
                hide-details
                @update:model-value="onStatusChange(item)"
                style="min-width: 120px"
              >
                <template v-slot:selection="{ item: selectedItem }">
                  <v-chip :color="getChipColor(selectedItem.value)" size="small">
                    {{ selectedItem.title }}
                  </v-chip>
                </template>
              </v-select>
            </td>
          </tr>
        </template>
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
            <div class="text-grey">{{ t('companyMemberMgt.noData') }}</div>
          </div>
        </template>
      </v-data-table>
    </div>
  </v-card>
  <CompanyMemberDtl
    :member="member"
    :value="showMemberDetail"
    @close="closeMemberDetail"
  />
</template>
<script setup>
const api = inject('$api')
import { useAppStore } from '@/stores/app'
import { ref, watch, computed, onMounted } from 'vue'
import { formatDate } from '@/utils'
import { useToastStore } from '@/stores/useToastStore'
import CompanyMemberDtl from './COMPANY_MEMBER_DTL.vue'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()
const useToast = useToastStore()
import ExcelJS from 'exceljs'
const appStore = useAppStore()

const loading = ref(false) // 로딩 조건
const updateLoading = ref(false) // 업데이트 로딩 조건
const memberList = ref([]) // 업체 리스트
const originalMemberList = ref([]) // 원본 데이터 (변경 감지용)
const search = ref('') // 검색 조건
const showMemberDetail = ref(false) // 업체 상세 페이지 표시 여부
const member = ref(null) // 선택된 업체 정보
const userRole = ref('') // 사용자 권한 (PORTAL_ADMIN, COMPANY_ADMIN)

// 페이징 관련 변수
const page = ref(1)
const itemsPerPage = ref(10) // 기본값
const itemsPerPageOptions = computed(() => [
  { value: 5, title: '5' },
  { value: 10, title: '10' },
  { value: 20, title: '20' },
  { value: 50, title: '50' },
  { value: -1, title: t('companyMemberMgt.itemsPerPageAllText') },
])

const closeMemberDetail = () => {
  showMemberDetail.value = false
}
const getChipColor = (status) => {
  switch (status) {
    case '01':
      return 'blue' // Active 상태에 대한 색상 (파란색)
    case '02':
      return 'green' // Suspended 상태에 대한 색상 (초록색)
    case '03':
      return 'red' // Locked 상태에 대한 색상 (빨간색)
    case '04':
      return 'grey' // Deleted 상태에 대한 색상 (회색)
    default:
      return 'grey' // 기본 색상
  }
}
const openMemberDetail = (item) => {
  member.value = item
  showMemberDetail.value = true
}
const condition = ref({
  usrNm: '',
  usrStCd: [],
})
const codeList = ref([]) // 업무분야 리스트

onMounted(() => {
  fetchList()
})

// 화면로드시 초기화
const fetchList = async () => {
  try {
    loading.value = true

    console.log('condition : ', condition)
    const response = await api.post(
      '/company/member/initList',
      condition._rawValue
    )

    if (response.status === 'OK') {
      console.log('response.data : ', response.data)
      codeList.value = Array.isArray(response.data.codeList)
        ? response.data.codeList
        : []
      memberList.value = Array.isArray(response.data.memberList)
        ? response.data.memberList
        : []
      userRole.value = response.data.userRole || ''
      // 원본 데이터 복사 (변경 감지용)
      originalMemberList.value = JSON.parse(JSON.stringify(memberList.value))
      console.log('codeList.value : ', codeList.value)
      console.log('userRole : ', userRole.value)
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}

// 화면로드시 초기화
const selectList = async () => {
  try {
    loading.value = true

    console.log('condition : ', condition)
    const response = await api.post(
      '/company/member/selectList',
      condition._rawValue
    )

    if (response.status === 'OK') {
      console.log('response.data : ', response.data)
      memberList.value = Array.isArray(response.data.memberList)
        ? response.data.memberList
        : []
      userRole.value = response.data.userRole || ''
      // 원본 데이터 복사 (변경 감지용)
      originalMemberList.value = JSON.parse(JSON.stringify(memberList.value))
      console.log('memberList.value : ', memberList.value)
      console.log('userRole : ', userRole.value)
      // 첫 번째 항목의 필드명 확인
      if (memberList.value.length > 0) {
        console.log('First item fields:', Object.keys(memberList.value[0]))
        console.log('First item data:', memberList.value[0])
      }
    } else {
      toast.error(response.message)
    }
  } catch (err) {
    console.log('Failed to create post')
  } finally {
    loading.value = false
  }
}

// 변경 감지 computed
const hasChanges = computed(() => {
  if (memberList.value.length === 0 || originalMemberList.value.length === 0) {
    return false
  }
  
  return memberList.value.some((current, index) => {
    const original = originalMemberList.value[index]
    return original && current.usrStCd !== original.usrStCd
  })
})

// 상태 변경 이벤트 핸들러
const onStatusChange = (item) => {
  console.log('Status changed for:', item.usrId, 'to:', item.usrStCd)
}

// 상태 업데이트 메소드
const updateMemberStatus = async () => {
  try {
    updateLoading.value = true
    
    // 변경된 항목들만 필터링
    const changedMembers = memberList.value.filter((current, index) => {
      const original = originalMemberList.value[index]
      return original && current.usrStCd !== original.usrStCd
    })
    
    if (changedMembers.length === 0) {
      useToast.info(t('companyMemberMgt.noChanges'))
      return
    }
    
    const requestData = {
      houseCd: appStore.houseCd || '100',
      comCd: appStore.comCd || 'SLP01',
      memberList: changedMembers.map(member => ({
        usrId: member.usrId,
        usrStCd: member.usrStCd
      }))
    }
    
    console.log('Updating member status:', requestData)
    
    const response = await api.post('/company/member/updateStatus', requestData)
    
    if (response.status === 'OK') {
      useToast.success(t('companyMemberMgt.updateSuccess'))
      // 원본 데이터 업데이트
      originalMemberList.value = JSON.parse(JSON.stringify(memberList.value))
      // 목록 다시 조회
      await selectList()
    } else {
      useToast.error(response.message || t('companyMemberMgt.updateFailed'))
    }
  } catch (err) {
    console.error('Failed to update member status:', err)
    useToast.error(t('companyMemberMgt.updateFailed'))
  } finally {
    updateLoading.value = false
  }
}

// 헤더 정보 정의 - 권한에 따라 동적으로 변경
const headers = computed(() => {
  const baseHeaders = [
    { title: t('common.number'), key: 'idx', width: '30px' },
    { title: t('companyMemberMgt.userName'), key: 'usrNm', width: '100px' },
    { title: t('companyMemberMgt.email'), key: 'usrEmail', width: '100px' },
    {
      title: t('companyMemberMgt.mobileNumber'),
      key: 'usrHhpNo',
      width: '100px',
    },
    {
      title: t('companyMemberMgt.registrationDate'),
      key: 'frstRgstDttm',
      width: '100px',
    },
    {
      title: t('companyMemberMgt.recentLoginDate'),
      key: 'lstLginDttm',
      width: '100px',
    },
    { title: t('companyMemberMgt.status'), key: 'usrStCdNm', width: '100px' },
  ]
  
  // 포털 관리자인 경우 회사명 컬럼 추가
  if (userRole.value === 'PORTAL_ADMIN') {
    baseHeaders.splice(3, 0, { title: '회사명', key: 'comNm', width: '120px' })
  }
  
  return baseHeaders
})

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
  memberList.value.forEach((item, index) => {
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
    if (header.title) {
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
