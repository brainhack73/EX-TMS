<template>
  <div class="order-dispatch-detail-container">
    <div class="main-content">
      <h2>주문/배차 상세정보</h2>

      <!-- 주문정보 입력 -->
      <div class="section-container">
        <h3>주문정보 입력</h3>
        <div class="form-grid">
          <div class="form-group">
            <label for="ordr-no">주문번호 *</label>
            <input type="text" id="ordr-no" v-model="orderForm.ordr_no" required />
          </div>
          <div class="form-group">
            <label for="ordr-date">주문일 *</label>
            <input type="date" id="ordr-date" v-model="orderForm.ordr_date" required />
          </div>
          <div class="form-group">
            <label for="shpr-id">화주 *</label>
            <select id="shpr-id" v-model="orderForm.shpr_id" @change="onClientChange" required>
              <option value="">화주 선택</option>
              <option v-for="client in clientList" :key="client.clnt_id" :value="client.clnt_id">
                {{ client.clnt_nm }}
              </option>
            </select>
          </div>
          <div class="form-group">
            <label for="item-id">품목 *</label>
            <select id="item-id" v-model="orderForm.item_id" required>
              <option value="">품목 선택</option>
              <option v-for="item in clientItemList" :key="item.item_id" :value="item.item_id">
                {{ item.item_nm }} ({{ item.item_cd }})
              </option>
            </select>
          </div>
          <div class="form-group">
            <label for="quantity">수량 *</label>
            <input type="number" id="quantity" v-model="orderForm.quantity" required />
          </div>
          <div class="form-group">
            <label for="from-addr">상차지 *</label>
            <input type="text" id="from-addr" v-model="orderForm.from_addr" required />
          </div>
          <div class="form-group">
            <label for="to-addr">하차지 *</label>
            <input type="text" id="to-addr" v-model="orderForm.to_addr" required />
          </div>
          <div class="form-group">
            <label for="ordr-stat-cd">주문상태 *</label>
            <select id="ordr-stat-cd" v-model="orderForm.ordr_stat_cd" required>
              <option value="01">주문접수</option>
              <option value="02">배차요청</option>
              <option value="03">배차완료</option>
              <option value="04">운송중</option>
              <option value="05">운송완료</option>
              <option value="99">취소</option>
            </select>
          </div>
        </div>
        <div class="form-actions">
          <button class="btn btn-primary" @click="saveOrder">주문저장</button>
        </div>
      </div>

      <!-- 배차정보 입력 -->
      <div class="section-container">
        <h3>배차정보 입력</h3>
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
          <button class="btn btn-success" @click="addDispatch">배차추가</button>
        </div>
      </div>

      <!-- 배차 상세정보 -->
      <div class="section-container">
        <h3>배차 상세정보</h3>
        <div class="table-container">
          <table>
            <thead>
              <tr>
                <th>번호</th>
                <th>배차번호</th>
                <th>차량번호</th>
                <th>기사명</th>
                <th>연락처</th>
                <th>배차일</th>
                <th>상태</th>
                <th>관리</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(item, index) in dispatchList" :key="index">
                <td>{{ index + 1 }}</td>
                <td>{{ item.dsptch_no }}</td>
                <td>{{ item.car_reg_no }}</td>
                <td>{{ item.driver_nm }}</td>
                <td>{{ item.driver_pno }}</td>
                <td>{{ formatDate(item.dsptch_date) }}</td>
                <td>
                  <span class="status" :class="getDispatchStatusClass(item.dsptch_stat_cd)">
                    {{ getDispatchStatusName(item.dsptch_stat_cd) }}
                  </span>
                </td>
                <td>
                  <button class="btn-small btn-primary" @click="editDispatch(item)">수정</button>
                  <button class="btn-small btn-danger" @click="deleteDispatch(item)">삭제</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>

      <!-- 비상상황 관리 -->
      <div class="section-container">
        <h3>비상상황 관리</h3>
        <div class="table-actions">
          <div class="table-info">
            <span>총 {{ emergencyList.length }}건</span>
          </div>
          <div class="table-buttons">
            <button class="btn btn-warning" @click="openEmergencyDetail(null)">비상상황 등록</button>
          </div>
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

      <!-- 운송상태 정보 -->
      <div class="section-container">
        <h3>운송상태 정보</h3>
        <div class="table-container">
          <table>
            <thead>
              <tr>
                <th>번호</th>
                <th>상태변경일시</th>
                <th>상태</th>
                <th>위치</th>
                <th>비고</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(item, index) in transportStatusList" :key="index">
                <td>{{ index + 1 }}</td>
                <td>{{ formatDateTime(item.status_date) }}</td>
                <td>
                  <span class="status" :class="getTransportStatusClass(item.status_cd)">
                    {{ getTransportStatusName(item.status_cd) }}
                  </span>
                </td>
                <td>{{ item.location }}</td>
                <td>{{ item.remark }}</td>
              </tr>
            </tbody>
          </table>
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
import { useRoute } from 'vue-router'

