<template>
  <div class="vehicle-management-container">
    <div class="main-content">
      <h2>차량 관리</h2>

      <div class="section-container">
        <h3>검색 조건</h3>
        <div class="form-grid">
          <div class="form-group">
            <label for="vehicle-number">차량번호</label>
            <input type="text" id="vehicle-number" v-model="condition.vehicleNumber" placeholder="차량번호 입력" />
            <button class="search-btn">🔍</button>
          </div>
          <div class="form-group">
            <label for="carrier-name">운송사명</label>
            <input type="text" id="carrier-name" v-model="condition.carrierName" placeholder="운송사명 입력" />
          </div>
          <div class="form-group">
            <label for="status">상태</label>
            <select id="status" v-model="condition.status">
              <option value="">전체</option>
              <option value="01">운행가능</option>
              <option value="02">운행중</option>
              <option value="03">정비중</option>
              <option value="04">사고</option>
              <option value="99">폐차</option>
            </select>
          </div>
          <div class="form-group">
            <label for="vehicle-type">차량유형</label>
            <select id="vehicle-type" v-model="condition.vehicleType">
              <option value="">전체</option>
              <option value="1T">1톤</option>
              <option value="2.5T">2.5톤</option>
              <option value="5T">5톤</option>
              <option value="10T">10톤</option>
              <option value="25T">25톤</option>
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
            <span>총 {{ vehicleList.length }}건</span>
          </div>
          <div class="table-buttons">
            <button class="btn btn-success" @click="openVehicleDetail(null)">신규등록</button>
            <button class="btn btn-warning" @click="downloadExcel('차량관리')">엑셀다운로드</button>
          </div>
        </div>

        <div class="table-container">
          <table>
            <thead>
              <tr>
                <th>번호</th>
                <th>차량번호</th>
                <th>운송사명</th>
                <th>기사명</th>
                <th>연락처</th>
                <th>차량유형</th>
                <th>적재량</th>
                <th>연식</th>
                <th>상태</th>
                <th>등록일</th>
                <th>관리</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(item, index) in vehicleList" :key="index">
                <td>{{ index + 1 }}</td>
                <td>
                  <a href="#" @click.prevent="openVehicleDetail(item)" class="text-link">
                    {{ item.car_reg_no }}
                  </a>
                </td>
                <td>{{ item.tr_nm }}</td>
                <td>{{ item.driver_nm }}</td>
                <td>{{ item.driver_pno }}</td>
                <td>{{ getVehicleTypeName(item.car_tp_cd) }}</td>
                <td>{{ item.load_capacity }}</td>
                <td>{{ item.car_year }}</td>
                <td>
                  <span class="status" :class="getStatusClass(item.car_sts_cd)">
                    {{ getStatusName(item.car_sts_cd) }}
                  </span>
                </td>
                <td>{{ formatDate(item.frst_rgst_dttm) }}</td>
                <td>
                  <button class="btn-small btn-primary" @click="openVehicleDetail(item)">수정</button>
                  <button class="btn-small btn-danger" @click="deleteVehicle(item)">삭제</button>
                  <button class="btn-small btn-info" @click="openDriverInfo(item)">기사정보</button>
                  <button class="btn-small btn-warning" @click="openMaintenanceInfo(item)">유지보수</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>

    <!-- 차량 상세 정보 모달 -->
    <div v-if="showVehicleDetail" class="modal-overlay" @click="closeVehicleDetail">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>{{ vehicle ? '차량 수정' : '신규 차량 등록' }}</h3>
          <button class="close-btn" @click="closeVehicleDetail">×</button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveVehicle">
            <div class="form-grid">
              <div class="form-group">
                <label for="car-reg-no">차량번호 *</label>
                <input type="text" id="car-reg-no" v-model="vehicleForm.car_reg_no" required />
              </div>
              <div class="form-group">
                <label for="tr-id">운송사 *</label>
                <select id="tr-id" v-model="vehicleForm.tr_id" required>
                  <option value="">운송사 선택</option>
                  <option v-for="carrier in carrierList" :key="carrier.tr_id" :value="carrier.tr_id">
                    {{ carrier.tr_nm }}
                  </option>
                </select>
              </div>
              <div class="form-group">
                <label for="car-tp-cd">차량유형 *</label>
                <select id="car-tp-cd" v-model="vehicleForm.car_tp_cd" required>
                  <option value="1T">1톤</option>
                  <option value="2.5T">2.5톤</option>
                  <option value="5T">5톤</option>
                  <option value="10T">10톤</option>
                  <option value="25T">25톤</option>
                </select>
              </div>
              <div class="form-group">
                <label for="load-capacity">적재량</label>
                <input type="text" id="load-capacity" v-model="vehicleForm.load_capacity" />
              </div>
              <div class="form-group">
                <label for="car-year">연식</label>
                <input type="number" id="car-year" v-model="vehicleForm.car_year" />
              </div>
              <div class="form-group">
                <label for="car-sts-cd">상태 *</label>
                <select id="car-sts-cd" v-model="vehicleForm.car_sts_cd" required>
                  <option value="01">운행가능</option>
                  <option value="02">운행중</option>
                  <option value="03">정비중</option>
                  <option value="04">사고</option>
                  <option value="99">폐차</option>
                </select>
              </div>
              <div class="form-group full-width">
                <label for="remark">비고</label>
                <textarea id="remark" v-model="vehicleForm.remark" rows="3"></textarea>
              </div>
            </div>
            <div class="form-actions">
              <button type="button" class="btn" @click="closeVehicleDetail">취소</button>
              <button type="submit" class="btn btn-primary">저장</button>
            </div>
          </form>
        </div>
      </div>
    </div>

    <!-- 우측 슬라이드 패널 -->
    <div v-if="showSlidePanel" class="slide-panel" :class="{ 'slide-in': showSlidePanel }">
      <div class="slide-panel-header">
        <h3>{{ slidePanelTitle }}</h3>
        <button class="close-btn" @click="closeSlidePanel">×</button>
      </div>
      <div class="slide-panel-body">
        <!-- 기사 정보 패널 -->
        <div v-if="slidePanelType === 'driver'">
          <div class="panel-actions">
            <button class="btn btn-success" @click="openDriverDetail(null)">신규기사</button>
          </div>
          <div class="table-container">
            <table>
              <thead>
                <tr>
                  <th>번호</th>
                  <th>기사명</th>
                  <th>연락처</th>
                  <th>면허번호</th>
                  <th>면허종류</th>
                  <th>관리</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="(item, index) in driverList" :key="index">
                  <td>{{ index + 1 }}</td>
                  <td>{{ item.driver_nm }}</td>
                  <td>{{ item.driver_pno }}</td>
                  <td>{{ item.license_no }}</td>
                  <td>{{ item.license_type }}</td>
                  <td>
                    <button class="btn-small btn-primary" @click="openDriverDetail(item)">수정</button>
                    <button class="btn-small btn-danger" @click="deleteDriver(item)">삭제</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>

        <!-- 유지보수 정보 패널 -->
        <div v-if="slidePanelType === 'maintenance'">
          <div class="panel-actions">
            <button class="btn btn-success" @click="openMaintenanceDetail(null)">신규유지보수</button>
          </div>
          <div class="table-container">
            <table>
              <thead>
                <tr>
                  <th>번호</th>
                  <th>유지보수일</th>
                  <th>유지보수내용</th>
                  <th>비용</th>
                  <th>업체명</th>
                  <th>관리</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="(item, index) in maintenanceList" :key="index">
                  <td>{{ index + 1 }}</td>
                  <td>{{ formatDate(item.maint_date) }}</td>
                  <td>{{ item.maint_content }}</td>
                  <td>{{ item.maint_cost }}</td>
                  <td>{{ item.maint_company }}</td>
                  <td>
                    <button class="btn-small btn-primary" @click="openMaintenanceDetail(item)">수정</button>
                    <button class="btn-small btn-danger" @click="deleteMaintenance(item)">삭제</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>

    <!-- 기사 상세 모달 -->
    <div v-if="showDriverDetail" class="modal-overlay" @click="closeDriverDetail">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>{{ driver ? '기사 수정' : '신규 기사 등록' }}</h3>
          <button class="close-btn" @click="closeDriverDetail">×</button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveDriver">
            <div class="form-grid">
              <div class="form-group">
                <label for="driver-nm">기사명 *</label>
                <input type="text" id="driver-nm" v-model="driverForm.driver_nm" required />
              </div>
              <div class="form-group">
                <label for="driver-pno">연락처 *</label>
                <input type="text" id="driver-pno" v-model="driverForm.driver_pno" required />
              </div>
              <div class="form-group">
                <label for="license-no">면허번호 *</label>
                <input type="text" id="license-no" v-model="driverForm.license_no" required />
              </div>
              <div class="form-group">
                <label for="license-type">면허종류 *</label>
                <select id="license-type" v-model="driverForm.license_type" required>
                  <option value="1종">1종</option>
                  <option value="2종">2종</option>
                </select>
              </div>
              <div class="form-group">
                <label for="license-date">면허취득일</label>
                <input type="date" id="license-date" v-model="driverForm.license_date" />
              </div>
              <div class="form-group full-width">
                <label for="remark">비고</label>
                <textarea id="remark" v-model="driverForm.remark" rows="3"></textarea>
              </div>
            </div>
            <div class="form-actions">
              <button type="button" class="btn" @click="closeDriverDetail">취소</button>
              <button type="submit" class="btn btn-primary">저장</button>
            </div>
          </form>
        </div>
      </div>
    </div>

    <!-- 유지보수 상세 모달 -->
    <div v-if="showMaintenanceDetail" class="modal-overlay" @click="closeMaintenanceDetail">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>{{ maintenance ? '유지보수 수정' : '신규 유지보수 등록' }}</h3>
          <button class="close-btn" @click="closeMaintenanceDetail">×</button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="saveMaintenance">
            <div class="form-grid">
              <div class="form-group">
                <label for="maint-date">유지보수일 *</label>
                <input type="date" id="maint-date" v-model="maintenanceForm.maint_date" required />
              </div>
              <div class="form-group">
                <label for="maint-content">유지보수내용 *</label>
                <input type="text" id="maint-content" v-model="maintenanceForm.maint_content" required />
              </div>
              <div class="form-group">
                <label for="maint-cost">비용</label>
                <input type="number" id="maint-cost" v-model="maintenanceForm.maint_cost" />
              </div>
              <div class="form-group">
                <label for="maint-company">업체명</label>
                <input type="text" id="maint-company" v-model="maintenanceForm.maint_company" />
              </div>
              <div class="form-group">
                <label for="maint-type">유지보수유형</label>
                <select id="maint-type" v-model="maintenanceForm.maint_type">
                  <option value="정기점검">정기점검</option>
                  <option value="수리">수리</option>
                  <option value="교체">교체</option>
                  <option value="기타">기타</option>
                </select>
              </div>
              <div class="form-group full-width">
                <label for="remark">비고</label>
                <textarea id="remark" v-model="maintenanceForm.remark" rows="3"></textarea>
              </div>
            </div>
            <div class="form-actions">
              <button type="button" class="btn" @click="closeMaintenanceDetail">취소</button>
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
const vehicleList = ref([])
const carrierList = ref([])
const totalCount = ref(0)
const showVehicleDetail = ref(false)
const vehicle = ref(null)
const vehicleForm = ref({
  car_id: '',
  car_reg_no: '',
  tr_id: '',
  car_tp_cd: '1T',
  load_capacity: '',
  car_year: '',
  car_sts_cd: '01',
  remark: ''
})

