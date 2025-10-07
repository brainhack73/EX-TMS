<template>
  <div class="transportation-statistics-container">
    <div class="main-content">
      <h2>운송 통계</h2>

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
            <label for="carrier">운송사</label>
            <select id="carrier" v-model="condition.carrierId">
              <option value="">전체</option>
              <option v-for="carrier in carrierList" :key="carrier.tr_id" :value="carrier.tr_id">
                {{ carrier.tr_nm }}
              </option>
            </select>
          </div>
          <div class="form-group">
            <label for="vehicle">차량</label>
            <select id="vehicle" v-model="condition.vehicleId">
              <option value="">전체</option>
              <option v-for="vehicle in vehicleList" :key="vehicle.car_id" :value="vehicle.car_id">
                {{ vehicle.car_reg_no }}
              </option>
            </select>
          </div>
        </div>
        <div class="form-actions">
          <button class="btn btn-primary" @click="search">검색</button>
          <button class="btn" @click="reset">초기화</button>
        </div>
      </div>

      <!-- 통계 탭 -->
      <div class="section-container">
        <div class="tab-container">
          <div class="tab-header">
            <button 
              v-for="tab in tabs" 
              :key="tab.id"
              class="tab-button"
              :class="{ active: activeTab === tab.id }"
              @click="setActiveTab(tab.id)"
            >
              {{ tab.name }}
            </button>
          </div>
          <div class="tab-content">
            <!-- 주문 통계 탭 -->
            <div v-if="activeTab === 'orders'" class="tab-panel">
              <div class="statistics-grid">
                <div class="stat-card">
                  <div class="stat-icon">📋</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ orderStats.totalOrders }}</div>
                    <div class="stat-label">총 주문수</div>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">✅</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ orderStats.completedOrders }}</div>
                    <div class="stat-label">완료 주문수</div>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">⏳</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ orderStats.pendingOrders }}</div>
                    <div class="stat-label">진행중 주문수</div>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">❌</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ orderStats.cancelledOrders }}</div>
                    <div class="stat-label">취소 주문수</div>
                  </div>
                </div>
              </div>
              
              <div class="table-container">
                <table>
                  <thead>
                    <tr>
                      <th>날짜</th>
                      <th>주문수</th>
                      <th>완료수</th>
                      <th>진행중</th>
                      <th>취소수</th>
                      <th>완료율</th>
                    </tr>
                  </thead>
                  <tbody>
                    <tr v-for="(item, index) in orderStatisticsList" :key="index">
                      <td>{{ item.date }}</td>
                      <td>{{ item.total }}</td>
                      <td>{{ item.completed }}</td>
                      <td>{{ item.pending }}</td>
                      <td>{{ item.cancelled }}</td>
                      <td>{{ item.completionRate }}%</td>
                    </tr>
                  </tbody>
                </table>
              </div>
            </div>

            <!-- 배차 통계 탭 -->
            <div v-if="activeTab === 'dispatch'" class="tab-panel">
              <div class="statistics-grid">
                <div class="stat-card">
                  <div class="stat-icon">🚛</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ dispatchStats.totalDispatch }}</div>
                    <div class="stat-label">총 배차수</div>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">✅</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ dispatchStats.completedDispatch }}</div>
                    <div class="stat-label">완료 배차수</div>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">⏳</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ dispatchStats.pendingDispatch }}</div>
                    <div class="stat-label">진행중 배차수</div>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">📊</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ dispatchStats.dispatchRate }}%</div>
                    <div class="stat-label">배차율</div>
                  </div>
                </div>
              </div>
              
              <div class="table-container">
                <table>
                  <thead>
                    <tr>
                      <th>운송사</th>
                      <th>배차수</th>
                      <th>완료수</th>
                      <th>진행중</th>
                      <th>완료율</th>
                    </tr>
                  </thead>
                  <tbody>
                    <tr v-for="(item, index) in dispatchStatisticsList" :key="index">
                      <td>{{ item.carrierName }}</td>
                      <td>{{ item.total }}</td>
                      <td>{{ item.completed }}</td>
                      <td>{{ item.pending }}</td>
                      <td>{{ item.completionRate }}%</td>
                    </tr>
                  </tbody>
                </table>
              </div>
            </div>

            <!-- 차량 통계 탭 -->
            <div v-if="activeTab === 'vehicles'" class="tab-panel">
              <div class="statistics-grid">
                <div class="stat-card">
                  <div class="stat-icon">🚗</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ vehicleStats.totalVehicles }}</div>
                    <div class="stat-label">총 차량수</div>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">✅</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ vehicleStats.availableVehicles }}</div>
                    <div class="stat-label">운행가능</div>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">⏳</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ vehicleStats.runningVehicles }}</div>
                    <div class="stat-label">운행중</div>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">🔧</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ vehicleStats.maintenanceVehicles }}</div>
                    <div class="stat-label">정비중</div>
                  </div>
                </div>
              </div>
              
              <div class="table-container">
                <table>
                  <thead>
                    <tr>
                      <th>차량번호</th>
                      <th>운송사</th>
                      <th>기사명</th>
                      <th>상태</th>
                      <th>운행일수</th>
                      <th>운행거리</th>
                    </tr>
                  </thead>
                  <tbody>
                    <tr v-for="(item, index) in vehicleStatisticsList" :key="index">
                      <td>{{ item.carRegNo }}</td>
                      <td>{{ item.carrierName }}</td>
                      <td>{{ item.driverName }}</td>
                      <td>
                        <span class="status" :class="getVehicleStatusClass(item.status)">
                          {{ getVehicleStatusName(item.status) }}
                        </span>
                      </td>
                      <td>{{ item.operatingDays }}일</td>
                      <td>{{ item.operatingDistance }}km</td>
                    </tr>
                  </tbody>
                </table>
              </div>
            </div>

            <!-- 비상상황 통계 탭 -->
            <div v-if="activeTab === 'emergency'" class="tab-panel">
              <div class="statistics-grid">
                <div class="stat-card">
                  <div class="stat-icon">🚨</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ emergencyStats.totalEmergency }}</div>
                    <div class="stat-label">총 비상상황</div>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">🔴</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ emergencyStats.accidentCount }}</div>
                    <div class="stat-label">사고</div>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">🔧</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ emergencyStats.breakdownCount }}</div>
                    <div class="stat-label">고장</div>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">🚦</div>
                  <div class="stat-content">
                    <div class="stat-value">{{ emergencyStats.trafficCount }}</div>
                    <div class="stat-label">교통체증</div>
                  </div>
                </div>
              </div>
              
              <div class="table-container">
                <table>
                  <thead>
                    <tr>
                      <th>날짜</th>
                      <th>비상상황수</th>
                      <th>사고</th>
                      <th>고장</th>
                      <th>교통체증</th>
                      <th>기타</th>
                    </tr>
                  </thead>
                  <tbody>
                    <tr v-for="(item, index) in emergencyStatisticsList" :key="index">
                      <td>{{ item.date }}</td>
                      <td>{{ item.total }}</td>
                      <td>{{ item.accident }}</td>
                      <td>{{ item.breakdown }}</td>
                      <td>{{ item.traffic }}</td>
                      <td>{{ item.other }}</td>
                    </tr>
                  </tbody>
                </table>
              </div>
            </div>
          </div>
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