const { t } = useI18n()
const useToast = useToastStore()
const appStore = useAppStore()
const route = useRoute()

const loading = ref(false)
const orderId = ref(route.params.orderId)
const orderNo = ref(route.query.orderNo)

// 주문 정보
const orderForm = ref({
  ordr_id: '',
  ordr_no: '',
  ordr_date: '',
  shpr_id: '',
  item_id: '',
  quantity: '',
  from_addr: '',
  to_addr: '',
  ordr_stat_cd: '01',
  remark: ''
})

// 배차 정보
const dispatchForm = ref({
  dsptch_id: '',
  dsptch_no: '',
  dsptch_date: '',
  car_id: '',
  driver_id: '',
  dsptch_stat_cd: '01'
})

// 비상상황 정보
const emergencyForm = ref({
  emgcy_id: '',
  emgcy_type: '사고',
  emgcy_date: '',
  emgcy_location: '',
  emgcy_description: '',
  emgcy_stat_cd: '01'
})

// 목록 데이터
const clientList = ref([])
const clientItemList = ref([])
const vehicleList = ref([])
const driverList = ref([])
const dispatchList = ref([])
const emergencyList = ref([])
const transportStatusList = ref([])

// 모달 상태
const showEmergencyDetail = ref(false)
const emergency = ref(null)

onMounted(() => {
  if (orderId.value) {
    fetchOrderDetail()
  }
  fetchClientList()
  fetchVehicleList()
  fetchDriverList()
  fetchDispatchList()
  fetchEmergencyList()
  fetchTransportStatusList()
})

const fetchOrderDetail = async () => {
  try {
    const response = await api.get(`/api/tms/order/${orderId.value}`)
    if (response.data) {
      const orderData = response.data
      orderForm.value = {
        ordr_id: orderData.ordr_id || '',
        ordr_no: orderData.ordr_no || '',
        ordr_date: orderData.ordr_date || '',
        shpr_id: orderData.shpr_id || '',
        item_id: orderData.item_id || '',
        quantity: orderData.quantity || '',
        from_addr: orderData.from_addr || '',
        to_addr: orderData.to_addr || '',
        ordr_stat_cd: orderData.ordr_stat_cd || '01',
        remark: orderData.remark || ''
      }
      if (orderData.shpr_id) {
        await fetchClientItems(orderData.shpr_id)
      }
    }
  } catch (err) {
    console.error('Failed to fetch order detail:', err)
    useToast.showToast('주문 상세 정보 조회 중 오류가 발생했습니다.', 'error')
  }
}

