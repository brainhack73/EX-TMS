<script setup>
import { ref, computed } from 'vue';

// Master data: List of vehicles
const vehicles = ref([
  { car_id: 'VEH001', car_reg_no: '12가 3456', car_name: '현대 포터 II' },
  { car_id: 'VEH002', car_reg_no: '23나 7890', car_name: '기아 봉고 III' },
  { car_id: 'VEH003', car_reg_no: '34다 1234', car_name: '현대 마이티' },
]);

// Detail data: Maintenance history for all vehicles
const maintenanceHistory = ref([
  {
    maint_id: 'MNT001',
    car_id: 'VEH001',
    maint_date: '2023-10-15',
    maint_item: '엔진오일 교환',
    maint_cost: 150000,
    maint_details: '합성유로 교환',
  },
  {
    maint_id: 'MNT002',
    car_id: 'VEH001',
    maint_date: '2024-02-20',
    maint_item: '타이어 교체',
    maint_cost: 400000,
    maint_details: '4짝 모두 교체',
  },
  {
    maint_id: 'MNT003',
    car_id: 'VEH002',
    maint_date: '2024-01-10',
    maint_item: '브레이크 패드 교체',
    maint_cost: 200000,
    maint_details: '전륜, 후륜 패드 교체',
  },
]);

const selectedVehicle = ref(null);
const selectedMaintenanceItems = ref([]);

// Filter maintenance history based on the selected vehicle
const filteredHistory = computed(() => {
  if (!selectedVehicle.value) {
    return [];
  }
  return maintenanceHistory.value.filter(item => item.car_id === selectedVehicle.value.car_id);
});

const selectVehicle = (vehicle) => {
  selectedVehicle.value = vehicle;
  selectedMaintenanceItems.value = []; // Clear selection when vehicle changes
};

// Add a new row to the maintenance grid
const addRow = () => {
  if (!selectedVehicle.value) return;
  const newId = `MNT${String(maintenanceHistory.value.length + 1).padStart(3, '0')}`;
  maintenanceHistory.value.push({
    maint_id: newId,
    car_id: selectedVehicle.value.car_id,
    maint_date: new Date().toISOString().slice(0, 10), // Today's date
    maint_item: '',
    maint_cost: 0,
    maint_details: '',
    is_new: true, // Flag for new rows
  });
};

// Delete selected rows from the maintenance grid
const deleteRows = () => {
  if (selectedMaintenanceItems.value.length === 0) {
    alert('삭제할 항목을 선택하세요.');
    return;
  }
  if (confirm(`선택된 ${selectedMaintenanceItems.value.length}개의 항목을 삭제하시겠습니까?`)) {
      const idsToDelete = new Set(selectedMaintenanceItems.value);
      maintenanceHistory.value = maintenanceHistory.value.filter(item => !idsToDelete.has(item.maint_id));
      selectedMaintenanceItems.value = [];
      alert('삭제되었습니다.');
  }
};

// Save changes
const saveChanges = () => {
  // In a real app, you would send this data to a server
  console.log('Saving data:', filteredHistory.value);
  alert('유지보수 정보가 저장되었습니다.');
};

</script>

<template>
  <div class="maintenance-management">
    <!-- Master Grid: Vehicle List -->
    <div class="master-container">
      <h2>차량 선택</h2>
      <div class="table-container">
        <table>
          <thead>
            <tr>
              <th>차량 ID</th>
              <th>차량번호</th>
              <th>차량명</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="vehicle in vehicles" :key="vehicle.car_id" @click="selectVehicle(vehicle)" :class="{ selected: selectedVehicle && selectedVehicle.car_id === vehicle.car_id }">
              <td>{{ vehicle.car_id }}</td>
              <td>{{ vehicle.car_reg_no }}</td>
              <td>{{ vehicle.car_name }}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- Detail Grid: Maintenance History -->
    <div class="detail-container" v-if="selectedVehicle">
      <h2>유지보수 이력 ({{ selectedVehicle.car_reg_no }})</h2>
      <div class="table-container">
        <div class="table-actions">
          <span>전체 {{ filteredHistory.length }}건</span>
          <div>
            <button class="btn" @click="addRow">행추가</button>
            <button class="btn" @click="deleteRows">행삭제</button>
            <button class="btn primary" @click="saveChanges">저장</button>
          </div>
        </div>
        <table>
          <thead>
            <tr>
              <th><input type="checkbox" /></th>
              <th>유지보수일</th>
              <th>유지보수 항목</th>
              <th>비용</th>
              <th>상세내용</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in filteredHistory" :key="item.maint_id">
              <td><input type="checkbox" :value="item.maint_id" v-model="selectedMaintenanceItems" /></td>
              <td><input type="date" v-model="item.maint_date" /></td>
              <td><input type="text" v-model="item.maint_item" /></td>
              <td><input type="number" v-model="item.maint_cost" /></td>
              <td><input type="text" v-model="item.maint_details" /></td>
            </tr>
            <tr v-if="filteredHistory.length === 0">
                <td colspan="5">유지보수 이력이 없습니다.</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<style scoped>
.maintenance-management {
  padding: 20px;
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.table-container {
  margin-top: 10px;
}

.table-actions {
  display: flex;
  justify-content: space-between;
  margin-bottom: 10px;
}

.btn {
  margin-left: 5px;
  padding: 8px 12px;
  border: 1px solid #ccc;
  border-radius: 4px;
  cursor: pointer;
}

.btn.primary {
  background-color: #3498db;
  color: white;
  border-color: #3498db;
}

table {
  width: 100%;
  border-collapse: collapse;
}

th, td {
  border: 1px solid #ddd;
  padding: 8px;
  text-align: left;
}

thead {
  background-color: #f2f2f2;
}

tbody tr:hover {
  background-color: #f5f5f5;
}

tbody tr.selected {
  background-color: #e0e0e0;
  font-weight: bold;
}

tbody tr td input {
    width: 100%;
    padding: 6px;
    border: 1px solid transparent;
}

tbody tr td input:focus {
    border: 1px solid #3498db;
    outline: none;
}
</style>
