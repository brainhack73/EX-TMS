<template>
  <div class="carrier-management-container">
    <div class="main-content">
      <h2>운송사 관리</h2>

      <!-- 운송사 정보 입력 폼 -->
      <div class="section-container">
        <h3>운송사 정보 입력</h3>
        <form @submit.prevent="saveCarrier">
          <div class="form-grid">
            <!-- 기본 정보 -->
            <div class="form-group">
              <label for="tr-nm">운송사명 *</label>
              <input type="text" id="tr-nm" v-model="carrierForm.tr_nm" required />
            </div>
            <div class="form-group">
              <label for="tr-tp-cd">운송사 코드</label>
              <input type="text" id="tr-tp-cd" v-model="carrierForm.tr_tp_cd" readonly placeholder="저장 시 자동 생성됩니다" />
            </div>
            <div class="form-group">
              <label for="tr-biz-reg-no">사업자번호 *</label>
              <input type="text" id="tr-biz-reg-no" v-model="carrierForm.tr_biz_reg_no" required />
            </div>
            <div class="form-group">
              <label for="tr-addr">운송사 주소</label>
              <input type="text" id="tr-addr" v-model="carrierForm.tr_addr" />
            </div>
            
            <!-- 담당자 정보 -->
            <div class="form-group">
              <label for="tr-mngr-nm">담당자명 *</label>
              <input type="text" id="tr-mngr-nm" v-model="carrierForm.tr_mngr_nm" required />
            </div>
            <div class="form-group">
              <label for="tr-mngr-pno">담당자 연락처 *</label>
              <input type="text" id="tr-mngr-pno" v-model="carrierForm.tr_mngr_pno" required />
            </div>
            <div class="form-group">
              <label for="tr-mngr-email">담당자 이메일</label>
              <input type="email" id="tr-mngr-email" v-model="carrierForm.tr_mngr_email" />
            </div>
            
            <!-- 계좌 정보 -->
            <div class="form-group">
              <label for="tr-bank-nm">계좌 은행</label>
              <input type="text" id="tr-bank-nm" v-model="carrierForm.tr_bank_nm" />
            </div>
            <div class="form-group">
              <label for="tr-bank-no">계좌번호</label>
              <input type="text" id="tr-bank-no" v-model="carrierForm.tr_bank_no" />
            </div>
            <div class="form-group">
              <label for="tr-bill-rmk">정산 정보</label>
              <input type="text" id="tr-bill-rmk" v-model="carrierForm.tr_bill_rmk" />
            </div>
          </div>
          
          <div class="form-actions">
            <button type="submit" class="btn btn-primary" :disabled="loading">
              {{ loading ? '저장 중...' : '저장' }}
            </button>
            <button type="button" class="btn" @click="resetForm">초기화</button>
          </div>
        </form>
      </div>

      <!-- 저장 후 표시되는 하위 메뉴 버튼들 -->
      <div v-if="isCarrierSaved" class="section-container">
        <h3>관련 관리</h3>
        <div class="navigation-buttons">
          <button class="btn btn-success" @click="goToClientManagement">
            <span class="btn-icon">👥</span>
            거래처관리
          </button>
          <button class="btn btn-info" @click="goToVehicleManagement">
            <span class="btn-icon">🚗</span>
            차량관리
          </button>
        </div>
      </div>

      <!-- 저장된 운송사 정보 표시 -->
      <div v-if="isCarrierSaved && savedCarrierInfo" class="section-container">
        <h3>저장된 운송사 정보</h3>
        <div class="saved-info">
          <div class="info-grid">
            <div class="info-item">
              <label>운송사명:</label>
              <span>{{ savedCarrierInfo.tr_nm }}</span>
            </div>
            <div class="info-item">
              <label>운송사 코드:</label>
              <span>{{ savedCarrierInfo.tr_tp_cd }}</span>
            </div>
            <div class="info-item">
              <label>사업자번호:</label>
              <span>{{ savedCarrierInfo.tr_biz_reg_no }}</span>
            </div>
            <div class="info-item">
              <label>담당자명:</label>
              <span>{{ savedCarrierInfo.tr_mngr_nm }}</span>
            </div>
            <div class="info-item">
              <label>담당자 연락처:</label>
              <span>{{ savedCarrierInfo.tr_mngr_pno }}</span>
            </div>
            <div class="info-item">
              <label>등록일시:</label>
              <span>{{ formatDateTime(savedCarrierInfo.frst_rgst_dttm) }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
const api = inject('$api')
import { useAppStore } from '@/stores/app'
import { ref, onMounted } from 'vue'
import { useToastStore } from '@/stores/useToastStore'
import { useI18n } from 'vue-i18n'
import { useRouter } from 'vue-router'

const { t } = useI18n()
const useToast = useToastStore()
const appStore = useAppStore()
const router = useRouter()

const loading = ref(false)
const isCarrierSaved = ref(false)
const savedCarrierInfo = ref(null)

const carrierForm = ref({
  tr_id: '',
  tr_nm: '',
  tr_tp_cd: '',
  tr_biz_reg_no: '',
  tr_addr: '',
  tr_mngr_nm: '',
  tr_mngr_pno: '',
  tr_mngr_email: '',
  tr_bank_nm: '',
  tr_bank_no: '',
  tr_bill_rmk: ''
})

onMounted(() => {
  checkExistingCarrier()
})

const checkExistingCarrier = async () => {
  try {
    const response = await api.get('/api/tms/carrier/list', {
      params: {
        houseCd: appStore.userInfo?.houseCd || '',
        comCd: appStore.userInfo?.comCd || '',
        page: 1,
        size: 1
      }
    })
    
    if (response.data && response.data.list && response.data.list.length > 0) {
      const existingCarrier = response.data.list[0]
      carrierForm.value = {
        tr_id: existingCarrier.tr_id || '',
        tr_nm: existingCarrier.tr_nm || '',
        tr_tp_cd: existingCarrier.tr_tp_cd || '',
        tr_biz_reg_no: existingCarrier.tr_biz_reg_no || '',
        tr_addr: existingCarrier.tr_addr || '',
        tr_mngr_nm: existingCarrier.tr_mngr_nm || '',
        tr_mngr_pno: existingCarrier.tr_mngr_pno || '',
        tr_mngr_email: existingCarrier.tr_mngr_email || '',
        tr_bank_nm: existingCarrier.tr_bank_nm || '',
        tr_bank_no: existingCarrier.tr_bank_no || '',
        tr_bill_rmk: existingCarrier.tr_bill_rmk || ''
      }
      isCarrierSaved.value = true
      savedCarrierInfo.value = existingCarrier
    }
  } catch (err) {
    console.error('Failed to check existing carrier:', err)
  }
}

const saveCarrier = async () => {
  // 동의 확인 메시지 표시
  const consentMessage = '운송관리 기능에 동의하고, 운송정보를 저장합니다'
  if (!confirm(consentMessage)) {
    return
  }

  try {
    loading.value = true
    
    const payload = {
      ...carrierForm.value,
      houseCd: appStore.userInfo?.houseCd || '',
      comCd: appStore.userInfo?.comCd || '',
      comId: appStore.userInfo?.comId || '',
      userId: appStore.userInfo?.userId || ''
    }
    
    if (carrierForm.value.tr_id) {
      // 수정
      await api.put(`/api/tms/carrier/${carrierForm.value.tr_id}`, payload)
      useToast.showToast('운송사 정보가 수정되었습니다.', 'success')
    } else {
      // 신규 등록
      const response = await api.post('/api/tms/carrier', payload)
      if (response.data && response.data.trId) {
        carrierForm.value.tr_id = response.data.trId
      }
      if (response.data && response.data.trTpCd) {
        carrierForm.value.tr_tp_cd = response.data.trTpCd
      }
      useToast.showToast('운송사가 등록되었습니다.', 'success')
    }
    
    // 저장 완료 후 상태 업데이트
    isCarrierSaved.value = true
    savedCarrierInfo.value = { ...carrierForm.value }
    
  } catch (err) {
    console.error('Failed to save carrier:', err)
    useToast.showToast('운송사 저장 중 오류가 발생했습니다.', 'error')
  } finally {
    loading.value = false
  }
}

const resetForm = () => {
  carrierForm.value = {
    tr_id: '',
    tr_nm: '',
    tr_tp_cd: '',
    tr_biz_reg_no: '',
    tr_addr: '',
    tr_mngr_nm: '',
    tr_mngr_pno: '',
    tr_mngr_email: '',
    tr_bank_nm: '',
    tr_bank_no: '',
    tr_bill_rmk: ''
  }
  isCarrierSaved.value = false
  savedCarrierInfo.value = null
}

const goToClientManagement = () => {
  router.push('/tms/client-management')
}

const goToVehicleManagement = () => {
  router.push('/tms/vehicle-management')
}

const formatDateTime = (dateString) => {
  if (!dateString) return '-'
  const date = new Date(dateString)
  return date.toLocaleString('ko-KR')
}
</script>

<style scoped>
.carrier-management-container {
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
  margin-bottom: 30px;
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

.form-group input {
  padding: 10px;
  border: 1px solid #ccc;
  border-radius: 4px;
  font-size: 14px;
  transition: border-color 0.2s;
}

.form-group input:focus {
  outline: none;
  border-color: #007bff;
  box-shadow: 0 0 0 2px rgba(0, 123, 255, 0.25);
}

.form-group input[readonly] {
  background-color: #f8f9fa;
  color: #6c757d;
  cursor: not-allowed;
}

.form-actions {
  display: flex;
  justify-content: center;
  gap: 15px;
  margin-top: 20px;
}

.btn {
  padding: 12px 24px;
  border: 1px solid #ccc;
  border-radius: 4px;
  background-color: #f0f0f0;
  cursor: pointer;
  font-size: 14px;
  font-weight: 500;
  transition: all 0.2s;
  display: flex;
  align-items: center;
  gap: 8px;
}

.btn:hover:not(:disabled) {
  background-color: #e0e0e0;
}

.btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.btn-primary {
  background-color: #007bff;
  color: white;
  border-color: #007bff;
}

.btn-primary:hover:not(:disabled) {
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

.btn-info {
  background-color: #17a2b8;
  color: white;
  border-color: #17a2b8;
}

.btn-info:hover {
  background-color: #138496;
}

.navigation-buttons {
  display: flex;
  gap: 20px;
  justify-content: center;
  margin-top: 20px;
}

.navigation-buttons .btn {
  padding: 15px 30px;
  font-size: 16px;
  min-width: 150px;
}

.btn-icon {
  font-size: 18px;
}

.saved-info {
  background-color: #f8f9fa;
  padding: 20px;
  border-radius: 8px;
  border: 1px solid #e9ecef;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 15px;
}

.info-item {
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.info-item label {
  font-weight: bold;
  color: #555;
  font-size: 0.9em;
}

.info-item span {
  color: #333;
  font-size: 0.95em;
  padding: 5px 0;
}
</style>