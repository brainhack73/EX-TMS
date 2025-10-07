<script setup>
import { ref } from 'vue';

const carrier = ref({
  com_id: 'COM001',
  tr_nm: '천일정기화물',
  tr_tp_cd: '운송사',
  tr_biz_reg_no: '123-45-67890',
  tr_addr: '서울특별시 강남구 테헤란로 411',
  tr_mngr_nm: '김철수',
  tr_mngr_pno: '010-1234-5678',
  tr_mngr_email: 'kim@chunil.co.kr',
  tr_bank_nm: '신한은행',
  tr_bank_no: '110-123-456789',
  del_yn: 'N',
});

const save = () => {
  // Implement save logic here
  console.log('Saving:', carrier.value);
  alert('운송사 정보가 저장되었습니다.');
};

const createNew = () => {
    carrier.value = {
    com_id: '',
    tr_nm: '',
    tr_tp_cd: '',
    tr_biz_reg_no: '',
    tr_addr: '',
    tr_mngr_nm: '',
    tr_mngr_pno: '',
    tr_mngr_email: '',
    tr_bank_nm: '',
    tr_bank_no: '',
    del_yn: 'N',
  };
  alert('신규 운송사 정보를 입력하세요.');
}

const remove = () => {
    if(confirm(`'${carrier.value.tr_nm}' 운송사 정보를 삭제하시겠습니까?`)){
        // Implement delete logic here
        console.log('Deleting:', carrier.value.com_id);
        createNew();
        alert('운송사 정보가 삭제되었습니다.');
    }
}

</script>

<template>
  <div class="carrier-management">
    <div class="header">
        <h2>운송사 정보관리</h2>
        <div class="actions">
          <button class="btn" @click="createNew">신규</button>
          <button class="btn" @click="remove">삭제</button>
          <button class="btn primary" @click="save">저장</button>
        </div>
    </div>
    <form @submit.prevent="save">
      <div class="form-grid">
        <div class="form-group">
          <label for="com_id">운송사 ID</label>
          <input type="text" id="com_id" v-model="carrier.com_id" />
        </div>
        <div class="form-group">
          <label for="tr_nm">운송사명</label>
          <input type="text" id="tr_nm" v-model="carrier.tr_nm" />
        </div>
        <div class="form-group">
          <label for="tr_tp_cd">운송사코드</label>
          <input type="text" id="tr_tp_cd" v-model="carrier.tr_tp_cd" />
        </div>
        <div class="form-group">
          <label for="tr_biz_reg_no">사업자번호</label>
          <input type="text" id="tr_biz_reg_no" v-model="carrier.tr_biz_reg_no" />
        </div>
        <div class="form-group form-group-full">
          <label for="tr_addr">주소</label>
          <input type="text" id="tr_addr" v-model="carrier.tr_addr" />
        </div>
        <div class="form-group">
          <label for="tr_mngr_nm">담당자</label>
          <input type="text" id="tr_mngr_nm" v-model="carrier.tr_mngr_nm" />
        </div>
        <div class="form-group">
          <label for="tr_mngr_pno">연락처</label>
          <input type="text" id="tr_mngr_pno" v-model="carrier.tr_mngr_pno" />
        </div>
        <div class="form-group form-group-full">
          <label for="tr_mngr_email">이메일</label>
          <input type="email" id="tr_mngr_email" v-model="carrier.tr_mngr_email" />
        </div>
        <div class="form-group">
          <label for="tr_bank_nm">은행</label>
          <input type="text" id="tr_bank_nm" v-model="carrier.tr_bank_nm" />
        </div>
        <div class="form-group">
          <label for="tr_bank_no">계좌번호</label>
          <input type="text" id="tr_bank_no" v-model="carrier.tr_bank_no" />
        </div>
         <div class="form-group">
          <label for="del_yn">삭제여부</label>
          <select id="del_yn" v-model="carrier.del_yn">
            <option value="N">No</option>
            <option value="Y">Yes</option>
          </select>
        </div>
      </div>
    </form>
  </div>
</template>

<style scoped>
.carrier-management {
  padding: 20px;
}
.header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;
}
.actions .btn {
  margin-left: 10px;
}
.btn.primary {
    background-color: #3498db;
    color: white;
}
.form-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}
.form-group {
  display: flex;
  flex-direction: column;
}
.form-group-full {
  grid-column: span 2;
}
.form-group label {
  margin-bottom: 5px;
  font-weight: bold;
  font-size: 14px;
}
.form-group input, .form-group select {
  padding: 10px;
  border: 1px solid #ccc;
  border-radius: 4px;
  font-size: 16px;
}
</style>
