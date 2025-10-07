<template>
  <div class="transport-statistics">
    <h2>운송통계</h2>
    <div class="search-container">
      <div class="search-filters">
        <div class="filter-group">
          <label>차량번호:</label>
          <input type="text" v-model="filters.vehicleNumber" />
        </div>
        <div class="filter-group">
          <label>거래처/화주:</label>
          <input type="text" v-model="filters.client" />
        </div>
        <div class="filter-group">
          <label>운송일자:</label>
          <button @click="setDateRange(1)">1</button>
          <button @click="setDateRange(7)">7</button>
          <button @click="setDateRange(30)">M</button>
          <input type="date" v-model="filters.startDate" />
          <span>~</span>
          <input type="date" v-model="filters.endDate" />
        </div>
        <div class="filter-group">
          <label>운송상태:</label>
          <select v-model="filters.status">
            <option>전체</option>
            <option>접수</option>
            <option>배차</option>
            <option>운송중</option>
            <option>완료</option>
            <option>비상</option>
          </select>
        </div>
        <button class="btn btn-primary" @click="search">조회</button>
      </div>
    </div>

    <div class="tabs">
      <button :class="{ active: activeTab === 'client' }" @click="activeTab = 'client'">거래처기준</button>
      <button :class="{ active: activeTab === 'dispatch' }" @click="activeTab = 'dispatch'">배차기준</button>
      <button :class="{ active: activeTab === 'vehicle' }" @click="activeTab = 'vehicle'">차량기준(기간)</button>
    </div>

    <div class="table-container">
       <div class="table-actions">
        <span>Total: {{ totalCount }}</span>
        <div>
            <select>
                <option>10</option>
                <option>20</option>
                <option>50</option>
            </select>
          <button class="btn" @click="exportData">엑셀 다운로드</button>
        </div>
      </div>
      <table v-if="activeTab === 'client'">
        <thead>
          <tr>
            <th>날짜</th>
            <th>거래처</th>
            <th>화주</th>
            <th>중량(K)</th>
            <th>수량</th>
            <th>품명</th>
            <th>상차지</th>
            <th>하차지</th>
            <th>배차대수</th>
            <th>운송상태</th>
            <th>운행거리계</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(item, index) in clientStats" :key="index">
            <td>{{ item.date }}</td>
            <td>{{ item.client }}</td>
            <td>{{ item.shipper }}</td>
            <td>{{ item.weight }}</td>
            <td>{{ item.quantity }}</td>
            <td>{{ item.product }}</td>
            <td>{{ item.from }}</td>
            <td>{{ item.to }}</td>
            <td>{{ item.vehicles }}</td>
            <td>{{ item.status }}</td>
            <td>{{ item.distance }}</td>
          </tr>
        </tbody>
      </table>
       <table v-if="activeTab === 'dispatch'">
        <thead>
          <tr>
            <th>날짜</th>
            <th>차량번호</th>
            <th>송장번호</th>
            <th>거래처</th>
            <th>차종</th>
            <th>중량(K)</th>
            <th>수량</th>
            <th>상차지</th>
            <th>하차지</th>
            <th>운행거리</th>
            <th>운행시간</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(item, index) in dispatchStats" :key="index">
            <td>{{ item.date }}</td>
            <td>{{ item.vehicleNumber }}</td>
            <td><a href="#">{{ item.invoiceNumber }}</a></td>
            <td>{{ item.client }}</td>
            <td>{{ item.vehicleType }}</td>
            <td>{{ item.weight }}</td>
            <td>{{ item.quantity }}</td>
            <td>{{ item.from }}</td>
            <td>{{ item.to }}</td>
            <td>{{ item.distance }}</td>
            <td>{{ item.duration }}</td>
          </tr>
        </tbody>
      </table>
      <table v-if="activeTab === 'vehicle'">
        <thead>
          <tr>
            <th>차량번호</th>
            <th>기간</th>
            <th>중량 합계(K)</th>
            <th>수량 합계</th>
            <th>운행시간 계</th>
            <th>운행거리 계</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(item, index) in vehicleStats" :key="index">
            <td>{{ item.vehicleNumber }}</td>
            <td>{{ item.period }}</td>
            <td>{{ item.totalWeight }}</td>
            <td>{{ item.totalQuantity }}</td>
            <td>{{ item.totalDuration }}</td>
            <td>{{ item.totalDistance }}</td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue';
import * as XLSX from 'xlsx';

