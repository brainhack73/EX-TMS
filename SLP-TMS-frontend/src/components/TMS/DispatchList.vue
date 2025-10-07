<template>
  <div class="dispatch-list-container">
    <div class="main-content">
      <h2>배차 목록</h2>

      <div class="section-container">
        <div class="search-section">
          <div class="search-grid">
            <div class="search-group">
              <label for="search-date">배차일자</label>
              <input type="date" id="search-date" v-model="searchForm.date" />
            </div>
            <div class="search-group">
              <label for="search-vehicle">차량번호</label>
              <input type="text" id="search-vehicle" v-model="searchForm.vehicleNumber" placeholder="차량번호 입력" />
            </div>
            <div class="search-group">
              <label for="search-driver">기사명</label>
              <input type="text" id="search-driver" v-model="searchForm.driverName" placeholder="기사명 입력" />
            </div>
            <div class="search-group">
              <label for="search-status">배차상태</label>
              <select id="search-status" v-model="searchForm.status">
                <option value="">전체</option>
                <option value="01">배차대기</option>
                <option value="02">배차완료</option>
                <option value="03">운송중</option>
                <option value="04">완료</option>
              </select>
            </div>
          </div>
          <div class="search-actions">
            <button class="btn btn-primary" @click="search">검색</button>
            <button class="btn" @click="reset">초기화</button>
          </div>
        </div>
      </div>

      <div class="section-container">
        <div class="table-actions">
          <div class="table-info">
            <span>총 {{ dispatchList.length }}건</span>
          </div>
          <div class="table-buttons">
            <button class="btn btn-success" @click="addDispatch">신규배차</button>
            <button class="btn btn-warning" @click="exportExcel">엑셀다운로드</button>
          </div>
        </div>

        <div class="table-container">
          <table>
            <thead>
              <tr>
                <th><input type="checkbox" v-model="selectAll" @change="toggleSelectAll" /></th>
                <th>배차번호</th>
                <th>주문번호</th>
                <th>차량번호</th>
                <th>기사명</th>
                <th>연락처</th>
                <th>상차지</th>
                <th>하차지</th>
                <th>배차일시</th>
                <th>상태</th>
                <th>관리</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(item, index) in dispatchList" :key="index" :class="{ highlight: item.highlight }">
                <td><input type="checkbox" v-model="item.selected" /></td>
                <td>{{ item.dispatchNumber }}</td>
                <td>{{ item.orderNumber }}</td>
                <td>{{ item.vehicleNumber }}</td>
                <td>{{ item.driverName }}</td>
                <td>{{ item.driverPhone }}</td>
                <td>{{ item.originAddress }}</td>
                <td>{{ item.destinationAddress }}</td>
                <td>{{ item.dispatchDate }}</td>
                <td>
                  <span class="status" :class="item.status">{{ getStatusText(item.status) }}</span>
                </td>
                <td>
                  <button class="btn-small btn-primary" @click="viewDetails(item)">상세</button>
                  <button class="btn-small btn-warning" @click="editDispatch(item)">수정</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>

        <div class="pagination">
          <button class="btn-pagination" @click="prevPage" :disabled="currentPage === 1">이전</button>
          <span class="page-info">{{ currentPage }} / {{ totalPages }}</span>
          <button class="btn-pagination" @click="nextPage" :disabled="currentPage === totalPages">다음</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const searchForm = ref({
  date: '',
  vehicleNumber: '',
  driverName: '',
  status: ''
})

const selectAll = ref(false)
const currentPage = ref(1)
const totalPages = ref(5)

const dispatchList = ref([])

const search = () => {
  console.log('검색:', searchForm.value)
}

const reset = () => {
  searchForm.value = {
    date: '',
    vehicleNumber: '',
    driverName: '',
    status: ''
  }
}

const addDispatch = () => {
  console.log('신규배차')
}

const exportExcel = () => {
  console.log('엑셀다운로드')
}

const viewDetails = (item) => {
  console.log('상세보기:', item)
}

const editDispatch = (item) => {
  console.log('수정:', item)
}

const toggleSelectAll = () => {
  dispatchList.value.forEach(item => {
    item.selected = selectAll.value
  })
}

const getStatusText = (status) => {
  const statusMap = {
    '01': '배차대기',
    '02': '배차완료',
    '03': '운송중',
    '04': '완료'
  }
  return statusMap[status] || '알수없음'
}

const prevPage = () => {
  if (currentPage.value > 1) {
    currentPage.value--
  }
}

const nextPage = () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++
  }
}
</script>

<style scoped>
.dispatch-list-container {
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

.search-section {
  margin-bottom: 20px;
}

.search-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 15px;
  margin-bottom: 15px;
}

.search-group {
  display: flex;
  flex-direction: column;
}

.search-group label {
  margin-bottom: 5px;
  font-weight: bold;
  color: #555;
  font-size: 0.9em;
}

.search-group input,
.search-group select {
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
  width: 100%;
}

.search-actions {
  display: flex;
  gap: 10px;
  justify-content: flex-end;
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

tr.highlight {
  background-color: #fff3f3;
}

.status {
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 0.8em;
  color: white;
  font-weight: 500;
}

.status.배차대기 { background-color: #6c757d; }
.status.배차완료 { background-color: #28a745; }
.status.운송중 { background-color: #007bff; }
.status.완료 { background-color: #17a2b8; }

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

.btn-small {
  padding: 4px 8px;
  font-size: 0.8em;
  margin-right: 5px;
}

.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-top: 20px;
  gap: 10px;
}

.btn-pagination {
  padding: 6px 12px;
  border: 1px solid #ccc;
  background-color: white;
  cursor: pointer;
  border-radius: 4px;
}

.btn-pagination:hover:not(:disabled) {
  background-color: #f0f0f0;
}

.btn-pagination:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.page-info {
  padding: 6px 12px;
  font-size: 0.9em;
  color: #666;
}
</style>