// 우측 슬라이드 패널 관련
const showSlidePanel = ref(false)
const slidePanelType = ref('')
const slidePanelTitle = ref('')
const selectedVehicle = ref(null)

// 기사 정보 관련
const driverList = ref([])
const showDriverDetail = ref(false)
const driver = ref(null)
const driverForm = ref({
  driver_id: '',
  driver_nm: '',
  driver_pno: '',
  license_no: '',
  license_type: '1종',
  license_date: '',
  remark: ''
})

// 유지보수 정보 관련
const maintenanceList = ref([])
const showMaintenanceDetail = ref(false)
const maintenance = ref(null)
const maintenanceForm = ref({
  maint_id: '',
  maint_date: '',
  maint_content: '',
  maint_cost: '',
  maint_company: '',
  maint_type: '정기점검',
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
  vehicleNumber: '',
  carrierName: '',
  status: '',
  vehicleType: ''
})

const statusOptions = [
  { name: '전체', value: '' },
  { name: '운행가능', value: '01' },
  { name: '운행중', value: '02' },
  { name: '정비중', value: '03' },
  { name: '사고', value: '04' },
  { name: '폐차', value: '99' }
]

const vehicleTypeOptions = [
  { name: '전체', value: '' },
  { name: '1톤', value: '1T' },
  { name: '2.5톤', value: '2.5T' },
  { name: '5톤', value: '5T' },
  { name: '10톤', value: '10T' },
  { name: '25톤', value: '25T' }
]

