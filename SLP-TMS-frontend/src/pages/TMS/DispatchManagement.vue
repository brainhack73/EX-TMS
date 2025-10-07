<template>
  <div class="dispatch-management-container">
    <div class="main-content">
      <h2>배차 관리</h2>

      <div class="section-container">
        <h3>검색 조건</h3>
        <div class="form-grid">
          <div class="form-group">
            <label for="start-date">시작일</label>
            <input type="date" id="start-date" v-model="condition.startDate" />
          </div>
          <div class="form-group">
            <label for="end-date">종료일</label>
            <input type="date" id="end-date" v-model="condition.endDate" />
          </div>
          <div class="form-group">
            <label for="dispatch-number">배차번호</label>
            <input type="text" id="dispatch-number" v-model="condition.dispatchNumber" placeholder="배차번호 입력" />
            <button class="search-btn">🔍</button>
          </div>
          <div class="form-group">
            <label for="vehicle-number">차량번호</label>
            <input type="text" id="vehicle-number" v-model="condition.vehicleNumber" placeholder="차량번호 입력" />
          </div>
          <div class="form-group">
            <label for="status">상태</label>
            <select id="status" v-model="condition.status">
              <option value="">전체</option>
              <option value="01">배차요청</option>
              <option value="02">배차완료</option>
              <option value="03">운송시작</option>
              <option value="04">운송완료</option>
              <option value="99">취소</option>
            </select>
          </div>
        </div>
        <div class="form-actions">
          <button class="btn btn-primary" @click="search">검색</button>
          <button class="btn" @click="reset">초기화</button>
        </div>
      </div>

      <div class="section-container">
        <div class="table-actions">
          <div class="table-info">
            <span>총 {{ dispatchList.length }}건</span>
          </div>
          <div class="table-buttons">
            <button class="btn btn-success" @click="openDispatchDetail(null)">신규배차</button>
            <button class="btn btn-warning" @click="downloadExcel('배차관리')">엑셀다운로드</button>
          </div>
        </div>

        <div class="table-container">
          <table>
            <thead>
              <tr>
                <th>번호</th>
                <th>배차번호</th>
                <th>배차일</th>
                <th>주문번호</th>
                <th>운송사명</th>
                <th>차량번호</th>
                <th>기사명</th>
                <th>연락처</th>
                <th>상태</th>
                <th>관리</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(item, index) in dispatchList" :key="index">
                <td>{{ index + 1 }}</td>
                <td>
                  <a href="#" @click.prevent="openDispatchDetail(item)" class="text-link">
                    {{ item.dsptch_no }}
                  </a>
                </td>
                <td>{{ formatDate(item.dsptch_date) }}</td>
                <td>
                  <a href="#" @click.prevent="openOrderDispatchDetail(item)" class="text-link">
                    {{ item.ordr_no }}
                  </a>
                </td>
                <td>{{ item.tr_nm }}</td>
                <td>{{ item.car_reg_no }}</td>
                <td>{{ item.driver_nm }}</td>
                <td>{{ item.driver_pno }}</td>
                <td>
                  <span class="status" :class="getStatusClass(item.dsptch_stat_cd)">
                    {{ getStatusName(item.dsptch_stat_cd) }}
                  </span>
                </td>
                <td>
                  <button class="btn-small btn-primary" @click="openDispatchDetail(item)">수정</button>
                  <button class="btn-small btn-danger" @click="deleteDispatch(item)">삭제</button>
                  <button class="btn-small btn-warning" @click="openEmergencyInfo(item)">비상상황</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>

    <!-- 우측 슬라이드 패널 - 비상상황 관리 -->
    <div v-if="showSlidePanel" class="slide-panel" :class="{ 'slide-in': showSlidePanel }">
      <div class="slide-panel-header">
        <h3>{{ slidePanelTitle }}</h3>
        <button class="close-btn" @click="closeSlidePanel">×</button>
      </div>
      <div class="slide-panel-body">
        <div class="panel-actions">
          <button class="btn btn-success" @click="openEmergencyDetail(null)">신규비상상황</button>
        </div>
        <div class="table-container">
          <table>
            <thead>
              <tr>
                <th>번호</th>
                <th>비상번호</th>
                <th>발생일시</th>
                <th>비상유형</th>
                <th>발생위치</th>
                <th>내용</th>
                <th>처리상태</th>
                <th>관리</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(item, index) in emergencyList" :key="index">
                <td>{{ index + 1 }}</td>
                <td>{{ item.emgcy_no }}</td>
                <td>{{ formatDateTime(item.emgcy_date) }}</td>
                <td>{{ getEmergencyTypeName(item.emgcy_type) }}</td>
                <td>{{ item.emgcy_location }}</td>
                <td>{{ item.emgcy_description }}</td>
                <td>
                  <span class="status" :class="getEmergencyStatusClass(item.emgcy_stat_cd)">
                    {{ getEmergencyStatusName(item.emgcy_stat_cd) }}
                  </span>
                </td>
                <td>
                  <button class="btn-small btn-primary" @click="openEmergencyDetail(item)">수정</button>
                  <button class="btn-small btn-danger" @click="deleteEmergency(item)">삭제</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>

    <!-- 배차 상세 모달 -->
    <div v-if="showDispatchDetail" class="modal-overlay" @click="closeDispatchDetail">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>{{ dispatch ? '배차 수정' : '신규 배차 등록' }}</h3>
          <button class="close-btn" @click="closeDispatchDetail">×</button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveDispatch">
            <div class="form-grid">
              <div class="form-group">
                <label for="dsptch-no">배차번호</label>
                <input type="text" id="dsptch-no" v-model="dispatchForm.dsptch_no" readonly />
              </div>
              <div class="form-group">
                <label for="dsptch-date">배차일 *</label>
                <input type="date" id="dsptch-date" v-model="dispatchForm.dsptch_date" required />
              </div>
              <div class="form-group">
                <label for="ordr-id">주문 *</label>
                <select id="ordr-id" v-model="dispatchForm.ordr_id" required>
                  <option value="">주문 선택</option>
                  <option v-for="order in orderList" :key="order.ordr_id" :value="order.ordr_id">
                    {{ order.ordr_no }} - {{ order.shpr_nm }}
                  </option>
                </select>
              </div>
              <div class="form-group">
                <label for="car-id">차량 *</label>
                <select id="car-id" v-model="dispatchForm.car_id" required>
                  <option value="">차량 선택</option>
                  <option v-for="vehicle in vehicleList" :key="vehicle.car_id" :value="vehicle.car_id">
                    {{ vehicle.car_reg_no }} ({{ vehicle.tr_nm }})
                  </option>
                </select>
              </div>
              <div class="form-group">
                <label for="driver-id">기사 *</label>
                <select id="driver-id" v-model="dispatchForm.driver_id" required>
                  <option value="">기사 선택</option>
                  <option v-for="driver in driverList" :key="driver.driver_id" :value="driver.driver_id">
                    {{ driver.driver_nm }} ({{ driver.driver_pno }})
                  </option>
                </select>
              </div>
              <div class="form-group">
                <label for="dsptch-stat-cd">배차상태 *</label>
                <select id="dsptch-stat-cd" v-model="dispatchForm.dsptch_stat_cd" required>
                  <option value="01">배차요청</option>
                  <option value="02">배차완료</option>
                  <option value="03">운송시작</option>
                  <option value="04">운송완료</option>
                  <option value="99">취소</option>
                </select>
              </div>
            </div>
            <div class="form-actions">
              <button type="button" class="btn" @click="closeDispatchDetail">취소</button>
              <button type="submit" class="btn btn-primary">저장</button>
            </div>
          </form>
        </div>
      </div>
    </div>

    <!-- 비상상황 상세 모달 -->
    <div v-if="showEmergencyDetail" class="modal-overlay" @click="closeEmergencyDetail">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>{{ emergency ? '비상상황 수정' : '신규 비상상황 등록' }}</h3>
          <button class="close-btn" @click="closeEmergencyDetail">×</button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveEmergency">
            <div class="form-grid">
              <div class="form-group">
                <label for="emgcy-type">비상유형 *</label>
                <select id="emgcy-type" v-model="emergencyForm.emgcy_type" required>
                  <option value="사고">사고</option>
                  <option value="고장">고장</option>
                  <option value="교통체증">교통체증</option>
                  <option value="기타">기타</option>
                </select>
              </div>
              <div class="form-group">
                <label for="emgcy-date">발생일시 *</label>
                <input type="datetime-local" id="emgcy-date" v-model="emergencyForm.emgcy_date" required />
              </div>
              <div class="form-group">
                <label for="emgcy-location">발생위치 *</label>
                <input type="text" id="emgcy-location" v-model="emergencyForm.emgcy_location" required />
              </div>
              <div class="form-group">
                <label for="emgcy-description">내용 *</label>
                <textarea id="emgcy-description" v-model="emergencyForm.emgcy_description" rows="3" required></textarea>
              </div>
              <div class="form-group">
                <label for="emgcy-stat-cd">처리상태 *</label>
                <select id="emgcy-stat-cd" v-model="emergencyForm.emgcy_stat_cd" required>
                  <option value="01">접수</option>
                  <option value="02">처리중</option>
                  <option value="03">처리완료</option>
                  <option value="04">종료</option>
                </select>
              </div>
            </div>
            <div class="form-actions">
              <button type="button" class="btn" @click="closeEmergencyDetail">취소</button>
              <button type="submit" class="btn btn-primary">저장</button>
            </div>
          </form>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