const fetchClientList = async () => {
  try {
    const response = await api.get('/api/tms/client/list', {
      params: {
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        page: 1,
        size: 1000
      }
    })
    if (response.data) {
      clientList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch client list:', err)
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

const fetchDispatchList = async () => {
  try {
    const response = await api.get('/api/tms/dispatch/list', {
      params: {
        ordrId: orderId.value,
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        page: 1,
        size: 1000
      }
    })
    if (response.data) {
      dispatchList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch dispatch list:', err)
  }
}

const fetchEmergencyList = async () => {
  try {
    const response = await api.get('/api/tms/emergency/list', {
      params: {
        ordrId: orderId.value,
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
  }
}

const fetchTransportStatusList = async () => {
  try {
    const response = await api.get('/api/tms/transport/status', {
      params: {
        ordrId: orderId.value,
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        page: 1,
        size: 1000
      }
    })
    if (response.data) {
      transportStatusList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch transport status list:', err)
  }
}

const onClientChange = async () => {
  if (orderForm.value.shpr_id) {
    await fetchClientItems(orderForm.value.shpr_id)
  } else {
    clientItemList.value = []
  }
}

const fetchClientItems = async (clientId) => {
  try {
    const response = await api.get('/api/tms/client/items', {
      params: {
        clntId: clientId
      }
    })
    if (response.data) {
      clientItemList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch client items:', err)
  }
}

const saveOrder = async () => {
  try {
    loading.value = true
    
    const payload = {
      ...orderForm.value,
      houseCd: appStore.userInfo?.houseCd || '',
      comCd: appStore.userInfo?.comCd || '',
      comId: appStore.userInfo?.comId || ''
    }
    
    if (orderForm.value.ordr_id) {
      // 수정
      await api.put(`/api/tms/order/${orderForm.value.ordr_id}`, payload)
      useToast.showToast('주문 정보가 수정되었습니다.', 'success')
    } else {
      // 신규 등록
      const response = await api.post('/api/tms/order', payload)
      orderForm.value.ordr_id = response.data.ordr_id
      orderId.value = response.data.ordr_id
      useToast.showToast('주문이 등록되었습니다.', 'success')
    }
  } catch (err) {
    console.error('Failed to save order:', err)
    useToast.showToast('주문 저장 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const addDispatch = async () => {
  try {
    loading.value = true
    
    const payload = {
      ...dispatchForm.value,
      ordrId: orderId.value,
      houseCd: appStore.userInfo?.houseCd || '',
      comCd: appStore.userInfo?.comCd || '',
      comId: appStore.userInfo?.comId || ''
    }
    
    await api.post('/api/tms/dispatch', payload)
    useToast.showToast('배차가 등록되었습니다.', 'success')
    
    // 폼 초기화
    dispatchForm.value = {
      dsptch_id: '',
      dsptch_no: '',
      dsptch_date: '',
      car_id: '',
      driver_id: '',
      dsptch_stat_cd: '01'
    }
    
    fetchDispatchList()
  } catch (err) {
    console.error('Failed to add dispatch:', err)
    useToast.showToast('배차 등록 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const editDispatch = (item) => {
  dispatchForm.value = {
    dsptch_id: item.dsptch_id,
    dsptch_no: item.dsptch_no,
    dsptch_date: item.dsptch_date,
    car_id: item.car_id,
    driver_id: item.driver_id,
    dsptch_stat_cd: item.dsptch_stat_cd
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
    fetchDispatchList()
  } catch (err) {
    console.error('Failed to delete dispatch:', err)
    useToast.showToast('배차 삭제 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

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
      ordrId: orderId.value,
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

// 상태 관련 함수들
const getDispatchStatusClass = (status) => {
  switch (status) {
    case '01': return 'status-warning'
    case '02': return 'status-primary'
    case '03': return 'status-info'
    case '04': return 'status-success'
    case '99': return 'status-error'
    default: return 'status-unknown'
  }
}

const getDispatchStatusName = (status) => {
  switch (status) {
    case '01': return '배차요청'
    case '02': return '배차완료'
    case '03': return '운송시작'
    case '04': return '운송완료'
    case '99': return '취소'
    default: return '미분류'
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
    case '01': return 'status-warning'
    case '02': return 'status-info'
    case '03': return 'status-success'
    case '04': return 'status-primary'
    default: return 'status-unknown'
  }
}

const getEmergencyStatusName = (status) => {
  switch (status) {
    case '01': return '접수'
    case '02': return '처리중'
    case '03': return '처리완료'
    case '04': return '종료'
    default: return '미분류'
  }
}

const getTransportStatusClass = (status) => {
  switch (status) {
    case '01': return 'status-info'
    case '02': return 'status-warning'
    case '03': return 'status-primary'
    case '04': return 'status-success'
    default: return 'status-unknown'
  }
}

const getTransportStatusName = (status) => {
  switch (status) {
    case '01': return '상차완료'
    case '02': return '운송중'
    case '03': return '하차완료'
    case '04': return '운송완료'
    default: return '미분류'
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
</script>

<style scoped>
.order-dispatch-detail-container {
  display: flex;
  height: 100vh;
}

.main-content {
  flex-grow: 1;
  padding: 20px;
  background-color: #f0f2f5;
  overflow-y: auto;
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