onMounted(() => {
  fetchList()
  fetchCarrierList()
})

const fetchList = async () => {
  try {
    loading.value = true
    const response = await api.get('/api/tms/vehicle/list', {
      params: {
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        comId: appStore.userInfo?.comId || '',
        carRegNo: condition.value.vehicleNumber,
        carStsCd: condition.value.status,
        carTpCd: condition.value.vehicleType,
        page: page.value,
        size: itemsPerPage.value === -1 ? 1000 : itemsPerPage.value
      }
    })
    if (response.data) {
      vehicleList.value = response.data.list || []
      totalCount.value = response.data.totalCount || 0
    }
  } catch (err) {
    console.error('Failed to fetch vehicle list:', err)
    useToast.showToast('차량 목록 조회 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const fetchCarrierList = async () => {
  try {
    const response = await api.get('/api/tms/carrier/list', {
      params: {
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        page: 1,
        size: 1000
      }
    })
    if (response.data) {
      carrierList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch carrier list:', err)
  }
}

const openVehicleDetail = (item) => {
  vehicle.value = item
  if (item) {
    // 수정 모드
    vehicleForm.value = {
      car_id: item.car_id || '',
      car_reg_no: item.car_reg_no || '',
      tr_id: item.tr_id || '',
      car_tp_cd: item.car_tp_cd || '1T',
      load_capacity: item.load_capacity || '',
      car_year: item.car_year || '',
      car_sts_cd: item.car_sts_cd || '01',
      remark: item.remark || ''
    }
  } else {
    // 신규 등록 모드
    vehicleForm.value = {
      car_id: '',
      car_reg_no: '',
      tr_id: '',
      car_tp_cd: '1T',
      load_capacity: '',
      car_year: '',
      car_sts_cd: '01',
      remark: ''
    }
  }
  showVehicleDetail.value = true
}

const closeVehicleDetail = () => {
  showVehicleDetail.value = false
  vehicle.value = null
  vehicleForm.value = {
    car_id: '',
    car_reg_no: '',
    tr_id: '',
    car_tp_cd: '1T',
    load_capacity: '',
    car_year: '',
    car_sts_cd: '01',
    remark: ''
  }
}

const saveVehicle = async () => {
  try {
    loading.value = true
    
    const payload = {
      ...vehicleForm.value,
      houseCd: appStore.userInfo?.houseCd || '',
      comCd: appStore.userInfo?.comCd || '',
      comId: appStore.userInfo?.comId || ''
    }
    
    if (vehicle.value) {
      // 수정
      await api.put(`/api/tms/vehicle/${vehicle.value.car_id}`, payload)
      useToast.showToast('차량 정보가 수정되었습니다.', 'success')
    } else {
      // 신규 등록
      await api.post('/api/tms/vehicle', payload)
      useToast.showToast('차량이 등록되었습니다.', 'success')
    }
    
    closeVehicleDetail()
    fetchList()
  } catch (err) {
    console.error('Failed to save vehicle:', err)
    useToast.showToast('차량 저장 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const deleteVehicle = async (item) => {
  if (!confirm('정말로 이 차량을 삭제하시겠습니까?')) {
    return
  }
  
  try {
    loading.value = true
    await api.delete(`/api/tms/vehicle/${item.car_id}`)
    useToast.showToast('차량이 삭제되었습니다.', 'success')
    fetchList()
  } catch (err) {
    console.error('Failed to delete vehicle:', err)
    useToast.showToast('차량 삭제 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

// 우측 슬라이드 패널 관련 함수들
const openDriverInfo = async (item) => {
  selectedVehicle.value = item
  slidePanelType.value = 'driver'
  slidePanelTitle.value = `${item.car_reg_no} - 기사 정보`
  showSlidePanel.value = true
  await fetchDriverList()
}

const openMaintenanceInfo = async (item) => {
  selectedVehicle.value = item
  slidePanelType.value = 'maintenance'
  slidePanelTitle.value = `${item.car_reg_no} - 유지보수 정보`
  showSlidePanel.value = true
  await fetchMaintenanceList()
}

const closeSlidePanel = () => {
  showSlidePanel.value = false
  slidePanelType.value = ''
  slidePanelTitle.value = ''
  selectedVehicle.value = null
  driverList.value = []
  maintenanceList.value = []
}

const fetchDriverList = async () => {
  try {
    const response = await api.get('/api/tms/vehicle/drivers', {
      params: {
        carId: selectedVehicle.value?.car_id
      }
    })
    if (response.data) {
      driverList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch driver list:', err)
    useToast.showToast('기사 목록 조회 중 오류가 발생했습니다.', 'error')
  }
}

const fetchMaintenanceList = async () => {
  try {
    const response = await api.get('/api/tms/vehicle/maintenance', {
      params: {
        carId: selectedVehicle.value?.car_id
      }
    })
    if (response.data) {
      maintenanceList.value = response.data.list || []
    }
  } catch (err) {
    console.error('Failed to fetch maintenance list:', err)
    useToast.showToast('유지보수 목록 조회 중 오류가 발생했습니다.', 'error')
  }
}

// 기사 정보 CRUD 함수들
const openDriverDetail = (item) => {
  driver.value = item
  if (item) {
    // 수정 모드
    driverForm.value = {
      driver_id: item.driver_id || '',
      driver_nm: item.driver_nm || '',
      driver_pno: item.driver_pno || '',
      license_no: item.license_no || '',
      license_type: item.license_type || '1종',
      license_date: item.license_date || '',
      remark: item.remark || ''
    }
  } else {
    // 신규 등록 모드
    driverForm.value = {
      driver_id: '',
      driver_nm: '',
      driver_pno: '',
      license_no: '',
      license_type: '1종',
      license_date: '',
      remark: ''
    }
  }
  showDriverDetail.value = true
}

const closeDriverDetail = () => {
  showDriverDetail.value = false
  driver.value = null
  driverForm.value = {
    driver_id: '',
    driver_nm: '',
    driver_pno: '',
    license_no: '',
    license_type: '1종',
    license_date: '',
    remark: ''
  }
}

const saveDriver = async () => {
  try {
    loading.value = true
    
    const payload = {
      ...driverForm.value,
      carId: selectedVehicle.value?.car_id,
      houseCd: appStore.userInfo?.houseCd || '',
      comCd: appStore.userInfo?.comCd || '',
      comId: appStore.userInfo?.comId || ''
    }
    
    if (driver.value) {
      // 수정
      await api.put(`/api/tms/vehicle/driver/${driver.value.driver_id}`, payload)
      useToast.showToast('기사 정보가 수정되었습니다.', 'success')
    } else {
      // 신규 등록
      await api.post('/api/tms/vehicle/driver', payload)
      useToast.showToast('기사가 등록되었습니다.', 'success')
    }
    
    closeDriverDetail()
    fetchDriverList()
  } catch (err) {
    console.error('Failed to save driver:', err)
    useToast.showToast('기사 저장 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const deleteDriver = async (item) => {
  if (!confirm('정말로 이 기사를 삭제하시겠습니까?')) {
    return
  }
  
  try {
    loading.value = true
    await api.delete(`/api/tms/vehicle/driver/${item.driver_id}`)
    useToast.showToast('기사가 삭제되었습니다.', 'success')
    fetchDriverList()
  } catch (err) {
    console.error('Failed to delete driver:', err)
    useToast.showToast('기사 삭제 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

// 유지보수 정보 CRUD 함수들
const openMaintenanceDetail = (item) => {
  maintenance.value = item
  if (item) {
    // 수정 모드
    maintenanceForm.value = {
      maint_id: item.maint_id || '',
      maint_date: item.maint_date || '',
      maint_content: item.maint_content || '',
      maint_cost: item.maint_cost || '',
      maint_company: item.maint_company || '',
      maint_type: item.maint_type || '정기점검',
      remark: item.remark || ''
    }
  } else {
    // 신규 등록 모드
    maintenanceForm.value = {
      maint_id: '',
      maint_date: '',
      maint_content: '',
      maint_cost: '',
      maint_company: '',
      maint_type: '정기점검',
      remark: ''
    }
  }
  showMaintenanceDetail.value = true
}

const closeMaintenanceDetail = () => {
  showMaintenanceDetail.value = false
  maintenance.value = null
  maintenanceForm.value = {
    maint_id: '',
    maint_date: '',
    maint_content: '',
    maint_cost: '',
    maint_company: '',
    maint_type: '정기점검',
    remark: ''
  }
}

const saveMaintenance = async () => {
  try {
    loading.value = true
    
    const payload = {
      ...maintenanceForm.value,
      carId: selectedVehicle.value?.car_id,
      houseCd: appStore.userInfo?.houseCd || '',
      comCd: appStore.userInfo?.comCd || '',
      comId: appStore.userInfo?.comId || ''
    }
    
    if (maintenance.value) {
      // 수정
      await api.put(`/api/tms/vehicle/maintenance/${maintenance.value.maint_id}`, payload)
      useToast.showToast('유지보수 정보가 수정되었습니다.', 'success')
    } else {
      // 신규 등록
      await api.post('/api/tms/vehicle/maintenance', payload)
      useToast.showToast('유지보수가 등록되었습니다.', 'success')
    }
    
    closeMaintenanceDetail()
    fetchMaintenanceList()
  } catch (err) {
    console.error('Failed to save maintenance:', err)
    useToast.showToast('유지보수 저장 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const deleteMaintenance = async (item) => {
  if (!confirm('정말로 이 유지보수 정보를 삭제하시겠습니까?')) {
    return
  }
  
  try {
    loading.value = true
    await api.delete(`/api/tms/vehicle/maintenance/${item.maint_id}`)
    useToast.showToast('유지보수 정보가 삭제되었습니다.', 'success')
    fetchMaintenanceList()
  } catch (err) {
    console.error('Failed to delete maintenance:', err)
    useToast.showToast('유지보수 삭제 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const search = () => {
  fetchList()
}

const reset = () => {
  condition.value = {
    vehicleNumber: '',
    carrierName: '',
    status: '',
    vehicleType: ''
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
      return 'status-info'
    case '04':
      return 'status-error'
    case '99':
      return 'status-unknown'
    default:
      return 'status-unknown'
  }
}

const getStatusName = (status) => {
  switch (status) {
    case '01':
      return '운행가능'
    case '02':
      return '운행중'
    case '03':
      return '정비중'
    case '04':
      return '사고'
    case '99':
      return '폐차'
    default:
      return '미분류'
  }
}

const getVehicleTypeName = (type) => {
  const typeMap = {
    '1T': '1톤',
    '2.5T': '2.5톤',
    '5T': '5톤',
    '10T': '10톤',
    '25T': '25톤'
  }
  return typeMap[type] || type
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
  worksheet.addRow(['번호', '차량번호', '운송사명', '기사명', '연락처', '차량유형', '적재량', '연식', '상태', '등록일'])
  
  // 데이터 추가
  vehicleList.value.forEach((item, index) => {
    worksheet.addRow([
      index + 1,
      item.car_reg_no,
      item.tr_nm,
      item.driver_nm,
      item.driver_pno,
      getVehicleTypeName(item.car_tp_cd),
      item.load_capacity,
      item.car_year,
      getStatusName(item.car_sts_cd),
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
.vehicle-management-container {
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
.status-info { background-color: #17a2b8; }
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

.panel-actions {
  margin-bottom: 15px;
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