const { t } = useI18n()
const useToast = useToastStore()
const appStore = useAppStore()

const loading = ref(false)
const activeTab = ref('orders')

// 탭 정의
const tabs = [
  { id: 'orders', name: '주문 통계' },
  { id: 'dispatch', name: '배차 통계' },
  { id: 'vehicles', name: '차량 통계' },
  { id: 'emergency', name: '비상상황 통계' }
]

// 검색 조건
const condition = ref({
  startDate: '',
  endDate: '',
  carrierId: '',
  vehicleId: ''
})

// 목록 데이터
const carrierList = ref([])
const vehicleList = ref([])

// 통계 데이터
const orderStats = ref({
  totalOrders: 0,
  completedOrders: 0,
  pendingOrders: 0,
  cancelledOrders: 0
})

const dispatchStats = ref({
  totalDispatch: 0,
  completedDispatch: 0,
  pendingDispatch: 0,
  dispatchRate: 0
})

const vehicleStats = ref({
  totalVehicles: 0,
  availableVehicles: 0,
  runningVehicles: 0,
  maintenanceVehicles: 0
})

const emergencyStats = ref({
  totalEmergency: 0,
  accidentCount: 0,
  breakdownCount: 0,
  trafficCount: 0
})

// 상세 통계 목록
const orderStatisticsList = ref([])
const dispatchStatisticsList = ref([])
const vehicleStatisticsList = ref([])
const emergencyStatisticsList = ref([])

onMounted(() => {
  fetchCarrierList()
  fetchVehicleList()
  fetchStatistics()
})

