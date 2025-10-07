<template>
  <div class="emergency-management-container">
    <div class="main-content">
      <h2>비상상황 관리</h2>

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
            <label for="emergency-type">비상유형</label>
            <select id="emergency-type" v-model="condition.emergencyType">
              <option value="">전체</option>
              <option value="사고">사고</option>
              <option value="고장">고장</option>
              <option value="교통체증">교통체증</option>
              <option value="기타">기타</option>
            </select>
          </div>
          <div class="form-group">
            <label for="status">처리상태</label>
            <select id="status" v-model="condition.status">
              <option value="">전체</option>
              <option value="01">접수</option>
              <option value="02">처리중</option>
              <option value="03">처리완료</option>
              <option value="04">종료</option>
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
            <span>총 {{ emergencyList.length }}건</span>
          </div>
          <div class="table-buttons">
            <button class="btn btn-success" @click="openEmergencyDetail(null)">신규비상상황</button>
            <button class="btn btn-warning" @click="downloadExcel('비상상황관리')">엑셀다운로드</button>
          </div>
        </div>

        <div class="table-container">
          <table>
            <thead>
              <tr>
                <th>번호</th>
                <th>비상번호</th>
                <th>발생일시</th>
                <th>배차번호</th>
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
                <td>
                  <a href="#" @click.prevent="openEmergencyDetail(item)" class="text-link">
                    {{ item.emgcy_no }}
                  </a>
                </td>
                <td>{{ formatDateTime(item.emgcy_date) }}</td>
                <td>{{ item.dsptch_no }}</td>
                <td>{{ getEmergencyTypeName(item.emgcy_type) }}</td>
                <td>{{ item.emgcy_location }}</td>
                <td>{{ item.emgcy_description }}</td>
                <td>
                  <span class="status" :class="getStatusClass(item.emgcy_stat_cd)">
                    {{ getStatusName(item.emgcy_stat_cd) }}
                  </span>
                </td>
                <td>
                  <button class="btn-small btn-primary" @click="openEmergencyDetail(item)">수정</button>
                  <button class="btn-small btn-danger" @click="deleteEmergency(item)">삭제</button>
                  <button class="btn-small btn-info" @click="openEmergencyInfo(item)">상세정보</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>

    <!-- 우측 슬라이드 패널 - 비상상황 상세정보 -->
    <div v-if="showSlidePanel" class="slide-panel" :class="{ 'slide-in': showSlidePanel }">
      <div class="slide-panel-header">
        <h3>{{ slidePanelTitle }}</h3>
        <button class="close-btn" @click="closeSlidePanel">×</button>
      </div>
      <div class="slide-panel-body">
        <div class="emergency-detail">
          <div class="detail-section">
            <h4>기본 정보</h4>
            <div class="detail-grid">
              <div class="detail-item">
                <label>비상번호:</label>
                <span>{{ selectedEmergency?.emgcy_no }}</span>
              </div>
              <div class="detail-item">
                <label>발생일시:</label>
                <span>{{ formatDateTime(selectedEmergency?.emgcy_date) }}</span>
              </div>
              <div class="detail-item">
                <label>비상유형:</label>
                <span>{{ getEmergencyTypeName(selectedEmergency?.emgcy_type) }}</span>
              </div>
              <div class="detail-item">
                <label>처리상태:</label>
                <span class="status" :class="getStatusClass(selectedEmergency?.emgcy_stat_cd)">
                  {{ getStatusName(selectedEmergency?.emgcy_stat_cd) }}
                </span>
              </div>
            </div>
          </div>

          <div class="detail-section">
            <h4>위치 정보</h4>
            <div class="detail-grid">
              <div class="detail-item full-width">
                <label>발생위치:</label>
                <span>{{ selectedEmergency?.emgcy_location }}</span>
              </div>
            </div>
          </div>

          <div class="detail-section">
            <h4>상세 내용</h4>
            <div class="detail-content">
              <p>{{ selectedEmergency?.emgcy_description }}</p>
            </div>
          </div>

          <div class="detail-section">
            <h4>관련 정보</h4>
            <div class="detail-grid">
              <div class="detail-item">
                <label>배차번호:</label>
                <span>{{ selectedEmergency?.dsptch_no }}</span>
              </div>
              <div class="detail-item">
                <label>주문번호:</label>
                <span>{{ selectedEmergency?.ordr_no }}</span>
              </div>
              <div class="detail-item">
                <label>차량번호:</label>
                <span>{{ selectedEmergency?.car_reg_no }}</span>
              </div>
              <div class="detail-item">
                <label>기사명:</label>
                <span>{{ selectedEmergency?.driver_nm }}</span>
              </div>
            </div>
          </div>

          <div class="detail-section">
            <h4>처리 이력</h4>
            <div class="table-container">
              <table>
                <thead>
                  <tr>
                    <th>처리일시</th>
                    <th>처리자</th>
                    <th>처리내용</th>
                    <th>상태</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="(history, index) in emergencyHistoryList" :key="index">
                    <td>{{ formatDateTime(history.process_date) }}</td>
                    <td>{{ history.processor }}</td>
                    <td>{{ history.process_content }}</td>
                    <td>
                      <span class="status" :class="getStatusClass(history.status)">
                        {{ getStatusName(history.status) }}
                      </span>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>

          <div class="detail-actions">
            <button class="btn btn-primary" @click="openEmergencyDetail(selectedEmergency)">수정</button>
            <button class="btn btn-warning" @click="addProcessHistory">처리이력 추가</button>
          </div>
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
              <div class="form-group full-width">
                <label for="remark">비고</label>
                <textarea id="remark" v-model="emergencyForm.remark" rows="2"></textarea>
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

