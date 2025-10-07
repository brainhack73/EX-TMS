<template>
  <div class="card">
    <div class="card-header">
      <h2 class="card-title"><i class="fas fa-users-cog"></i> 업체 직원 관리</h2>
      <button class="btn" @click="reloadData"><i class="fas fa-sync-alt"></i></button>
    </div>
    <div class="card-content">
      <!-- Filter Bar -->
      <div class="filter-bar">
        <input type="text" v-model="search.username" placeholder="사용자명" />
        <select v-model="search.status">
          <option value="">상태 (전체)</option>
          <option value="Active">Active</option>
          <option value="Inactive">Inactive</option>
        </select>
        <button class="btn" @click="applyFilters">조회</button>
      </div>

      <!-- Table -->
      <div class="table-container">
        <table>
          <thead>
            <tr>
              <th>번호</th>
              <th>사용자명</th>
              <th>이메일</th>
              <th>휴대폰번호</th>
              <th>등록일</th>
              <th>최근로그인일</th>
              <th>상태</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="(user, index) in filteredUsers" :key="user.id">
              <td>{{ index + 1 }}</td>
              <td><a href="#" @click.prevent="viewUser(user)">{{ user.username }}</a></td>
              <td>{{ user.email }}</td>
              <td>{{ user.phone }}</td>
              <td>{{ user.registeredDate }}</td>
              <td>{{ user.lastLogin }}</td>
              <td><span :class="`status-badge ${user.status.toLowerCase()}`">{{ user.status }}</span></td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue';

const search = ref({
  username: '',
  status: ''
});

// Mock data based on the screenshot
const allUsers = ref([
  { id: 1, username: '안선현', email: 'bluetree8500@gmail.com', phone: '01071140324', registeredDate: '2023-08-07', lastLogin: '2025-08-07T01:34:19.570+00:00', status: 'Active' },
  { id: 2, username: 'shhan', email: 'dearhan23@gmail.com', phone: '01074507870', registeredDate: '2023-08-08', lastLogin: '2025-08-04T00:23:13.158+00:00', status: 'Active' },
  { id: 3, username: '이현선', email: 'darktree86@gmail.com', phone: '01092698475', registeredDate: '2023-08-09', lastLogin: '2025-08-13T17:06:04.362+00:00', status: 'Active' },
  { id: 4, username: 'admin', email: 'admin@gmail.net', phone: '01012345678', registeredDate: '2023-08-10', lastLogin: '2025-08-13T17:06:04.362+00:00', status: 'Active' },
  { id: 5, username: '홍길동', email: 'webplan@naver.com', phone: '01000000000', registeredDate: '2023-08-11', lastLogin: '2025-08-13T17:06:04.362+00:00', status: 'Inactive' },
]);

const filteredUsers = ref([...allUsers.value]);

const applyFilters = () => {
  filteredUsers.value = allUsers.value.filter(user => {
    const matchUsername = !search.value.username || user.username.toLowerCase().includes(search.value.username.toLowerCase());
    const matchStatus = !search.value.status || user.status === search.value.status;
    return matchUsername && matchStatus;
  });
};

const reloadData = () => {
  search.value.username = '';
  search.value.status = '';
  filteredUsers.value = [...allUsers.value];
  console.log('Data reloaded');
};

const viewUser = (user) => {
  console.log('Viewing user:', user);
  // Here you can implement logic to show user details, e.g., in a modal or a separate page.
};

</script>

<style scoped>
.card-title {
  display: flex;
  align-items: center;
  gap: 10px;
}

.card-title i {
  color: var(--slp-primary);
}

.table-container {
  width: 100%;
  overflow-x: auto; /* For smaller screens */
}

.filter-bar {
  display: flex;
  gap: var(--slp-spacing-md);
  align-items: center;
  margin-bottom: var(--slp-spacing-lg);
  padding: var(--slp-spacing-md);
  background-color: #f8f9fa;
  border: 1px solid #e0e0e0;
  border-radius: var(--slp-border-radius);
}

.btn i {
  margin-right: 5px;
}

table a {
  color: var(--slp-primary);
  text-decoration: underline;
  cursor: pointer;
}

.status-badge {
  padding: 4px 12px;
  border-radius: 12px;
  color: white;
  font-size: 0.9em;
  text-align: center;
}

.status-badge.active {
  background-color: #28a745; /* Green for Active */
}

.status-badge.inactive {
  background-color: #6c757d; /* Gray for Inactive */
}
</style>
