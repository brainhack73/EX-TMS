<template>
  <div class="slp-card">
    <div class="slp-card-header">
      <h2 class="slp-card-title">주문 관리</h2>
      <div class="actions">
        <button class="slp-btn" @click="exportOrders">엑셀다운로드</button>
        <button class="slp-btn" @click="showSummary = true">주문집계</button>
      </div>
    </div>
    <div class="slp-card-content">
      <!-- Search Filters -->
      <div class="search-filters">
        <input type="date" v-model="search.startDate" placeholder="시작일" />
        <span>~</span>
        <input type="date" v-model="search.endDate" placeholder="종료일" />
        <input type="text" v-model="search.client" placeholder="화주명" />
        <input type="text" v-model="search.from" placeholder="상차지" />
        <input type="text" v-model="search.to" placeholder="하차지" />
        <input type="text" v-model="search.product" placeholder="품명" />
        <select v-model="search.status">
          <option value="">전체</option>
          <option value="배차완료">배차완료</option>
          <option value="배차요청">배차요청</option>
        </select>
        <button class="slp-btn" @click="performSearch">검색</button>
      </div>

      <div class="table-container">
        <table>
          <thead>
            <tr>
              <th><input type="checkbox" /></th>
              <th>접수번호</th>
              <th>접수일</th>
              <th>화주명</th>
              <th>상차지</th>
              <th>하차지</th>
              <th>품명</th>
              <th>상태</th>
              <th>상세</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="order in paginatedOrders" :key="order.ordr_no">
              <td><input type="checkbox" /></td>
              <td>{{ order.ordr_no }}</td>
              <td>{{ order.date }}</td>
              <td>{{ order.client }}</td>
              <td>{{ order.from }}</td>
              <td>{{ order.to }}</td>
              <td>{{ order.product }}</td>
              <td><span :class="`status ${order.status.toLowerCase()}`">{{ order.status }}</span></td>
              <td><button @click="goToDetails(order)" class="slp-btn slp-btn-primary">상세</button></td>
            </tr>
          </tbody>
        </table>
        <div class="pagination">
          <button @click="prevPage" :disabled="currentPage === 1">&lt;&lt;</button>
          <button v-for="page in totalPages" :key="page" @click="goToPage(page)" :class="{ active: page === currentPage }">{{ page }}</button>
          <button @click="nextPage" :disabled="currentPage === totalPages">&gt;&gt;</button>
        </div>
      </div>
    </div>
    <OrderSummary :orders="allOrders" :is-visible="showSummary" @close="showSummary = false" />
  </div>
</template>

<script setup>
import { ref, computed } from 'vue';
import { useRouter } from 'vue-router';
import * as XLSX from 'xlsx';
import OrderSummary from './OrderSummary.vue';

const router = useRouter();

const showSummary = ref(false);

const search = ref({
  startDate: '',
  endDate: '',
  client: '',
  status: '',
  from: '',
  to: '',
  product: ''
});

const allOrders = ref([
  { ordr_no: 'ORD001', date: '2023-05-29', client: '현대자동차', from: '전남 광양', to: '경기도 수원', product: '자동차 부품', status: '배차완료' },
  { ordr_no: 'ORD002', date: '2023-05-28', client: '현대자동차', from: '전남 광양', to: '경기도 수원', product: '자동차 부품', status: '배차완료' },
  { ordr_no: 'ORD003', date: '2023-05-27', client: '기아자동차', from: '전남 광양', to: '경기도 수원', product: '자동차 부품', status: '배차요청' },
  { ordr_no: 'ORD004', date: '2023-05-27', client: '현대자동차', from: '전남 광양', to: '경기도 수원', product: '자동차 부품', status: '배차요청' },
  { ordr_no: 'ORD005', date: '2023-05-27', client: '쌍용자동차', from: '전남 광양', to: '경기도 수원', product: '자동차 부품', status: '배차요청' },
  { ordr_no: 'ORD006', date: '2023-05-29', client: '현대자동차', from: '전남 광양', to: '경기도 수원', product: '자동차 부품', status: '배차완료' },
  { ordr_no: 'ORD007', date: '2023-05-29', client: '현대자동차', from: '전남 광양', to: '경기도 수원', product: '자동차 부품', status: '배차완료' },
  { ordr_no: 'ORD008', date: new Date().toISOString().slice(0, 10), client: '현대자동차', from: '전남 광양', to: '경기도 수원', product: '자동차 부품', status: '배차요청' },
  { ordr_no: 'ORD009', date: new Date().toISOString().slice(0, 10), client: '르노삼성', from: '전남 광양', to: '경기도 수원', product: '자동차 부품', status: '배차요청' },
  { ordr_no: 'ORD010', date: new Date().toISOString().slice(0, 10), client: '현대자동차', from: '전남 광양', to: '경기도 수원', product: '자동차 부품', status: '배차요청' },
  { ordr_no: 'ORD011', date: '2024-01-01', client: 'GM', from: '부산', to: '서울', product: '엔진', status: '배차완료' },
  { ordr_no: 'ORD012', date: '2024-01-02', client: '테슬라', from: '평택', to: '인천', product: '배터리', status: '배차요청' },
]);

