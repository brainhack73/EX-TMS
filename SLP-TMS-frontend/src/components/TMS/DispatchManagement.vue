<template>
  <div class="order-management">
    <h2>배차관리</h2>
    <div class="table-container">
      <div class="table-actions">
        <span>전체 {{ orders.length }}건</span>
        <div>
          <button class="btn" @click="exportDispatches">엑셀 다운로드</button>
        </div>
      </div>
      <table>
        <thead>
          <tr>
            <th>배차일</th>
            <th>차량번호</th>
            <th>운송사</th>
            <th>상차지</th>
            <th>하차지</th>
            <th>품명</th>
            <th>수량</th>
            <th>상태</th>
            <th>상세</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(order, index) in orders" :key="index">
            <td>{{ order.date }}</td>
            <td>{{ order.vehicleNumber }}</td>
            <td>{{ order.carrier }}</td>
            <td>{{ order.from }}</td>
            <td>{{ order.to }}</td>
            <td>{{ order.product }}</td>
            <td>{{ order.quantity }}</td>
            <td><span :class="`status ${order.status.toLowerCase()}`">{{ order.status }}</span></td>
            <td><button class="btn btn-details" @click="goToDetails(order)">상세</button></td>
          </tr>
        </tbody>
      </table>
      <div class="pagination">
        <button>&lt;&lt;</button>
        <button>&lt;</button>
        <button class="active">1</button>
        <button>&gt;</button>
        <button>&gt;&gt;</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import * as XLSX from 'xlsx';

const router = useRouter();

const orders = ref([
  { date: '2023-05-29', vehicleNumber: '123가4567', carrier: '대한통운', from: '전남 광양', to: '경기도 수원', product: '자동차 부품', quantity: 120, status: '배차완료' },
  { date: '2023-05-28', vehicleNumber: '234나5678', carrier: '한진택배', from: '부산 신항', to: '서울 강남', product: '의류', quantity: 200, status: '운송중' },
  { date: '2023-05-27', vehicleNumber: '345다6789', carrier: '롯데택배', from: '인천항', to: '대전 유성', product: '전자제품', quantity: 150, status: '운송완료' },
]);

const goToDetails = (order) => {
  router.push('/dispatch-details');
};

const exportToExcel = (data, fileName) => {
  const ws = XLSX.utils.json_to_sheet(data);
  const wb = XLSX.utils.book_new();
  XLSX.utils.book_append_sheet(wb, ws, 'Sheet1');
  XLSX.writeFile(wb, `${fileName}.xlsx`);
};

const exportDispatches = () => {
    exportToExcel(orders.value, '배차관리');
}
</script>

<style scoped>
/* Styles from OrderManagement.vue */
.order-management {
  padding: 20px;
}
h2 {
  margin-bottom: 20px;
}
.table-container {
  background-color: white;
  padding: 20px;
  border-radius: 8px;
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
.status {
  padding: 5px;
  border-radius: 5px;
  color: white;
}
.status.배차완료 {
  background-color: #4CAF50;
}
.status.운송중 {
  background-color: #FFC107;
}
.status.운송완료 {
  background-color: #2196F3;
}
.btn-details {
  padding: 5px 10px;
  background-color: #f0f0f0;
  border: 1px solid #ccc;
  border-radius: 4px;
  cursor: pointer;
}
.pagination {
  display: flex;
  justify-content: center;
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
  background-color: #007bff;
  color: white;
  border-color: #007bff;
}
</style>
