<template>
  <div class="sidebar-container">
    <div class="sidebar-content">
      <div class="menu-section">
        <h3>메인 메뉴</h3>
        <ul class="menu-list">
          <li class="menu-item" :class="{ active: activeMenu === 'dashboard' }">
            <a href="#" @click.prevent="setActiveMenu('dashboard')">
              <span class="menu-icon">📊</span>
              <span class="menu-text">대시보드</span>
            </a>
          </li>
          <li class="menu-item" :class="{ active: activeMenu === 'orders' }">
            <a href="#" @click.prevent="setActiveMenu('orders')">
              <span class="menu-icon">📋</span>
              <span class="menu-text">주문관리</span>
            </a>
          </li>
          <li class="menu-item" :class="{ active: activeMenu === 'dispatch' }">
            <a href="#" @click.prevent="setActiveMenu('dispatch')">
              <span class="menu-icon">🚛</span>
              <span class="menu-text">배차관리</span>
            </a>
          </li>
          <li class="menu-item" :class="{ active: activeMenu === 'vehicles' }">
            <a href="#" @click.prevent="setActiveMenu('vehicles')">
              <span class="menu-icon">🚗</span>
              <span class="menu-text">차량관리</span>
            </a>
          </li>
          <li class="menu-item" :class="{ active: activeMenu === 'carriers' }">
            <a href="#" @click.prevent="setActiveMenu('carriers')">
              <span class="menu-icon">🏢</span>
              <span class="menu-text">운송사관리</span>
            </a>
          </li>
          <li class="menu-item" :class="{ active: activeMenu === 'clients' }">
            <a href="#" @click.prevent="setActiveMenu('clients')">
              <span class="menu-icon">👥</span>
              <span class="menu-text">거래처관리</span>
            </a>
          </li>
          <li class="menu-item" :class="{ active: activeMenu === 'emergency' }">
            <a href="#" @click.prevent="setActiveMenu('emergency')">
              <span class="menu-icon">🚨</span>
              <span class="menu-text">비상상황관리</span>
            </a>
          </li>
          <li class="menu-item" :class="{ active: activeMenu === 'statistics' }">
            <a href="#" @click.prevent="setActiveMenu('statistics')">
              <span class="menu-icon">📈</span>
              <span class="menu-text">운송통계</span>
            </a>
          </li>
        </ul>
      </div>
      
      <div class="menu-section">
        <h3>시스템 관리</h3>
        <ul class="menu-list">
          <li class="menu-item" :class="{ active: activeMenu === 'settings' }">
            <a href="#" @click.prevent="setActiveMenu('settings')">
              <span class="menu-icon">⚙️</span>
              <span class="menu-text">시스템설정</span>
            </a>
          </li>
          <li class="menu-item" :class="{ active: activeMenu === 'users' }">
            <a href="#" @click.prevent="setActiveMenu('users')">
              <span class="menu-icon">👤</span>
              <span class="menu-text">사용자관리</span>
            </a>
          </li>
        </ul>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const activeMenu = ref('dashboard')

const setActiveMenu = (menu) => {
  activeMenu.value = menu
  // 실제 구현에서는 라우터를 사용하여 페이지 이동
  console.log('Selected menu:', menu)
}
</script>

<style scoped>
.sidebar-container {
  width: 250px;
  background-color: #34495e;
  color: white;
  height: 100vh;
  overflow-y: auto;
}

.sidebar-content {
  padding: 20px 0;
}

.menu-section {
  margin-bottom: 30px;
}

.menu-section h3 {
  color: #bdc3c7;
  font-size: 0.9em;
  text-transform: uppercase;
  margin: 0 0 15px 20px;
  letter-spacing: 1px;
}

.menu-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.menu-item {
  margin: 0;
}

.menu-item a {
  display: flex;
  align-items: center;
  padding: 12px 20px;
  color: #ecf0f1;
  text-decoration: none;
  transition: all 0.3s ease;
  border-left: 3px solid transparent;
}

.menu-item a:hover {
  background-color: #3498db;
  color: white;
}

.menu-item.active a {
  background-color: #3498db;
  color: white;
  border-left-color: #2980b9;
}

.menu-icon {
  font-size: 1.2em;
  margin-right: 12px;
  width: 20px;
  text-align: center;
}

.menu-text {
  font-size: 0.9em;
  font-weight: 500;
}
</style>