const api = inject('$api')
import { useAppStore } from '@/stores/app'
import { ref, computed, onMounted } from 'vue'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'
import ExcelJS from 'exceljs'
import { useRouter } from 'vue-router'

const { t } = useI18n()
const useToast = useToastStore()
const appStore = useAppStore()
const router = useRouter()

const loading = ref(false)
const dispatchList = ref([])
const orderList = ref([])
const vehicleList = ref([])
const driverList = ref([])
const emergencyList = ref([])
const totalCount = ref(0)

// 모달 상태
const showDispatchDetail = ref(false)
const dispatch = ref(null)
const dispatchForm = ref({
  dsptch_id: '',
  dsptch_no: '',
  dsptch_date: '',
  ordr_id: '',
  car_id: '',
  driver_id: '',
  dsptch_stat_cd: '01'
})

// 우측 슬라이드 패널 관련
const showSlidePanel = ref(false)
const slidePanelTitle = ref('')
const selectedDispatch = ref(null)

// 비상상황 관련
const showEmergencyDetail = ref(false)
const emergency = ref(null)
const emergencyForm = ref({
  emgcy_id: '',
  emgcy_type: '사고',
  emgcy_date: '',
  emgcy_location: '',
  emgcy_description: '',
  emgcy_stat_cd: '01'
})

