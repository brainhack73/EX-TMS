<template>
  <div class="appbar-container">
    <div class="appbar-content">
      <div class="breadcrumb">
        <span class="breadcrumb-item">홈</span>
        <span class="breadcrumb-separator">></span>
        <span class="breadcrumb-item">TMS</span>
        <span class="breadcrumb-separator">></span>
        <span class="breadcrumb-item current">{{ currentPage }}</span>
      </div>
      
      <div class="appbar-actions">
        <button class="btn-action" @click="refresh">
          <span class="btn-icon">🔄</span>
          <span class="btn-text">새로고침</span>
        </button>
        <button class="btn-action" @click="exportData">
          <span class="btn-icon">📊</span>
          <span class="btn-text">엑셀다운로드</span>
        </button>
        <button class="btn-action" @click="print">
          <span class="btn-icon">🖨️</span>
          <span class="btn-text">인쇄</span>
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const props = defineProps({
  currentPage: {
    type: String,
    default: '대시보드'
  }
})

const refresh = () => {
  console.log('새로고침')
  // 실제 구현에서는 페이지 새로고침 또는 데이터 갱신
}

const exportData = () => {
  console.log('엑셀다운로드')
  // 실제 구현에서는 엑셀 다운로드 기능
}

const print = () => {
  console.log('인쇄')
  // 실제 구현에서는 인쇄 기능
}
</script>

<style scoped>
.appbar-container {
  background-color: #ecf0f1;
  border-bottom: 1px solid #bdc3c7;
  padding: 0 20px;
}

.appbar-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 50px;
}

.breadcrumb {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 0.9em;
  color: #7f8c8d;
}

.breadcrumb-item {
  color: #7f8c8d;
}

.breadcrumb-item.current {
  color: #2c3e50;
  font-weight: 500;
}

.breadcrumb-separator {
  color: #bdc3c7;
}

.appbar-actions {
  display: flex;
  gap: 10px;
}

.btn-action {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 8px 12px;
  background-color: white;
  border: 1px solid #bdc3c7;
  border-radius: 4px;
  cursor: pointer;
  font-size: 0.9em;
  color: #2c3e50;
  transition: all 0.2s;
}

.btn-action:hover {
  background-color: #3498db;
  color: white;
  border-color: #3498db;
}

.btn-icon {
  font-size: 1em;
}

.btn-text {
  font-size: 0.9em;
}
</style>
