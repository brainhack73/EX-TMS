<template>
  <div class="client-management-container">
    <div class="main-content">
      <h2>거래처 관리</h2>

      <div class="section-container">
        <h3>검색 조건</h3>
        <div class="form-grid">
          <div class="form-group">
            <label for="client-name">거래처명</label>
            <input type="text" id="client-name" v-model="condition.clientName" placeholder="거래처명 입력" />
            <button class="search-btn">🔍</button>
          </div>
          <div class="form-group">
            <label for="business-number">사업자번호</label>
            <input type="text" id="business-number" v-model="condition.businessNumber" placeholder="사업자번호 입력" />
          </div>
          <div class="form-group">
            <label for="industry">업종</label>
            <select id="industry" v-model="condition.industry">
              <option value="">전체</option>
              <option value="MANUFACTURING">제조업</option>
              <option value="DISTRIBUTION">유통업</option>
              <option value="SERVICE">서비스업</option>
              <option value="IT">IT업</option>
              <option value="CONSTRUCTION">건설업</option>
            </select>
          </div>
          <div class="form-group">
            <label for="status">상태</label>
            <select id="status" v-model="condition.status">
              <option value="">전체</option>
              <option value="01">정상</option>
              <option value="02">정지</option>
              <option value="03">해지</option>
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
            <span>총 {{ clientList.length }}건</span>
          </div>
          <div class="table-buttons">
            <button class="btn btn-success" @click="openClientDetail(null)">신규등록</button>
            <button class="btn btn-warning" @click="downloadExcel('거래처관리')">엑셀다운로드</button>
          </div>
        </div>

        <div class="table-container">
          <table>
            <thead>
              <tr>
                <th>번호</th>
                <th>거래처명</th>
                <th>사업자번호</th>
                <th>대표자명</th>
                <th>연락처</th>
                <th>이메일</th>
                <th>업종</th>
                <th>주소</th>
                <th>상태</th>
                <th>등록일</th>
                <th>관리</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(item, index) in clientList" :key="index">
                <td>{{ index + 1 }}</td>
                <td>
                  <a href="#" @click.prevent="openClientDetail(item)" class="text-link">
                    {{ item.clnt_nm }}
                  </a>
                </td>
                <td>{{ item.clnt_biz_reg_no }}</td>
                <td>{{ item.clnt_mngr_nm }}</td>
                <td>{{ item.clnt_mngr_pno }}</td>
                <td>{{ item.clnt_mngr_email }}</td>
                <td>{{ getIndustryName(item.clnt_tp_cd) }}</td>
                <td>{{ item.clnt_addr }}</td>
                <td>
                  <span class="status" :class="getStatusClass(item.clnt_sts_cd)">
                    {{ getStatusName(item.clnt_sts_cd) }}
                  </span>
                </td>
                <td>{{ formatDate(item.frst_rgst_dttm) }}</td>
                <td>
                  <button class="btn-small btn-primary" @click="openClientDetail(item)">수정</button>
                  <button class="btn-small btn-danger" @click="deleteClient(item)">삭제</button>
                  <button class="btn-small btn-info" @click="openClientItems(item)">품목관리</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>

    <!-- 거래처 상세 정보 모달 -->
    <div v-if="showClientDetail" class="modal-overlay" @click="closeClientDetail">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>{{ client ? '거래처 수정' : '신규 거래처 등록' }}</h3>
          <button class="close-btn" @click="closeClientDetail">×</button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveClient">
            <div class="form-grid">
              <div class="form-group">
                <label for="clnt-nm">거래처명 *</label>
                <input type="text" id="clnt-nm" v-model="clientForm.clnt_nm" required />
              </div>
              <div class="form-group">
                <label for="clnt-biz-reg-no">사업자번호 *</label>
                <input type="text" id="clnt-biz-reg-no" v-model="clientForm.clnt_biz_reg_no" required />
              </div>
              <div class="form-group">
                <label for="clnt-mngr-nm">대표자명 *</label>
                <input type="text" id="clnt-mngr-nm" v-model="clientForm.clnt_mngr_nm" required />
              </div>
              <div class="form-group">
                <label for="clnt-mngr-pno">연락처 *</label>
                <input type="text" id="clnt-mngr-pno" v-model="clientForm.clnt_mngr_pno" required />
              </div>
              <div class="form-group">
                <label for="clnt-mngr-email">이메일</label>
                <input type="email" id="clnt-mngr-email" v-model="clientForm.clnt_mngr_email" />
              </div>
              <div class="form-group">
                <label for="clnt-tp-cd">업종 *</label>
                <select id="clnt-tp-cd" v-model="clientForm.clnt_tp_cd" required>
                  <option value="MANUFACTURING">제조업</option>
                  <option value="DISTRIBUTION">유통업</option>
                  <option value="SERVICE">서비스업</option>
                  <option value="IT">IT업</option>
                  <option value="CONSTRUCTION">건설업</option>
                </select>
              </div>
              <div class="form-group">
                <label for="clnt-sts-cd">상태 *</label>
                <select id="clnt-sts-cd" v-model="clientForm.clnt_sts_cd" required>
                  <option value="01">정상</option>
                  <option value="02">정지</option>
                  <option value="03">해지</option>
                </select>
              </div>
              <div class="form-group full-width">
                <label for="clnt-addr">주소</label>
                <input type="text" id="clnt-addr" v-model="clientForm.clnt_addr" />
              </div>
            </div>
            <div class="form-actions">
              <button type="button" class="btn" @click="closeClientDetail">취소</button>
              <button type="submit" class="btn btn-primary">저장</button>
            </div>
          </form>
        </div>
      </div>
    </div>

    <!-- 거래처 품목 관리 모달 -->
    <div v-if="showClientItems" class="modal-overlay" @click="closeClientItems">
      <div class="modal-content large" @click.stop>
        <div class="modal-header">
          <h3>{{ selectedClient?.clnt_nm }} - 품목 관리</h3>
          <button class="close-btn" @click="closeClientItems">×</button>
        </div>
        <div class="modal-body">
          <div class="table-actions">
            <div class="table-info">
              <span>총 {{ clientItemList.length }}건</span>
            </div>
            <div class="table-buttons">
              <button class="btn btn-success" @click="openClientItemDetail(null)">신규품목</button>
            </div>
          </div>
          
          <div class="table-container">
            <table>
              <thead>
                <tr>
                  <th>번호</th>
                  <th>품목코드</th>
                  <th>품목명</th>
                  <th>규격</th>
                  <th>단위</th>
                  <th>단가</th>
                  <th>비고</th>
                  <th>관리</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="(item, index) in clientItemList" :key="index">
                  <td>{{ index + 1 }}</td>
                  <td>{{ item.item_cd }}</td>
                  <td>{{ item.item_nm }}</td>
                  <td>{{ item.item_spec }}</td>
                  <td>{{ item.item_unit }}</td>
                  <td>{{ item.item_price }}</td>
                  <td>{{ item.remark }}</td>
                  <td>
                    <button class="btn-small btn-primary" @click="openClientItemDetail(item)">수정</button>
                    <button class="btn-small btn-danger" @click="deleteClientItem(item)">삭제</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>

    <!-- 거래처 품목 상세 모달 -->
    <div v-if="showClientItemDetail" class="modal-overlay" @click="closeClientItemDetail">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>{{ clientItem ? '품목 수정' : '신규 품목 등록' }}</h3>
          <button class="close-btn" @click="closeClientItemDetail">×</button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveClientItem">
            <div class="form-grid">
              <div class="form-group">
                <label for="item-cd">품목코드 *</label>
                <input type="text" id="item-cd" v-model="clientItemForm.item_cd" required />
              </div>
              <div class="form-group">
                <label for="item-nm">품목명 *</label>
                <input type="text" id="item-nm" v-model="clientItemForm.item_nm" required />
              </div>
              <div class="form-group">
                <label for="item-spec">규격</label>
                <input type="text" id="item-spec" v-model="clientItemForm.item_spec" />
              </div>
              <div class="form-group">
                <label for="item-unit">단위</label>
                <input type="text" id="item-unit" v-model="clientItemForm.item_unit" />
              </div>
              <div class="form-group">
                <label for="item-price">단가</label>
                <input type="number" id="item-price" v-model="clientItemForm.item_price" />
              </div>
              <div class="form-group full-width">
                <label for="remark">비고</label>
                <textarea id="remark" v-model="clientItemForm.remark" rows="3"></textarea>
              </div>
            </div>
            <div class="form-actions">
              <button type="button" class="btn" @click="closeClientItemDetail">취소</button>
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
const clientList = ref([])
const totalCount = ref(0)
const showClientDetail = ref(false)
const client = ref(null)
const clientForm = ref({
  clnt_id: '',
  clnt_nm: '',
  clnt_biz_reg_no: '',
  clnt_mngr_nm: '',
  clnt_mngr_pno: '',
  clnt_mngr_email: '',
  clnt_addr: '',
  clnt_tp_cd: 'MANUFACTURING',
  clnt_sts_cd: '01'
})

