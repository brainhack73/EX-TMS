<template>
  <div class="dispatch-details-container">
    <div class="main-content">
      <h2>주문/배차 상세정보</h2>

      <div class="section-container">
        <h3>주문정보 입력</h3>
        <div class="form-grid">
          <div class="form-group">
            <label for="order-client">거래처</label>
            <input type="text" id="order-client" v-model="order.client" placeholder="거래처명 입력" />
            <button class="search-btn">🔍</button>
          </div>
          <div class="form-group">
            <label for="order-number">접수번호</label>
            <input type="text" id="order-number" v-model="order.number" disabled />
          </div>
          <div class="form-group">
            <label for="order-datetime">접수시간</label>
            <input type="datetime-local" id="order-datetime" v-model="order.datetime" />
          </div>
          <div class="form-group">
            <label for="dispatch-partner">배차상대</label>
            <select id="dispatch-partner" v-model="order.dispatchPartner">
              <option>배차상대 선택</option>
            </select>
          </div>
           <div class="form-group">
            <label for="order-shipper">화주</label>
            <input type="text" id="order-shipper" v-model="order.shipper" />
          </div>
          <div class="form-group">
            <label for="order-loading-point">상차지</label>
            <input type="text" id="order-loading-point" v-model="order.loadingPoint" />
            <button class="search-btn">🔍</button>
          </div>
           <div class="form-group">
            <label for="order-unloading-point">하차지</label>
            <input type="text" id="order-unloading-point" v-model="order.unloadingPoint" />
             <button class="search-btn">🔍</button>
          </div>
          <div class="form-group">
            <label for="order-distance-time">예상거리/시간</label>
            <input type="text" id="order-distance-time" v-model="order.distanceTime" />
          </div>
           <div class="form-group">
            <label for="order-contact">연락처</label>
            <input type="text" id="order-contact" v-model="order.contact" />
          </div>
          <div class="form-group">
            <label for="order-product-name">품명</label>
            <input type="text" id="order-product-name" v-model="order.productName" />
          </div>

          <div class="form-group">
            <label>중량(K)</label>
            <input type="text" v-model.number="order.weight" />
          </div>
          <div class="form-group">
            <label>용적</label>
            <div class="size-inputs">
              <input type="text" v-model.number="order.volume" placeholder="4,500" />
              <input type="text" placeholder="높이" />
              <input type="text" placeholder="넓이" />
              <input type="text" placeholder="길이" />
            </div>
          </div>
          <div class="form-group">
            <label>규격</label>
            <input type="text" v-model="order.specs" />
          </div>
          <div class="form-group">
            <label>수량</label>
            <input type="text" v-model.number="order.quantity" />
          </div>
          <div class="form-group form-group-full">
            <label for="order-notes">비고</label>
            <input type="text" id="order-notes" v-model="order.notes" />
          </div>
        </div>
        <div class="form-actions">
           <button class="btn">신규</button>
           <button class="btn btn-primary">저장</button>
           <button class="btn btn-danger">삭제</button>
           <button class="btn btn-special">배차정보 입력</button>
        </div>
      </div>

      <div class="section-container">
        <h3>배차정보 입력</h3>
        <div class="form-grid">
           <div class="form-group">
            <label for="dispatch-driver">운전자</label>
            <input type="text" id="dispatch-driver" v-model="dispatch.driver" />
          </div>
          <div class="form-group">
            <label for="dispatch-vehicle-number">차량번호</label>
            <input type="text" id="dispatch-vehicle-number" v-model="dispatch.vehicleNumber" />
             <button class="search-btn">🔍</button>
          </div>
          <div class="form-group">
            <label>중량(K)</label>
            <input type="text" v-model.number="dispatch.weight" />
          </div>
          <div class="form-group">
            <label>용적</label>
            <div class="size-inputs">
              <input type="text" v-model.number="dispatch.volume" />
               <input type="text" placeholder="높이" />
              <input type="text" placeholder="넓이" />
              <input type="text" placeholder="길이" />
            </div>
          </div>
          <div class="form-group">
            <label>수량</label>
            <input type="text" v-model.number="dispatch.quantity" />
          </div>
          <div class="form-group form-group-full">
            <label for="dispatch-notes">비고</label>
            <input type="text" id="dispatch-notes" v-model="dispatch.notes" />
          </div>
        </div>
         <div class="form-actions">
           <button class="btn btn-primary">저장</button>
           <button class="btn btn-danger">삭제</button>
        </div>
      </div>

      <div class="table-container">
        <div class="table-actions">
          <span>전체 {{ dispatches.length }}건</span>
          <div>
            <button class="btn">행추가</button>
            <button class="btn">행삭제</button>
            <button class="btn" @click="exportDispatches">엑셀 다운로드</button>
          </div>
        </div>
        <table>
          <thead>
            <tr>
              <th><input type="checkbox" /></th>
              <th>날짜</th>
              <th>차량번호</th>
              <th>송장번호</th>
              <th>중량(K)</th>
              <th>수량</th>
              <th>용적</th>
              <th>상차지</th>
              <th>하차지</th>
              <th>예상거리/시간</th>
              <th>상태</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="(item, index) in dispatches" :key="index" :class="{ 'highlight': item.highlight }">
              <td><input type="checkbox" v-model="item.selected" /></td>
              <td>{{ item.date }}</td>
              <td>{{ item.vehicleNumber }}</td>
              <td>{{ item.invoiceNumber }}</td>
              <td>{{ item.weight }}</td>
              <td>{{ item.quantity }}</td>
              <td>{{ item.volume }}</td>
              <td>{{ item.from }}</td>
              <td>{{ item.to }}</td>
              <td>{{ item.time }}</td>
              <td>
                <span
                  :class="`status ${item.status.toLowerCase()}`"
                  @click="item.status === '비상' && goToEmergencyManagement()"
                  :style="item.status === '비상' ? { cursor: 'pointer' } : {}"
                >
                  {{ item.status }}
                </span>
              </td>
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
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import * as XLSX from 'xlsx';

