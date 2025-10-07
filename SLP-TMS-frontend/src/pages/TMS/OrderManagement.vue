<template>
  <div class="order-management-container">
    <div class="main-content">
      <h2>주문 관리</h2>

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
            <label for="client-name">화주명</label>
            <input type="text" id="client-name" v-model="condition.clientName" placeholder="화주명 입력" />
            <button class="search-btn">🔍</button>
          </div>
          <div class="form-group">
            <label for="order-number">주문번호</label>
            <input type="text" id="order-number" v-model="condition.orderNumber" placeholder="주문번호 입력" />
          </div>
          <div class="form-group">
            <label for="status">상태</label>
            <select id="status" v-model="condition.status">
              <option value="">전체</option>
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
          <button class="btn btn-primary" @click="search">검색</button>
          <button class="btn" @click="reset">초기화</button>
        </div>
      </div>

      <div class="section-container">
        <div class="table-actions">
          <div class="table-info">
            <span>총 {{ orderList.length }}건</span>
          </div>
          <div class="table-buttons">
            <button class="btn btn-success" @click="openOrderDetail(null)">신규주문</button>
            <button class="btn btn-warning" @click="downloadExcel('주문관리')">엑셀다운로드</button>
          </div>
        </div>

        <div class="table-container">
          <table>
            <thead>
              <tr>
                <th>번호</th>
                <th>주문번호</th>
                <th>주문일</th>
                <th>화주명</th>
                <th>상차지</th>
                <th>하차지</th>
                <th>품명</th>
                <th>수량</th>
                <th>상태</th>
                <th>관리</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(item, index) in orderList" :key="index">
                <td>{{ index + 1 }}</td>
                <td>
                  <a href="#" @click.prevent="openOrderDispatchDetail(item)" class="text-link">
                    {{ item.ordr_no }}
                  </a>
                </td>
                <td>{{ formatDate(item.ordr_date) }}</td>
                <td>{{ item.shpr_nm }}</td>
                <td>{{ item.from_addr }}</td>
                <td>{{ item.to_addr }}</td>
                <td>{{ item.item_nm }}</td>
                <td>{{ item.quantity }}</td>
                <td>
                  <span class="status" :class="getStatusClass(item.ordr_stat_cd)">
                    {{ getStatusName(item.ordr_stat_cd) }}
                  </span>
                </td>
                <td>
                  <button class="btn-small btn-primary" @click="openOrderDispatchDetail(item)">상세</button>
                  <button class="btn-small btn-warning" @click="openOrderDetail(item)">수정</button>
                  <button class="btn-small btn-danger" @click="deleteOrder(item)">삭제</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>

    <!-- 주문 상세 정보 모달 -->
    <div v-if="showOrderDetail" class="modal-overlay" @click="closeOrderDetail">
      <div class="modal-content large" @click.stop>
        <div class="modal-header">
          <h3>{{ order ? '주문 수정' : '신규 주문 등록' }}</h3>
          <button class="close-btn" @click="closeOrderDetail">×</button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveOrder">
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
                <label for="ordr-stat-cd">상태 *</label>
                <select id="ordr-stat-cd" v-model="orderForm.ordr_stat_cd" required>
                  <option value="01">주문접수</option>
                  <option value="02">배차요청</option>
                  <option value="03">배차완료</option>
                  <option value="04">운송중</option>
                  <option value="05">운송완료</option>
                  <option value="99">취소</option>
                </select>
              </div>
              <div class="form-group full-width">
                <label for="remark">비고</label>
                <textarea id="remark" v-model="orderForm.remark" rows="3"></textarea>
              </div>
            </div>
            <div class="form-actions">
              <button type="button" class="btn" @click="closeOrderDetail">취소</button>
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
const orderList = ref([])
const clientList = ref([])
const clientItemList = ref([])
const totalCount = ref(0)
const showOrderDetail = ref(false)
const order = ref(null)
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
  clientName: '',
  orderNumber: '',
  status: ''
})

const statusOptions = [
  { name: '전체', value: '' },
  { name: '주문접수', value: '01' },
  { name: '배차요청', value: '02' },
  { name: '배차완료', value: '03' },
  { name: '운송중', value: '04' },
  { name: '운송완료', value: '05' },
  { name: '취소', value: '99' }
]

onMounted(() => {
  fetchList()
  fetchClientList()
})