const { t } = useI18n()
const useToast = useToastStore()
const appStore = useAppStore()

const loading = ref(false)
const emergencyList = ref([])
const emergencyHistoryList = ref([])
const totalCount = ref(0)

// 모달 상태
const showEmergencyDetail = ref(false)
const emergency = ref(null)
const emergencyForm = ref({
  emgcy_id: '',
  emgcy_type: '사고',
  emgcy_date: '',
  emgcy_location: '',
  emgcy_description: '',
  emgcy_stat_cd: '01',
  remark: ''
})

// 우측 슬라이드 패널 관련
const showSlidePanel = ref(false)
const slidePanelTitle = ref('')
const selectedEmergency = ref(null)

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
  emergencyType: '',
  status: ''
})

const statusOptions = [
  { name: '전체', value: '' },
  { name: '접수', value: '01' },
  { name: '처리중', value: '02' },
  { name: '처리완료', value: '03' },
  { name: '종료', value: '04' }
]

onMounted(() => {
  fetchList()
})

const fetchList = async () => {
  try {
    loading.value = true
    const response = await api.get('/api/tms/emergency/list', {
      params: {
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        comId: appStore.userInfo?.comId || '',
        emgncyTpCd: condition.value.emergencyType,
        emergencyStsC: condition.value.status,
        startDate: condition.value.startDate,
        endDate: condition.value.endDate,
        page: page.value,
        size: itemsPerPage.value === -1 ? 1000 : itemsPerPage.value
      }
    })
    if (response.data) {
      emergencyList.value = response.data.list || []
      totalCount.value = response.data.totalCount || 0
    }
  } catch (err) {
    console.error('Failed to fetch emergency list:', err)
    useToast.showToast('비상상황 목록 조회 중 오류가 발생했습니다.', 'error')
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
      emgcy_stat_cd: item.emgcy_stat_cd || '01',
      remark: item.remark || ''
    }
  } else {
    // 신규 등록 모드
    emergencyForm.value = {
      emgcy_id: '',
      emgcy_type: '사고',
      emgcy_date: '',
      emgcy_location: '',
      emgcy_description: '',
      emgcy_stat_cd: '01',
      remark: ''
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
    emgcy_stat_cd: '01',
    remark: ''
  }
}