const router = useRouter();

const goToEmergencyManagement = () => {
  router.push('/emergency-management');
};

const order = ref({
  client: '',
  number: 'DY20245270003',
  datetime: '2025-06-20T16:25',
  dispatchPartner: '',
  shipper: '현대자동차',
  loadingPoint: '',
  unloadingPoint: '',
  distanceTime: '',
  contact: '000-0000-0000',
  productName: '',
  weight: null,
  volume: 4500,
  specs: '',
  quantity: null,
  notes: ''
});

const dispatch = ref({
    driver: '홍길동',
    vehicleNumber: '123가4568',
    weight: null,
    volume: 4500,
    quantity: null,
    notes: ''
});

const dispatches = ref([
  { selected: true, date: '2025-05-29', vehicleNumber: '278거 2339', invoiceNumber: 'ABC12345678', weight: 2000, quantity: 120, volume: 4500, from: '전남 광양', to: '경기도 수원', time: '400KM/5시간', status: '운송중' },
  { selected: true, date: '2025-05-28', vehicleNumber: '239너 6452', invoiceNumber: 'ABC12345679', weight: 2000, quantity: 100, volume: 4500, from: '전남 광양', to: '경기도 수원', time: '400KM/5시간', status: '비상', highlight: true },
  { selected: false, date: '2025-05-27', vehicleNumber: '212가 4894', invoiceNumber: 'ABC12345670', weight: 1500, quantity: 110, volume: 4000, from: '전남 광양', to: '경기도 수원', time: '400KM/5시간', status: '완료' },
  { selected: false, date: '2025-05-27', vehicleNumber: '212가 4894', invoiceNumber: 'ABC12345670', weight: 1500, quantity: 110, volume: 4000, from: '전남 광양', to: '경기도 수원', time: '400KM/5시간', status: '완료' },
  { selected: false, date: '2025-05-27', vehicleNumber: '212가 4894', invoiceNumber: 'ABC12345670', weight: 1500, quantity: 110, volume: 4000, from: '전남 광양', to: '경기도 수원', time: '400KM/5시간', status: '완료' },
  { selected: true, date: '2025-05-29', vehicleNumber: '278거 2339', invoiceNumber: 'ABC12345678', weight: 2000, quantity: 120, volume: 4500, from: '전남 광양', to: '경기도 수원', time: '400KM/5시간', status: '운송중' },
  { selected: true, date: '2025-05-29', vehicleNumber: '278거 2339', invoiceNumber: 'ABC12345678', weight: 2000, quantity: 120, volume: 4500, from: '전남 광양', to: '경기도 수원', time: '400KM/5시간', status: '배차' },
  { selected: false, date: '2025-05-27', vehicleNumber: '212가 4894', invoiceNumber: 'ABC12345670', weight: 1500, quantity: 110, volume: 4000, from: '전남 광양', to: '경기도 수원', time: '400KM/5시간', status: '완료' },
  { selected: false, date: '2025-05-27', vehicleNumber: '212가 4894', invoiceNumber: 'ABC12345670', weight: 1500, quantity: 110, volume: 4000, from: '전남 광양', to: '경기도 수원', time: '400KM/5시간', status: '완료' },
  { selected: true, date: '2025-05-27', vehicleNumber: '212가 4894', invoiceNumber: 'ABC12345670', weight: 1500, quantity: 110, volume: 4000, from: '전남 광양', to: '경기도 수원', time: '400KM/5시간', status: '완료' },
]);

const exportToExcel = (data, fileName) => {
  const ws = XLSX.utils.json_to_sheet(data);
  const wb = XLSX.utils.book_new();
  XLSX.utils.book_append_sheet(wb, ws, 'Sheet1');
  XLSX.writeFile(wb, `${fileName}.xlsx`);
};

const exportDispatches = () => {
    exportToExcel(dispatches.value, '배차상세정보');
}

</script>

<style scoped>
.dispatch-details-container {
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
.form-group input[type="text"], .form-group select {
    width: calc(100% - 30px); /* Adjust width to leave space for button */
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


.form-group.form-group-full {
  grid-column: 1 / -1;
}

.size-inputs {
  display: flex;
  gap: 5px;
}

.size-inputs input {
  width: 25%;
}

.form-actions {
  display: flex;
  justify-content: center;
  gap: 10px;
  margin-top: 20px;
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

.btn-danger {
  background-color: #dc3545;
  color: white;
  border-color: #dc3545;
}

.btn-special {
  background-color: #6f42c1;
  color: white;
  border-color: #6f42c1;
}

.table-container {
  background-color: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0,0,0,0.1);
}

.table-actions {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

table {
  width: 100%;
  border-collapse: collapse;
}

th, td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

th {
  background-color: #f8f9fa;
  font-weight: bold;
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
  font-size: 0.9em;
  color: white;
}

.status.운송중 { background-color: #007bff; }
.status.비상 { background-color: #dc3545; }
.status.완료 { background-color: #28a745; }
.status.배차 { background-color: #ffc107; color: #333; }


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
