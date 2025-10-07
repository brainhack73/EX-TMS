<template>
  <div class="header-container">
    <div class="header-content">
      <div class="logo-section">
        <h1>SLP TMS</h1>
        <span class="system-name">운송관리시스템</span>
      </div>
      
      <div class="user-section">
        <div class="user-info">
          <span class="user-name">{{ userInfo.name || '관리자' }}</span>
          <span class="user-role">{{ userInfo.role || '시스템관리자' }}</span>
        </div>
        <div class="user-actions">
          <button class="btn-icon" title="알림">
            <span class="notification-badge">3</span>
            🔔
          </button>
          <button class="btn-icon" title="설정">⚙️</button>
          <button class="btn-icon" title="로그아웃">🚪</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const userInfo = ref({
  name: '김관리',
  role: '시스템관리자'
})
</script>

<style scoped>
.header-container {
  background-color: #2c3e50;
  color: white;
  padding: 0 20px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 60px;
}

.logo-section {
  display: flex;
  align-items: center;
  gap: 15px;
}

.logo-section h1 {
  margin: 0;
  font-size: 1.5em;
  font-weight: bold;
}

.system-name {
  font-size: 0.9em;
  opacity: 0.8;
}

.user-section {
  display: flex;
  align-items: center;
  gap: 20px;
}

.user-info {
  display: flex;
  flex-direction: column;
  align-items: flex-end;
}

.user-name {
  font-weight: bold;
  font-size: 0.9em;
}

.user-role {
  font-size: 0.8em;
  opacity: 0.8;
}

.user-actions {
  display: flex;
  gap: 10px;
}

.btn-icon {
  background: none;
  border: none;
  color: white;
  font-size: 1.2em;
  cursor: pointer;
  padding: 8px;
  border-radius: 4px;
  position: relative;
  transition: background-color 0.2s;
}

.btn-icon:hover {
  background-color: rgba(255,255,255,0.1);
}

.notification-badge {
  position: absolute;
  top: 2px;
  right: 2px;
  background-color: #e74c3c;
  color: white;
  border-radius: 50%;
  width: 18px;
  height: 18px;
  font-size: 0.7em;
  display: flex;
  align-items: center;
  justify-content: center;
}
</style>