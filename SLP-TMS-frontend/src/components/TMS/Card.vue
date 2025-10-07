<template>
  <div class="card-container">
    <div class="card-header" v-if="title">
      <h3 class="card-title">{{ title }}</h3>
      <button class="card-action" v-if="actionText" @click="$emit('action')">{{ actionText }}</button>
    </div>
    <div class="card-content">
      <slot></slot>
    </div>
  </div>
</template>

<script setup>
defineProps({
  title: String,
  actionText: String
});

defineEmits(['action']);
</script>

<style scoped>
.card-container {
  background-color: white;
  padding: 20px;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 1px 3px rgba(0,0,0,0.1);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

.card-title {
  color: #333;
  font-size: 1.1em;
  font-weight: 600;
  margin: 0;
}

.card-action {
  background: none;
  border: none;
  color: #007bff;
  cursor: pointer;
  font-size: 0.9em;
  text-decoration: underline;
  padding: 4px 8px;
  border-radius: 4px;
  transition: background-color 0.2s;
}

.card-action:hover {
  background-color: #f8f9fa;
}

.card-content {
  color: #666;
  line-height: 1.6;
}
</style>