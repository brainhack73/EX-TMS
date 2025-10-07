<script setup>
import { ref, computed } from 'vue';
import * as XLSX from 'xlsx';

// --- Data --- //
const vehicles = ref([
  {
    car_id: 'VEH001', car_reg_no: '12가 3456', car_name: '현대 포터 II', car_yr_spc: '2022', car_tn: '1톤', car_sts_cd: '운행중',
  },
  {
    car_id: 'VEH002', car_reg_no: '23나 7890', car_name: '기아 봉고 III', car_yr_spc: '2023', car_tn: '1톤', car_sts_cd: '대기',
  },
]);

const maintenanceHistory = ref([
  { maint_id: 'MNT001', car_id: 'VEH001', car_mng_no: 'MNG001', car_mng_cd: '정기', car_mng_cnt: '엔진오일 교환', car_mng_dt: '2023-10-15', car_mng_rmk1: '합성유' },
  { maint_id: 'MNT002', car_id: 'VEH001', car_mng_no: 'MNG002', car_mng_cd: '수시', car_mng_cnt: '타이어 교체', car_mng_dt: '2024-02-20', car_mng_rmk1: '4짝 교체' },
  { maint_id: 'MNT003', car_id: 'VEH002', car_mng_no: 'MNG003', car_mng_cd: '정기', car_mng_cnt: '브레이크 패드 교체', car_mng_dt: '2024-01-10', car_mng_rmk1: '전/후륜' },
]);

const driverInfo = ref([
  { driver_id: 'DRV001', car_id: 'VEH001', drivername: '김기사', driverphone: '010-1111-1111', driver_reg_no: '123-45-67890', driver_hire_dt: '2022-01-15', driver_sts_cd: '재직' },
  { driver_id: 'DRV002', car_id: 'VEH002', drivername: '이기사', driverphone: '010-2222-2222', driver_reg_no: '234-56-78901', driver_hire_dt: '2023-07-01', driver_sts_cd: '재직' },
]);

// --- Slider State --- //
const showSlider = ref(false);
const sliderTitle = ref('');
const sliderContent = ref(null); // 'maintenance' or 'driver'
const activeVehicle = ref(null);

// --- Computed Properties for Slider --- //
const maintenanceForActiveVehicle = computed(() => {
  if (!activeVehicle.value) return [];
  return maintenanceHistory.value.filter(item => item.car_id === activeVehicle.value.car_id);
});

const driverForActiveVehicle = computed(() => {
  if (!activeVehicle.value) return [];
  return driverInfo.value.filter(item => item.car_id === activeVehicle.value.car_id);
});

// --- Functions --- //
const openSlider = (vehicle, content) => {
  activeVehicle.value = vehicle;
  sliderContent.value = content;
  if (content === 'maintenance') {
    sliderTitle.value = `유지보수 정보 (${vehicle.car_reg_no})`;
  } else {
    sliderTitle.value = `기사 정보 (${vehicle.car_reg_no})`;
  }
  showSlider.value = true;
};

const closeSlider = () => {
  showSlider.value = false;
  // Delay reset to allow slider to close smoothly
  setTimeout(() => {
    activeVehicle.value = null;
    sliderContent.value = null;
    sliderTitle.value = '';
  }, 300);
};

const exportToExcel = (data, fileName) => {
  const ws = XLSX.utils.json_to_sheet(data);
  const wb = XLSX.utils.book_new();
  XLSX.utils.book_append_sheet(wb, ws, 'Sheet1');
  XLSX.writeFile(wb, `${fileName}.xlsx`);
};

const exportVehicles = () => {
    exportToExcel(vehicles.value, '차량목록');
}

const exportMaintenance = () => {
    if (activeVehicle.value) {
        exportToExcel(maintenanceForActiveVehicle.value, `${activeVehicle.value.car_reg_no}_유지보수이력`);
    }
}

const exportDrivers = () => {
    if (activeVehicle.value) {
        exportToExcel(driverForActiveVehicle.value, `${activeVehicle.value.car_reg_no}_기사정보`);
    }
}

</script>