const filters = ref({
  vehicleNumber: '',
  client: '',
  startDate: '',
  endDate: '',
  status: '전체',
});

const activeTab = ref('client');

const clientStats = ref([
  { date: '2025-05-27', client: 'ABC상사', shipper: '광양제철', weight: 2000, quantity: 120, product: '코일', from: '전남 광양', to: '경기도 수원', vehicles: 2, status: '완료', distance: '200km' },
  { date: '2025-05-28', client: 'ABC상사', shipper: '광양제철', weight: 2000, quantity: 100, product: '코일', from: '전남 광양', to: '경기도 수원', vehicles: 1, status: '완료', distance: '100km' },
]);

const dispatchStats = ref([
    { date: '2025-05-27', vehicleNumber: '212가 4894', invoiceNumber: 'ABC12345678', client: 'ABC상사', vehicleType: '11t', weight: 2000, quantity: 120, from: '전남 광양', to: '경기도 수원', distance: '100km', duration: '2시간 35분' }
]);

const vehicleStats = ref([
    { vehicleNumber: '212가 4894', period: '2025-05-01 ~ 2025-05-31', totalWeight: 12000, totalQuantity: 120, totalDuration: '5시간 50분', totalDistance: '100km' }
]);

const totalCount = computed(() => {
    if (activeTab.value === 'client') {
        return clientStats.value.length;
    } else if (activeTab.value === 'dispatch') {
        return dispatchStats.value.length;
    } else if (activeTab.value === 'vehicle') {
        return vehicleStats.value.length;
    }
    return 0;
});

const setDateRange = (days) => {
  const today = new Date();
  const startDate = new Date();
  if (days === 30) { // Month
      startDate.setMonth(today.getMonth() - 1);
  } else {
      startDate.setDate(today.getDate() - (days - 1));
  }
  
  const formatDate = (date) => {
      const year = date.getFullYear();
      const month = (date.getMonth() + 1).toString().padStart(2, '0');
      const day = date.getDate().toString().padStart(2, '0');
      return `${year}-${month}-${day}`;
  }

  filters.value.startDate = formatDate(startDate);
  filters.value.endDate = formatDate(today);
};

const search = () => {
  // Implement search logic here
  console.log('Searching with filters:', filters.value);
};

const exportToExcel = (data, fileName) => {
  const ws = XLSX.utils.json_to_sheet(data);
  const wb = XLSX.utils.book_new();
  XLSX.utils.book_append_sheet(wb, ws, 'Sheet1');
  XLSX.writeFile(wb, `${fileName}.xlsx`);
};

const exportData = () => {
    if (activeTab.value === 'client') {
        exportToExcel(clientStats.value, '운송통계_거래처기준');
    } else if (activeTab.value === 'dispatch') {
        exportToExcel(dispatchStats.value, '운송통계_배차기준');
    } else if (activeTab.value === 'vehicle') {
        exportToExcel(vehicleStats.value, '운송통계_차량기준');
    }
};

</script>

<style scoped>
.transport-statistics {
  padding: 20px;
}
.search-container {
  margin-bottom: 20px;
}
.search-filters {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
  align-items: center;
}
.filter-group {
  display: flex;
  align-items: center;
  gap: 5px;
}
.filter-group button {
    padding: 5px 10px;
}
.tabs {
  margin-bottom: 20px;
}
.tabs button {
  padding: 10px 20px;
  border: 1px solid #ccc;
  background-color: #f0f0f0;
  cursor: pointer;
}
.tabs button.active {
  border-bottom: 1px solid white;
  background-color: white;
}
.table-container {
  background-color: white;
  padding: 20px;
  border: 1px solid #ccc;
  border-radius: 8px;
  margin-top: -1px;
}
.table-actions {
  display: flex;
  justify-content: space-between;
  margin-bottom: 10px;
}
table {
  width: 100%;
  border-collapse: collapse;
}
th, td {
  border-bottom: 1px solid #ddd;
  padding: 8px;
  text-align: left;
}
th {
  background-color: #f2f2f2;
}
a {
    text-decoration: none;
    color: #007bff;
}
a:hover {
    text-decoration: underline;
}
.btn {
    padding: 8px 16px;
    border: 1px solid #ccc;
    border-radius: 4px;
    background-color: #f0f0f0;
    cursor: pointer;
}
.btn-primary {
    background-color: #007bff;
    color: white;
    border-color: #007bff;
}
</style>