const fetchCarrierList = async () => {
  try {
    const response = await api.get('/api/tms/carrier/list', {
      params: {
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        page: 1,
        size: 1000
      }
    })
    if (response.data) {
      carrierList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch carrier list:', err)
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

const fetchStatistics = async () => {
  try {
    loading.value = true
    
    const params = {
      houseCd: appStore.userInfo?.houseCd || '',
      comCd: appStore.userInfo?.comCd || '',
      comId: appStore.userInfo?.comId || '',
      startDate: condition.value.startDate,
      endDate: condition.value.endDate,
      carrierId: condition.value.carrierId,
      vehicleId: condition.value.vehicleId
    }

    // 각 탭별 통계 데이터 조회
    await Promise.all([
      fetchOrderStatistics(params),
      fetchDispatchStatistics(params),
      fetchVehicleStatistics(params),
      fetchEmergencyStatistics(params)
    ])
  } catch (err) {
    console.error('Failed to fetch statistics:', err)
    useToast.showToast('통계 데이터 조회 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const fetchOrderStatistics = async (params) => {
  try {
    const response = await api.get('/api/tms/statistics/orders', { params })
    if (response.data) {
      orderStats.value = response.data.summary || {}
      orderStatisticsList.value = response.data.details || []
    }
  } catch (err) {
    console.error('Failed to fetch order statistics:', err)
  }
}

const fetchDispatchStatistics = async (params) => {
  try {
    const response = await api.get('/api/tms/statistics/dispatch', { params })
    if (response.data) {
      dispatchStats.value = response.data.summary || {}
      dispatchStatisticsList.value = response.data.details || []
    }
  } catch (err) {
    console.error('Failed to fetch dispatch statistics:', err)
  }
}

const fetchVehicleStatistics = async (params) => {
  try {
    const response = await api.get('/api/tms/statistics/vehicles', { params })
    if (response.data) {
      vehicleStats.value = response.data.summary || {}
      vehicleStatisticsList.value = response.data.details || []
    }
  } catch (err) {
    console.error('Failed to fetch vehicle statistics:', err)
  }
}

const fetchEmergencyStatistics = async (params) => {
  try {
    const response = await api.get('/api/tms/statistics/emergency', { params })
    if (response.data) {
      emergencyStats.value = response.data.summary || {}
      emergencyStatisticsList.value = response.data.details || []
    }
  } catch (err) {
    console.error('Failed to fetch emergency statistics:', err)
  }
}

const setActiveTab = (tabId) => {
  activeTab.value = tabId
}

const search = () => {
  fetchStatistics()
}

const reset = () => {
  condition.value = {
    startDate: '',
    endDate: '',
    carrierId: '',
    vehicleId: ''
  }
  fetchStatistics()
}

const getVehicleStatusClass = (status) => {
  switch (status) {
    case '01':
      return 'status-success'
    case '02':
      return 'status-info'
    case '03':
      return 'status-warning'
    case '04':
      return 'status-error'
    default:
      return 'status-unknown'
  }
}

const getVehicleStatusName = (status) => {
  switch (status) {
    case '01':
      return '운행가능'
    case '02':
      return '운행중'
    case '03':
      return '정비중'
    case '04':
      return '사고'
    default:
      return '미분류'
  }
}
</script>

<style scoped>
.transportation-statistics-container {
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
.form-group select {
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

/* 탭 스타일 */
.tab-container {
  border: 1px solid #eee;
  border-radius: 8px;
  overflow: hidden;
}

.tab-header {
  display: flex;
  background-color: #f8f9fa;
  border-bottom: 1px solid #eee;
}

.tab-button {
  flex: 1;
  padding: 15px 20px;
  background: none;
  border: none;
  cursor: pointer;
  font-size: 0.9em;
  font-weight: 500;
  color: #666;
  transition: all 0.2s;
  border-bottom: 3px solid transparent;
}

.tab-button:hover {
  background-color: #e9ecef;
  color: #333;
}

.tab-button.active {
  background-color: white;
  color: #007bff;
  border-bottom-color: #007bff;
}

.tab-content {
  padding: 20px;
}

.tab-panel {
  display: block;
}

/* 통계 카드 스타일 */
.statistics-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 20px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 12px;
  color: white;
  box-shadow: 0 4px 15px rgba(0,0,0,0.1);
}

.stat-card:nth-child(1) {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.stat-card:nth-child(2) {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.stat-card:nth-child(3) {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.stat-card:nth-child(4) {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
}

.stat-icon {
  font-size: 2.5em;
  margin-right: 15px;
}

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 2em;
  font-weight: bold;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 0.9em;
  opacity: 0.9;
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

.status-success { background-color: #28a745; }
.status-info { background-color: #17a2b8; }
.status-warning { background-color: #ffc107; color: #333; }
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
</style>