// 품목 관리 관련
const showClientItems = ref(false)
const selectedClient = ref(null)
const clientItemList = ref([])
const showClientItemDetail = ref(false)
const clientItem = ref(null)
const clientItemForm = ref({
  item_id: '',
  item_cd: '',
  item_nm: '',
  item_spec: '',
  item_unit: '',
  item_price: '',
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
  clientName: '',
  businessNumber: '',
  status: '',
  industry: ''
})

const statusOptions = [
  { name: '전체', value: '' },
  { name: '정상', value: '01' },
  { name: '정지', value: '02' },
  { name: '해지', value: '03' }
]

const industryOptions = [
  { name: '전체', value: '' },
  { name: '제조업', value: 'MANUFACTURING' },
  { name: '유통업', value: 'DISTRIBUTION' },
  { name: '서비스업', value: 'SERVICE' },
  { name: 'IT업', value: 'IT' },
  { name: '건설업', value: 'CONSTRUCTION' }
]

onMounted(() => {
  fetchList()
})

const fetchList = async () => {
  try {
    loading.value = true
    const response = await api.get('/api/tms/client/list', {
      params: {
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        comId: appStore.userInfo?.comId || '',
        clntNm: condition.value.clientName,
        clntTpCd: condition.value.industry,
        clntStsCd: condition.value.status,
        page: page.value,
        size: itemsPerPage.value === -1 ? 1000 : itemsPerPage.value
      }
    })
    if (response.data) {
      clientList.value = response.data.list || []
      totalCount.value = response.data.totalCount || 0
    }
  } catch (err) {
    console.error('Failed to fetch client list:', err)
    useToast.showToast('거래처 목록 조회 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const openClientDetail = (item) => {
  client.value = item
  if (item) {
    // 수정 모드
    clientForm.value = {
      clnt_id: item.clnt_id || '',
      clnt_nm: item.clnt_nm || '',
      clnt_biz_reg_no: item.clnt_biz_reg_no || '',
      clnt_mngr_nm: item.clnt_mngr_nm || '',
      clnt_mngr_pno: item.clnt_mngr_pno || '',
      clnt_mngr_email: item.clnt_mngr_email || '',
      clnt_addr: item.clnt_addr || '',
      clnt_tp_cd: item.clnt_tp_cd || 'MANUFACTURING',
      clnt_sts_cd: item.clnt_sts_cd || '01'
    }
  } else {
    // 신규 등록 모드
    clientForm.value = {
      clnt_id: '',
      clnt_nm: '',
      clnt_biz_reg_no: '',
      clnt_mngr_nm: '',
      clnt_mngr_pno: '',
      clnt_mngr_email: '',
      clnt_addr: '',
      clnt_tp_cd: 'MANUFACTURING',
      clnt_sts_cd: '01'
    }
  }
  showClientDetail.value = true
}

const closeClientDetail = () => {
  showClientDetail.value = false
  client.value = null
  clientForm.value = {
    clnt_id: '',
    clnt_nm: '',
    clnt_biz_reg_no: '',
    clnt_mngr_nm: '',
    clnt_mngr_pno: '',
    clnt_mngr_email: '',
    clnt_addr: '',
    clnt_tp_cd: 'MANUFACTURING',
    clnt_sts_cd: '01'
  }
}

const saveClient = async () => {
  try {
    loading.value = true
    
    const payload = {
      ...clientForm.value,
      houseCd: appStore.userInfo?.houseCd || '',
      comCd: appStore.userInfo?.comCd || '',
      comId: appStore.userInfo?.comId || ''
    }
    
    if (client.value) {
      // 수정
      await api.put(`/api/tms/client/${client.value.clnt_id}`, payload)
      useToast.showToast('거래처 정보가 수정되었습니다.', 'success')
    } else {
      // 신규 등록
      await api.post('/api/tms/client', payload)
      useToast.showToast('거래처가 등록되었습니다.', 'success')
    }
    
    closeClientDetail()
    fetchList()
  } catch (err) {
    console.error('Failed to save client:', err)
    useToast.showToast('거래처 저장 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const deleteClient = async (item) => {
  if (!confirm('정말로 이 거래처를 삭제하시겠습니까?')) {
    return
  }
  
  try {
    loading.value = true
    await api.delete(`/api/tms/client/${item.clnt_id}`)
    useToast.showToast('거래처가 삭제되었습니다.', 'success')
    fetchList()
  } catch (err) {
    console.error('Failed to delete client:', err)
    useToast.showToast('거래처 삭제 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

// 품목 관리 함수들
const openClientItems = async (item) => {
  selectedClient.value = item
  showClientItems.value = true
  await fetchClientItems()
}

const closeClientItems = () => {
  showClientItems.value = false
  selectedClient.value = null
  clientItemList.value = []
}

const fetchClientItems = async () => {
  try {
    const response = await api.get('/api/tms/client/items', {
      params: {
        clntId: selectedClient.value?.clnt_id
      }
    })
    if (response.data) {
      clientItemList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch client items:', err)
    useToast.showToast('품목 목록 조회 중 오류가 발생했습니다.', 'error')
  }
}

const openClientItemDetail = (item) => {
  clientItem.value = item
  if (item) {
    // 수정 모드
    clientItemForm.value = {
      item_id: item.item_id || '',
      item_cd: item.item_cd || '',
      item_nm: item.item_nm || '',
      item_spec: item.item_spec || '',
      item_unit: item.item_unit || '',
      item_price: item.item_price || '',
      remark: item.remark || ''
    }
  } else {
    // 신규 등록 모드
    clientItemForm.value = {
      item_id: '',
      item_cd: '',
      item_nm: '',
      item_spec: '',
      item_unit: '',
      item_price: '',
      remark: ''
    }
  }
  showClientItemDetail.value = true
}

const closeClientItemDetail = () => {
  showClientItemDetail.value = false
  clientItem.value = null
  clientItemForm.value = {
    item_id: '',
    item_cd: '',
    item_nm: '',
    item_spec: '',
    item_unit: '',
    item_price: '',
    remark: ''
  }
}

const saveClientItem = async () => {
  try {
    loading.value = true
    
    const payload = {
      ...clientItemForm.value,
      clntId: selectedClient.value?.clnt_id,
      houseCd: appStore.userInfo?.houseCd || '',
      comCd: appStore.userInfo?.comCd || '',
      comId: appStore.userInfo?.comId || ''
    }
    
    if (clientItem.value) {
      // 수정
      await api.put(`/api/tms/client/item/${clientItem.value.item_id}`, payload)
      useToast.showToast('품목 정보가 수정되었습니다.', 'success')
    } else {
      // 신규 등록
      await api.post('/api/tms/client/item', payload)
      useToast.showToast('품목이 등록되었습니다.', 'success')
    }
    
    closeClientItemDetail()
    fetchClientItems()
  } catch (err) {
    console.error('Failed to save client item:', err)
    useToast.showToast('품목 저장 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const deleteClientItem = async (item) => {
  if (!confirm('정말로 이 품목을 삭제하시겠습니까?')) {
    return
  }
  
  try {
    loading.value = true
    await api.delete(`/api/tms/client/item/${item.item_id}`)
    useToast.showToast('품목이 삭제되었습니다.', 'success')
    fetchClientItems()
  } catch (err) {
    console.error('Failed to delete client item:', err)
    useToast.showToast('품목 삭제 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const search = () => {
  fetchList()
}

const reset = () => {
  condition.value = {
    clientName: '',
    businessNumber: '',
    status: '',
    industry: ''
  }
  fetchList()
}

const getStatusClass = (status) => {
  switch (status) {
    case '01':
      return 'status-normal'
    case '02':
      return 'status-warning'
    case '03':
      return 'status-error'
    default:
      return 'status-unknown'
  }
}

const getStatusName = (status) => {
  switch (status) {
    case '01':
      return '정상'
    case '02':
      return '정지'
    case '03':
      return '해지'
    default:
      return '미분류'
  }
}

const getIndustryName = (industry) => {
  const industryMap = {
    'MANUFACTURING': '제조업',
    'DISTRIBUTION': '유통업',
    'SERVICE': '서비스업',
    'IT': 'IT업',
    'CONSTRUCTION': '건설업'
  }
  return industryMap[industry] || industry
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
  worksheet.addRow(['번호', '거래처명', '사업자번호', '대표자명', '연락처', '이메일', '업종', '주소', '상태', '등록일'])
  
  // 데이터 추가
  clientList.value.forEach((item, index) => {
    worksheet.addRow([
      index + 1,
      item.clnt_nm,
      item.clnt_biz_reg_no,
      item.clnt_mngr_nm,
      item.clnt_mngr_pno,
      item.clnt_mngr_email,
      getIndustryName(item.clnt_tp_cd),
      item.clnt_addr,
      getStatusName(item.clnt_sts_cd),
      formatDate(item.frst_rgst_dttm)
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
.client-management-container {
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

.status-normal { background-color: #28a745; }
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