const fetchList = async () => {
  try {
    loading.value = true
    const response = await api.get('/api/tms/order/list', {
      params: {
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        comId: appStore.userInfo?.comId || '',
        ordrNo: condition.value.orderNumber,
        shprNm: condition.value.clientName,
        ordrStatCd: condition.value.status,
        startDate: condition.value.startDate,
        endDate: condition.value.endDate,
        page: page.value,
        size: itemsPerPage.value === -1 ? 1000 : itemsPerPage.value
      }
    })
    if (response.data) {
      orderList.value = response.data.list || []
      totalCount.value = response.data.totalCount || 0
    }
  } catch (err) {
    console.error('Failed to fetch order list:', err)
    useToast.showToast('주문 목록 조회 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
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

const openOrderDetail = (item) => {
  order.value = item
  if (item) {
    // 수정 모드
    orderForm.value = {
      ordr_id: item.ordr_id || '',
      ordr_no: item.ordr_no || '',
      ordr_date: item.ordr_date || '',
      shpr_id: item.shpr_id || '',
      item_id: item.item_id || '',
      quantity: item.quantity || '',
      from_addr: item.from_addr || '',
      to_addr: item.to_addr || '',
      ordr_stat_cd: item.ordr_stat_cd || '01',
      remark: item.remark || ''
    }
    if (item.shpr_id) {
      fetchClientItems(item.shpr_id)
    }
  } else {
    // 신규 등록 모드
    orderForm.value = {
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
    }
    clientItemList.value = []
  }
  showOrderDetail.value = true
}

const closeOrderDetail = () => {
  showOrderDetail.value = false
  order.value = null
  orderForm.value = {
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
  }
  clientItemList.value = []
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
    
    if (order.value) {
      // 수정
      await api.put(`/api/tms/order/${order.value.ordr_id}`, payload)
      useToast.showToast('주문 정보가 수정되었습니다.', 'success')
    } else {
      // 신규 등록
      await api.post('/api/tms/order', payload)
      useToast.showToast('주문이 등록되었습니다.', 'success')
    }
    
    closeOrderDetail()
    fetchList()
  } catch (err) {
    console.error('Failed to save order:', err)
    useToast.showToast('주문 저장 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const deleteOrder = async (item) => {
  if (!confirm('정말로 이 주문을 삭제하시겠습니까?')) {
    return
  }
  
  try {
    loading.value = true
    await api.delete(`/api/tms/order/${item.ordr_id}`)
    useToast.showToast('주문이 삭제되었습니다.', 'success')
    fetchList()
  } catch (err) {
    console.error('Failed to delete order:', err)
    useToast.showToast('주문 삭제 중 오류가 발생했습니다.', 'error')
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

const search = () => {
  fetchList()
}

const reset = () => {
  condition.value = {
    startDate: '',
    endDate: '',
    clientName: '',
    orderNumber: '',
    status: ''
  }
  fetchList()
}

const getStatusClass = (status) => {
  switch (status) {
    case '01':
      return 'status-info'
    case '02':
      return 'status-warning'
    case '03':
      return 'status-primary'
    case '04':
      return 'status-success'
    case '05':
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
      return '주문접수'
    case '02':
      return '배차요청'
    case '03':
      return '배차완료'
    case '04':
      return '운송중'
    case '05':
      return '운송완료'
    case '99':
      return '취소'
    default:
      return '미분류'
  }
}

const formatDate = (dateString) => {
  if (!dateString) return '-'
  const date = new Date(dateString)
  return date.toLocaleDateString('ko-KR')
}

const downloadExcel = async (fileName) => {
  const workbook = new ExcelJS.Workbook()
  const worksheet = workbook.addWorksheet(fileName)
  
  // 헤더 추가
  worksheet.addRow(['번호', '주문번호', '주문일', '화주명', '상차지', '하차지', '품명', '수량', '상태'])
  
  // 데이터 추가
  orderList.value.forEach((item, index) => {
    worksheet.addRow([
      index + 1,
      item.ordr_no,
      formatDate(item.ordr_date),
      item.shpr_nm,
      item.from_addr,
      item.to_addr,
      item.item_nm,
      item.quantity,
      getStatusName(item.ordr_stat_cd)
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
.order-management-container {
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

.status-info { background-color: #17a2b8; }
.status-warning { background-color: #ffc107; color: #333; }
.status-primary { background-color: #007bff; }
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

.modal-content.large {
  max-width: 800px;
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