<template>
  <div class="vehicle-management">
    <!-- Main Vehicle Grid -->
    <div class="grid-container">
      <h2>차량 목록</h2>
      <div class="table-actions">
        <span>전체 {{ vehicles.length }}건</span>
        <div>
          <button class="btn" @click="exportVehicles">엑셀다운로드</button>
          <button class="btn">차량추가</button>
          <button class="btn">차량삭제</button>
          <button class="btn primary">저장</button>
        </div>
      </div>
      <table>
        <thead>
          <tr>
            <th><input type="checkbox" /></th>
            <th>차량번호</th>
            <th>차량명</th>
            <th>차량연식</th>
            <th>차량톤수</th>
            <th>상태</th>
            <th>관리</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="vehicle in vehicles" :key="vehicle.car_id">
            <td><input type="checkbox" /></td>
            <td>{{ vehicle.car_reg_no }}</td>
            <td>{{ vehicle.car_name }}</td>
            <td>{{ vehicle.car_yr_spc }}</td>
            <td>{{ vehicle.car_tn }}</td>
            <td>{{ vehicle.car_sts_cd }}</td>
            <td>
              <button class="btn btn-small" @click="openSlider(vehicle, 'maintenance')">유지보수</button>
              <button class="btn btn-small" @click="openSlider(vehicle, 'driver')">기사정보</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Slide-in Panel -->
    <div class="slider-overlay" v-if="showSlider" @click="closeSlider"></div>
    <div class="slider-panel" :class="{ open: showSlider }">
      <div class="slider-header">
        <h3>{{ sliderTitle }}</h3>
        <button class="close-btn" @click="closeSlider">&times;</button>
      </div>
      <div class="slider-content">
        
        <!-- Maintenance Grid -->
        <div v-if="sliderContent === 'maintenance'" class="detail-grid">
           <div class="table-actions">
                <span>전체 {{ maintenanceForActiveVehicle.length }}건</span>
                 <div>
                  <button class="btn" @click="exportMaintenance">엑셀다운로드</button>
                  <button class="btn">행추가</button>
                  <button class="btn">행삭제</button>
                  <button class="btn primary">저장</button>
                </div>
            </div>
          <table>
            <thead><tr><th>유지보수번호</th><th>코드</th><th>내용</th><th>일자</th><th>비고</th></tr></thead>
            <tbody>
                <tr v-for="item in maintenanceForActiveVehicle" :key="item.maint_id">
                    <td><input type="text" v-model="item.car_mng_no"></td>
                    <td><input type="text" v-model="item.car_mng_cd"></td>
                    <td><input type="text" v-model="item.car_mng_cnt"></td>
                    <td><input type="date" v-model="item.car_mng_dt"></td>
                    <td><input type="text" v-model="item.car_mng_rmk1"></td>
                </tr>
            </tbody>
          </table>
        </div>

        <!-- Driver Info Grid -->
        <div v-if="sliderContent === 'driver'" class="detail-grid">
            <div class="table-actions">
                <span>전체 {{ driverForActiveVehicle.length }}건</span>
                 <div>
                  <button class="btn" @click="exportDrivers">엑셀다운로드</button>
                  <button class="btn">행추가</button>
                  <button class="btn">행삭제</button>
                  <button class="btn primary">저장</button>
                </div>
            </div>
          <table>
            <thead><tr><th>기사명</th><th>전화번호</th><th>운전면허번호</th><th>고용일자</th><th>상태</th></tr></thead>
            <tbody>
              <tr v-for="item in driverForActiveVehicle" :key="item.driver_id">
                <td><input type="text" v-model="item.drivername"></td>
                <td><input type="text" v-model="item.driverphone"></td>
                <td><input type="text" v-model="item.driver_reg_no"></td>
                <td><input type="date" v-model="item.driver_hire_dt"></td>
                <td><input type="text" v-model="item.driver_sts_cd"></td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.vehicle-management { padding: 20px; }
.grid-container { width: 100%; }
.table-actions { display: flex; justify-content: space-between; align-items: center; margin-bottom: 10px; }
.btn { margin-left: 5px; padding: 8px 12px; border: 1px solid #ccc; border-radius: 4px; cursor: pointer; background-color: #f0f0f0; }
.btn.primary { background-color: #3498db; color: white; border-color: #3498db; }
.btn-small { padding: 4px 8px; font-size: 12px; }
table { width: 100%; border-collapse: collapse; margin-top: 10px; }
th, td { border: 1px solid #ddd; padding: 10px; text-align: left; font-size: 14px; }
thead { background-color: #f2f2f2; }
tbody tr:hover { background-color: #f9f9f9; }
td:last-child { text-align: center; }

/* Slider Styles */
.slider-overlay { position: fixed; top: 0; left: 0; width: 100%; height: 100%; background-color: rgba(0, 0, 0, 0.5); z-index: 1000; }
.slider-panel { position: fixed; top: 0; right: -800px; width: 800px; height: 100%; background-color: white; box-shadow: -2px 0 8px rgba(0,0,0,0.15); z-index: 1001; transition: right 0.3s ease-in-out; display: flex; flex-direction: column; }
.slider-panel.open { right: 0; }
.slider-header { display: flex; justify-content: space-between; align-items: center; padding: 15px 20px; border-bottom: 1px solid #eee; }
.slider-header h3 { margin: 0; }
.close-btn { background: none; border: none; font-size: 24px; cursor: pointer; }
.slider-content { padding: 20px; flex-grow: 1; overflow-y: auto; }
.detail-grid input { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
</style>