const orders = ref([]);

const filteredOrders = computed(() => {
  return allOrders.value.filter(order => {
    const orderDate = new Date(order.date);
    const startDate = search.value.startDate ? new Date(search.value.startDate) : null;
    const endDate = search.value.endDate ? new Date(search.value.endDate) : null;

    if (startDate && orderDate < startDate) return false;
    if (endDate && orderDate > endDate) return false;
    if (search.value.client && !order.client.includes(search.value.client)) return false;
    if (search.value.from && !order.from.includes(search.value.from)) return false;
    if (search.value.to && !order.to.includes(search.value.to)) return false;
    if (search.value.product && !order.product.includes(search.value.product)) return false;
    if (search.value.status && order.status !== search.value.status) return false;
    
    return true;
  });
});

const performSearch = () => {
  orders.value = filteredOrders.value;
  currentPage.value = 1; 
};

// Initial load
orders.value = [...allOrders.value].sort((a, b) => new Date(b.date) - new Date(a.date)).slice(0, 10);

const goToDetails = (order) => {
  router.push({ name: 'DispatchDetails', query: { order: JSON.stringify(order) } });
};

const exportToExcel = (data, fileName) => {
  const ws = XLSX.utils.json_to_sheet(data);
  const wb = XLSX.utils.book_new();
  XLSX.utils.book_append_sheet(wb, ws, 'Sheet1');
  XLSX.writeFile(wb, `${fileName}.xlsx`);
};

const exportOrders = () => {
    exportToExcel(orders.value, '주문목록');
}

// Pagination
const currentPage = ref(1);
const itemsPerPage = 10;

const totalPages = computed(() => {
  return Math.ceil(orders.value.length / itemsPerPage);
});

const paginatedOrders = computed(() => {
  const start = (currentPage.value - 1) * itemsPerPage;
  const end = start + itemsPerPage;
  return orders.value.slice(start, end);
});

const nextPage = () => {
  if (currentPage.value < totalPages.value) {
    currentPage.value++;
  }
};

const prevPage = () => {
  if (currentPage.value > 1) {
    currentPage.value--;
  }
};

const goToPage = (page) => {
  currentPage.value = page;
};

</script>

<style scoped>
.search-filters {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-bottom: 20px;
  align-items: center;
}
.search-filters input,
.search-filters select {
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
}
.actions {
  display: flex;
  gap: 10px;
}
.slp-btn {
  padding: 8px 16px;
  border: 1px solid #ccc;
  border-radius: 4px;
  background-color: #f0f0f0;
  cursor: pointer;
}

.slp-btn-primary {
  background-color: var(--slp-primary);
  color: white;
  border: none;
}

.table-container {
  width: 100%;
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
  font-weight: 600;
}
tbody tr:hover {
  background-color: #f1f1f1;
}
.status {
  padding: 4px 8px;
  border-radius: 12px;
  color: white;
  font-size: 0.9em;
}
.status.배차완료 { background-color: #28a745; }
.status.배차요청 { background-color: #ffc107; color: #333; }

.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-top: 20px;
}
.pagination button {
  margin: 0 5px;
  padding: 5px 10px;
  border: 1px solid #ccc;
  background-color: transparent;
  cursor: pointer;
}
.pagination button.active {
  background-color: var(--slp-primary);
  color: white;
  border-color: var(--slp-primary);
}
</style>