// 페이징 관련 변수
const page = ref(1)
const itemsPerPage = ref(10)
const itemsPerPageOptions = computed(() => [
  { value: 5, title: '5' },
  { value: 10, title: '10' },
  { value: 20, title: '20' },
  { value: 50, title: '50' },
  { value: -1, title: '전체' },
])

const condition = ref({
  startDate: '',
  endDate: '',
  dispatchNumber: '',
  vehicleNumber: '',
  status: ''
})

const statusOptions = [
  { name: '전체', value: '' },
  { name: '배차요청', value: '01' },
  { name: '배차완료', value: '02' },
  { name: '운송시작', value: '03' },
  { name: '운송완료', value: '04' },
  { name: '취소', value: '99' }
]

onMounted(() => {
  fetchList()
  fetchOrderList()
  fetchVehicleList()
  fetchDriverList()
})

const fetchList = async () => {
  try {
    loading.value = true
    const response = await api.get('/api/tms/dispatch/list', {
      params: {
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        comId: appStore.userInfo?.comId || '',
        dsptchNo: condition.value.dispatchNumber,
        carId: condition.value.vehicleNumber,
        dsptchStsCd: condition.value.status,
        startDate: condition.value.startDate,
        endDate: condition.value.endDate,
        page: page.value,
        size: itemsPerPage.value === -1 ? 1000 : itemsPerPage.value
      }
    })
    if (response.data) {
      dispatchList.value = response.data.list || []
      totalCount.value = response.data.totalCount || 0
    }
  } catch (err) {
    console.error('Failed to fetch dispatch list:', err)
    useToast.showToast('배차 목록 조회 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const fetchOrderList = async () => {
  try {
    const response = await api.get('/api/tms/order/list', {
      params: {
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        page: 1,
        size: 1000
      }
    })
    if (response.data) {
      orderList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch order list:', err)
  }
}

const fetchVehicleList = async () => {
  try {
    const response = await api.get('/api/tms/vehicle/list', {
      params: {
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        page: 1,
        size: 1000
      }
    })
    if (response.data) {
      vehicleList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch vehicle list:', err)
  }
}

const fetchDriverList = async () => {
  try {
    const response = await api.get('/api/tms/vehicle/drivers', {
      params: {
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        page: 1,
        size: 1000
      }
    })
    if (response.data) {
      driverList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch driver list:', err)
  }
}

const openDispatchDetail = (item) => {
  dispatch.value = item
  if (item) {
    // 수정 모드
    dispatchForm.value = {
      dsptch_id: item.dsptch_id || '',
      dsptch_no: item.dsptch_no || '',
      dsptch_date: item.dsptch_date || '',
      ordr_id: item.ordr_id || '',
      car_id: item.car_id || '',
      driver_id: item.driver_id || '',
      dsptch_stat_cd: item.dsptch_stat_cd || '01'
    }
  } else {
    // 신규 등록 모드
    dispatchForm.value = {
      dsptch_id: '',
      dsptch_no: '',
      dsptch_date: '',
      ordr_id: '',
      car_id: '',
      driver_id: '',
      dsptch_stat_cd: '01'
    }
  }
  showDispatchDetail.value = true
}

const closeDispatchDetail = () => {
  showDispatchDetail.value = false
  dispatch.value = null
  dispatchForm.value = {
    dsptch_id: '',
    dsptch_no: '',
    dsptch_date: '',
    ordr_id: '',
    car_id: '',
    driver_id: '',
    dsptch_stat_cd: '01'
  }
}

const saveDispatch = async () => {
  try {
    loading.value = true
    
    const payload = {
      ...dispatchForm.value,
      houseCd: appStore.userInfo?.houseCd || '',
      comCd: appStore.userInfo?.comCd || '',
      comId: appStore.userInfo?.comId || ''
    }
    
    if (dispatch.value) {
      // 수정
      await api.put(`/api/tms/dispatch/${dispatch.value.dsptch_id}`, payload)
      useToast.showToast('배차 정보가 수정되었습니다.', 'success')
    } else {
      // 신규 등록
      await api.post('/api/tms/dispatch', payload)
      useToast.showToast('배차가 등록되었습니다.', 'success')
    }
    
    closeDispatchDetail()
    fetchList()
  } catch (err) {
    console.error('Failed to save dispatch:', err)
    useToast.showToast('배차 저장 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const deleteDispatch = async (item) => {
  if (!confirm('정말로 이 배차를 삭제하시겠습니까?')) {
    return
  }
  
  try {
    loading.value = true
    await api.delete(`/api/tms/dispatch/${item.dsptch_id}`)
    useToast.showToast('배차가 삭제되었습니다.', 'success')
    fetchList()
  } catch (err) {
    console.error('Failed to delete dispatch:', err)
    useToast.showToast('배차 삭제 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const openOrderDispatchDetail = (item) => {
  // 주문/배차 상세정보 화면으로 이동
  router.push({
    name: 'OrderDispatchDetail',
    params: { orderId: item.ordr_id },
    query: { orderNo: item.ordr_no }
  })
}

// 우측 슬라이드 패널 관련 함수들
const openEmergencyInfo = async (item) => {
  selectedDispatch.value = item
  slidePanelTitle.value = `${item.dsptch_no} - 비상상황 관리`
  showSlidePanel.value = true
  await fetchEmergencyList()
}

const closeSlidePanel = () => {
  showSlidePanel.value = false
  slidePanelTitle.value = ''
  selectedDispatch.value = null
  emergencyList.value = []
}

const fetchEmergencyList = async () => {
  try {
    const response = await api.get('/api/tms/emergency/list', {
      params: {
        dsptchId: selectedDispatch.value?.dsptch_id,
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        page: 1,
        size: 1000
      }
    })
    if (response.data) {
      emergencyList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch emergency list:', err)
    useToast.showToast('비상상황 목록 조회 중 오류가 발생했습니다.', 'error')
  }
}

// 비상상황 CRUD 함수들
const openEmergencyDetail = (item) => {
  emergency.value = item
  if (item) {
    // 수정 모드
    emergencyForm.value = {
      emgcy_id: item.emgcy_id || '',
      emgcy_type: item.emgcy_type || '사고',
      emgcy_date: item.emgcy_date || '',
      emgcy_location: item.emgcy_location || '',
      emgcy_description: item.emgcy_description || '',
      emgcy_stat_cd: item.emgcy_stat_cd || '01'
    }
  } else {
    // 신규 등록 모드
    emergencyForm.value = {
      emgcy_id: '',
      emgcy_type: '사고',
      emgcy_date: '',
      emgcy_location: '',
      emgcy_description: '',
      emgcy_stat_cd: '01'
    }
  }
  showEmergencyDetail.value = true
}

const closeEmergencyDetail = () => {
  showEmergencyDetail.value = false
  emergency.value = null
  emergencyForm.value = {
    emgcy_id: '',
    emgcy_type: '사고',
    emgcy_date: '',
    emgcy_location: '',
    emgcy_description: '',
    emgcy_stat_cd: '01'
  }
}

const saveEmergency = async () => {
  try {
    loading.value = true
    
    const payload = {
      ...emergencyForm.value,
      dsptchId: selectedDispatch.value?.dsptch_id,
      houseCd: appStore.userInfo?.houseCd || '',
      comCd: appStore.userInfo?.comCd || '',
      comId: appStore.userInfo?.comId || ''
    }
    
    if (emergency.value) {
      // 수정
      await api.put(`/api/tms/emergency/${emergency.value.emgcy_id}`, payload)
      useToast.showToast('비상상황 정보가 수정되었습니다.', 'success')
    } else {
      // 신규 등록
      await api.post('/api/tms/emergency', payload)
      useToast.showToast('비상상황이 등록되었습니다.', 'success')
    }
    
    closeEmergencyDetail()
    fetchEmergencyList()
  } catch (err) {
    console.error('Failed to save emergency:', err)
    useToast.showToast('비상상황 저장 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const deleteEmergency = async (item) => {
  if (!confirm('정말로 이 비상상황을 삭제하시겠습니까?')) {
    return
  }
  
  try {
    loading.value = true
    await api.delete(`/api/tms/emergency/${item.emgcy_id}`)
    useToast.showToast('비상상황이 삭제되었습니다.', 'success')
    fetchEmergencyList()
  } catch (err) {
    console.error('Failed to delete emergency:', err)
    useToast.showToast('비상상황 삭제 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const search = () => {
  fetchList()
}

const reset = () => {
  condition.value = {
    startDate: '',
    endDate: '',
    dispatchNumber: '',
    vehicleNumber: '',
    status: ''
  }
  fetchList()
}

const getStatusClass = (status) => {
  switch (status) {
    case '01':
      return 'status-warning'
    case '02':
      return 'status-primary'
    case '03':
      return 'status-info'
    case '04':
      return 'status-success'
    case '99':
      return 'status-error'
    default:
      return 'status-unknown'
  }
}

const getStatusName = (status) => {
  switch (status) {
    case '01':
      return '배차요청'
    case '02':
      return '배차완료'
    case '03':
      return '운송시작'
    case '04':
      return '운송완료'
    case '99':
      return '취소'
    default:
      return '미분류'
  }
}

const getEmergencyTypeName = (type) => {
  const typeMap = {
    '사고': '사고',
    '고장': '고장',
    '교통체증': '교통체증',
    '기타': '기타'
  }
  return typeMap[type] || type
}

const getEmergencyStatusClass = (status) => {
  switch (status) {
    case '01':
      return 'status-warning'
    case '02':
      return 'status-info'
    case '03':
      return 'status-success'
    case '04':
      return 'status-primary'
    default:
      return 'status-unknown'
  }
}

const getEmergencyStatusName = (status) => {
  switch (status) {
    case '01':
      return '접수'
    case '02':
      return '처리중'
    case '03':
      return '처리완료'
    case '04':
      return '종료'
    default:
      return '미분류'
  }
}

const formatDate = (dateString) => {
  if (!dateString) return '-'
  const date = new Date(dateString)
  return date.toLocaleDateString('ko-KR')
}

const formatDateTime = (dateString) => {
  if (!dateString) return '-'
  const date = new Date(dateString)
  return date.toLocaleString('ko-KR')
}

const downloadExcel = async (fileName) => {
  const workbook = new ExcelJS.Workbook()
  const worksheet = workbook.addWorksheet(fileName)
  
  // 헤더 추가
  worksheet.addRow(['번호', '배차번호', '배차일', '주문번호', '운송사명', '차량번호', '기사명', '연락처', '상태'])
  
  // 데이터 추가
  dispatchList.value.forEach((item, index) => {
    worksheet.addRow([
      index + 1,
      item.dsptch_no,
      formatDate(item.dsptch_date),
      item.ordr_no,
      item.tr_nm,
      item.car_reg_no,
      item.driver_nm,
      item.driver_pno,
      getStatusName(item.dsptch_stat_cd)
    ])
  })
  
  // 엑셀 파일 다운로드
  const buffer = await workbook.xlsx.writeBuffer()
  const blob = new Blob([buffer], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
  const url = window.URL.createObjectURL(blob)
  const link = document.createElement('a')
  link.href = url
  link.setAttribute('download', fileName + '.xlsx')
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
}
</script>

<style scoped>
.dispatch-management-container {
  display: flex;
  height: 100vh;
  position: relative;
}

.main-content {
  flex-grow: 1;
  padding: 20px;
  background-color: #f0f2f5;
  overflow-y: auto;
  transition: margin-right 0.3s ease;
}

.main-content.slide-open {
  margin-right: 400px;
}

h2 {
  color: #333;
  margin-bottom: 20px;
}

.section-container {
  background-color: white;
  padding: 20px;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 1px 3px rgba(0,0,0,0.1);
}

h3 {
  font-size: 1.1em;
  color: #333;
  margin-bottom: 20px;
  border-bottom: 1px solid #eee;
  padding-bottom: 10px;
}

.form-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.form-group {
  display: flex;
  flex-direction: column;
}

.form-group label {
  margin-bottom: 5px;
  font-weight: bold;
  color: #555;
  font-size: 0.9em;
}

.form-group input,
.form-group select,
.form-group textarea {
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
  width: 100%;
}

.form-group input[type="text"] {
  width: calc(100% - 30px);
  display: inline-block;
  vertical-align: middle;
}

.form-group .search-btn {
  width: 28px;
  height: 28px;
  border: 1px solid #ccc;
  background-color: #f0f0f0;
  cursor: pointer;
  display: inline-block;
  vertical-align: middle;
  margin-left: -1px;
  border-radius: 0 4px 4px 0;
}

.form-actions {
  display: flex;
  justify-content: center;
  gap: 10px;
  margin-top: 20px;
}

.table-actions {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.table-info {
  color: #666;
  font-size: 0.9em;
}

.table-buttons {
  display: flex;
  gap: 10px;
}

.table-container {
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
}

th, td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #eee;
  white-space: nowrap;
}

th {
  background-color: #f8f9fa;
  font-weight: bold;
  color: #333;
}

tbody tr:hover {
  background-color: #f1f1f1;
}

.text-link {
  color: #007bff;
  text-decoration: none;
}

.text-link:hover {
  text-decoration: underline;
}

.status {
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 0.8em;
  color: white;
  font-weight: 500;
}

.status-warning { background-color: #ffc107; color: #333; }
.status-primary { background-color: #007bff; }
.status-info { background-color: #17a2b8; }
.status-success { background-color: #28a745; }
.status-error { background-color: #dc3545; }
.status-unknown { background-color: #6c757d; }

.btn {
  padding: 8px 16px;
  border: 1px solid #ccc;
  border-radius: 4px;
  background-color: #f0f0f0;
  cursor: pointer;
  font-size: 0.9em;
  transition: all 0.2s;
}

.btn:hover {
  background-color: #e0e0e0;
}

.btn-primary {
  background-color: #007bff;
  color: white;
  border-color: #007bff;
}

.btn-primary:hover {
  background-color: #0056b3;
}

.btn-success {
  background-color: #28a745;
  color: white;
  border-color: #28a745;
}

.btn-success:hover {
  background-color: #1e7e34;
}

.btn-warning {
  background-color: #ffc107;
  color: #333;
  border-color: #ffc107;
}

.btn-warning:hover {
  background-color: #e0a800;
}

.btn-danger {
  background-color: #dc3545;
  color: white;
  border-color: #dc3545;
}

.btn-danger:hover {
  background-color: #c82333;
}

.btn-small {
  padding: 4px 8px;
  font-size: 0.8em;
  margin-right: 5px;
}

/* 우측 슬라이드 패널 */
.slide-panel {
  position: fixed;
  top: 0;
  right: -400px;
  width: 400px;
  height: 100vh;
  background-color: white;
  box-shadow: -2px 0 10px rgba(0,0,0,0.1);
  transition: right 0.3s ease;
  z-index: 1000;
  overflow-y: auto;
}

.slide-panel.slide-in {
  right: 0;
}

.slide-panel-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid #eee;
  background-color: #f8f9fa;
}

.slide-panel-header h3 {
  margin: 0;
  color: #333;
  font-size: 1.1em;
}

.slide-panel-body {
  padding: 20px;
}

.panel-actions {
  margin-bottom: 15px;
}

/* 모달 스타일 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
}

.modal-content {
  background-color: white;
  border-radius: 8px;
  width: 90%;
  max-width: 600px;
  max-height: 90vh;
  overflow-y: auto;
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid #eee;
}

.modal-header h3 {
  margin: 0;
  color: #333;
}

.close-btn {
  background: none;
  border: none;
  font-size: 24px;
  cursor: pointer;
  color: #999;
}

.close-btn:hover {
  color: #333;
}

.modal-body {
  padding: 20px;
}

.form-group.full-width {
  grid-column: 1 / -1;
}
</style>