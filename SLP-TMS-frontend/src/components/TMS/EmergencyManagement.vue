<script setup>
import { ref } from 'vue';
import * as XLSX from 'xlsx';

const emergencies = ref([
  {
    emgncy_no: 'EMG001',
    ordr_no: 'ORD001',
    dsptch_no: 'DSP001',
    clnt_id: 'CLT001',
    emgncy_datetime: '2024-05-21T10:30',
    emgncy_tp_cd: 'ACCIDENT',
    emgncy_desc: '차량 접촉 사고 발생',
    emgncy_loc: '서울시 강남구 테헤란로',
    del_yn: 'N',
  },
  {
    emgncy_no: 'EMG002',
    ordr_no: 'ORD002',
    dsptch_no: 'DSP002',
    clnt_id: 'CLT002',
    emgncy_datetime: '2024-05-22T14:00',
    emgncy_tp_cd: 'BREAKDOWN',
    emgncy_desc: '타이어 펑크',
    emgncy_loc: '경부고속도로 부산방향 150km 지점',
    del_yn: 'N',
  },
]);

const newEmergency = (item) => {
  const newId = `EMG${String(emergencies.value.length + 1).padStart(3, '0')}`;
    emergencies.value.unshift({ // Add to the top of the list
        emgncy_no: newId,
        ordr_no: '',
        dsptch_no: '',
        clnt_id: '',
        emgncy_datetime: new Date().toISOString().slice(0, 16),
        emgncy_tp_cd: '',
        emgncy_desc: '',
        emgncy_loc: '',
        del_yn: 'N',
        is_new: true,
    });
};

const deleteEmergency = (item) => {
    if(confirm('선택한 항목을 삭제하시겠습니까?')){
        emergencies.value = emergencies.value.filter(e => e.emgncy_no !== item.emgncy_no);
    }
};

const saveEmergencies = () => {
    // Logic to save data to a server would go here
    alert('비상 상황 정보가 저장되었습니다.');
};

const exportToExcel = (data, fileName) => {
  const ws = XLSX.utils.json_to_sheet(data);
  const wb = XLSX.utils.book_new();
  XLSX.utils.book_append_sheet(wb, ws, 'Sheet1');
  XLSX.writeFile(wb, `${fileName}.xlsx`);
};

const exportEmergencies = () => {
    exportToExcel(emergencies.value, '비상상황');
}

</script>

<template>
  <div class="emergency-management">
    <h2>비상상황 관리</h2>
    <div class="table-container">
      <div class="table-actions">
        <span>전체 {{ emergencies.length }}건</span>
        <div>
          <button class="btn" @click="exportEmergencies">엑셀다운로드</button>
          <button class="btn" @click="newEmergency">행추가</button>
          <button class="btn primary" @click="saveEmergencies">저장</button>
        </div>
      </div>
      <table>
        <thead>
          <tr>
            <th>비상상황 No</th>
            <th>접수번호</th>
            <th>배차번호</th>
            <th>거래처 ID</th>
            <th>발생일시</th>
            <th>비상상황유형</th>
            <th>비상상황내용</th>
            <th>발생위치</th>
            <th>삭제</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in emergencies" :key="item.emgncy_no">
            <td><input type="text" v-model="item.emgncy_no" readonly /></td>
            <td><input type="text" v-model="item.ordr_no" /></td>
            <td><input type="text" v-model="item.dsptch_no" /></td>
            <td><input type="text" v-model="item.clnt_id" /></td>
            <td><input type="datetime-local" v-model="item.emgncy_datetime" /></td>
            <td><input type="text" v-model="item.emgncy_tp_cd" /></td>
            <td><input type="text" v-model="item.emgncy_desc" /></td>
            <td><input type="text" v-model="item.emgncy_loc" /></td>
            <td><button class="btn btn-danger" @click="deleteEmergency(item)">삭제</button></td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<style scoped>
.emergency-management { padding: 20px; }
.table-container { margin-top: 20px; }
.table-actions { display: flex; justify-content: space-between; margin-bottom: 10px; }
.btn { margin-left: 5px; padding: 8px 12px; border: 1px solid #ccc; border-radius: 4px; cursor: pointer; }
.btn.primary { background-color: #3498db; color: white; border-color: #3498db; }
.btn.btn-danger { background-color: #e74c3c; color: white; border-color: #e74c3c; }
table { width: 100%; border-collapse: collapse; }
th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
thead { background-color: #f2f2f2; }
td input { width: 100%; padding: 6px; border: 1px solid #ddd; border-radius: 3px; }
td input:read-only { background-color: #f9f9f9; }
</style>