const saveEmergency = async () => {
  try {
    loading.value = true
    
    const payload = {
      ...emergencyForm.value,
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
    fetchList()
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
    fetchList()
  } catch (err) {
    console.error('Failed to delete emergency:', err)
    useToast.showToast('비상상황 삭제 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

// 우측 슬라이드 패널 관련 함수들
const openEmergencyInfo = async (item) => {
  selectedEmergency.value = item
  slidePanelTitle.value = `${item.emgcy_no} - 비상상황 상세정보`
  showSlidePanel.value = true
  await fetchEmergencyHistory()
}

const closeSlidePanel = () => {
  showSlidePanel.value = false
  slidePanelTitle.value = ''
  selectedEmergency.value = null
  emergencyHistoryList.value = []
}

const fetchEmergencyHistory = async () => {
  try {
    const response = await api.get('/api/tms/emergency/history', {
      params: {
        emgcyId: selectedEmergency.value?.emgcy_id,
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        page: 1,
        size: 1000
      }
    })
    if (response.data) {
      emergencyHistoryList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch emergency history:', err)
    useToast.showToast('처리이력 조회 중 오류가 발생했습니다.', 'error')
  }
}

const addProcessHistory = () => {
  // 처리이력 추가 로직
  useToast.showToast('처리이력 추가 기능은 추후 구현 예정입니다.', 'info')
}

const search = () => {
  fetchList()
}

const reset = () => {
  condition.value = {
    startDate: '',
    endDate: '',
    emergencyType: '',
    status: ''
  }
  fetchList()
}

const getStatusClass = (status) => {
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

const getStatusName = (status) => {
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

const getEmergencyTypeName = (type) => {
  const typeMap = {
    '사고': '사고',
    '고장': '고장',
    '교통체증': '교통체증',
    '기타': '기타'
  }
  return typeMap[type] || type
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
  worksheet.addRow(['번호', '비상번호', '발생일시', '배차번호', '비상유형', '발생위치', '내용', '처리상태'])
  
  // 데이터 추가
  emergencyList.value.forEach((item, index) => {
    worksheet.addRow([
      index + 1,
      item.emgcy_no,
      formatDateTime(item.emgcy_date),
      item.dsptch_no,
      getEmergencyTypeName(item.emgcy_type),
      item.emgcy_location,
      item.emgcy_description,
      getStatusName(item.emgcy_stat_cd)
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
.emergency-management-container {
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
.status-info { background-color: #17a2b8; }
.status-success { background-color: #28a745; }
.status-primary { background-color: #007bff; }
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

.btn-info {
  background-color: #17a2b8;
  color: white;
  border-color: #17a2b8;
}

.btn-info:hover {
  background-color: #138496;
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

.emergency-detail {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.detail-section {
  border: 1px solid #eee;
  border-radius: 8px;
  padding: 15px;
}

.detail-section h4 {
  margin: 0 0 15px 0;
  color: #333;
  font-size: 1em;
  border-bottom: 1px solid #eee;
  padding-bottom: 8px;
}

.detail-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 10px;
}

.detail-item {
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.detail-item.full-width {
  grid-column: 1 / -1;
}

.detail-item label {
  font-weight: bold;
  color: #555;
  font-size: 0.9em;
}

.detail-item span {
  color: #333;
  font-size: 0.9em;
}

.detail-content {
  background-color: #f8f9fa;
  padding: 10px;
  border-radius: 4px;
  border: 1px solid #eee;
}

.detail-content p {
  margin: 0;
  color: #333;
  line-height: 1.5;
}

.detail-actions {
  display: flex;
  gap: 10px;
  justify-content: center;
  margin-top: 20px;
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