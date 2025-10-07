<template>
  <v-card>
    <v-card-title class="d-flex justify-space-between align-center">
      <span>주문 집계</span>
      <v-btn icon @click="$emit('close')">
        <v-icon>mdi-close</v-icon>
      </v-btn>
    </v-card-title>
    
    <v-card-text>
      <v-row>
        <v-col cols="12" md="3">
          <v-card color="primary" variant="tonal">
            <v-card-text class="text-center">
              <div class="text-h4 font-weight-bold">{{ totalOrders }}</div>
              <div class="text-subtitle-1">총 주문수</div>
            </v-card-text>
          </v-card>
        </v-col>
        
        <v-col cols="12" md="3">
          <v-card color="success" variant="tonal">
            <v-card-text class="text-center">
              <div class="text-h4 font-weight-bold">{{ completedOrders }}</div>
              <div class="text-subtitle-1">배차완료</div>
            </v-card-text>
          </v-card>
        </v-col>
        
        <v-col cols="12" md="3">
          <v-card color="warning" variant="tonal">
            <v-card-text class="text-center">
              <div class="text-h4 font-weight-bold">{{ pendingOrders }}</div>
              <div class="text-subtitle-1">배차요청</div>
            </v-card-text>
          </v-card>
        </v-col>
        
        <v-col cols="12" md="3">
          <v-card color="info" variant="tonal">
            <v-card-text class="text-center">
              <div class="text-h4 font-weight-bold">{{ completionRate }}%</div>
              <div class="text-subtitle-1">완료율</div>
            </v-card-text>
          </v-card>
        </v-col>
      </v-row>
      
      <v-divider class="my-4"></v-divider>
      
      <v-data-table
        :headers="headers"
        :items="orders"
        :loading="loading"
        class="elevation-1"
      >
        <template v-slot:item.status="{ item }">
          <v-chip
            :color="getStatusColor(item.status)"
            size="small"
          >
            {{ item.status }}
          </v-chip>
        </template>
      </v-data-table>
    </v-card-text>
  </v-card>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  orders: {
    type: Array,
    default: () => []
  },
  isVisible: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['close'])

const loading = ref(false)

const headers = [
  { title: '접수번호', key: 'ordr_no', sortable: true },
  { title: '접수일', key: 'date', sortable: true },
  { title: '화주명', key: 'client', sortable: true },
  { title: '상차지', key: 'from', sortable: true },
  { title: '하차지', key: 'to', sortable: true },
  { title: '품명', key: 'product', sortable: true },
  { title: '상태', key: 'status', sortable: true }
]

const totalOrders = computed(() => props.orders.length)

const completedOrders = computed(() => 
  props.orders.filter(order => order.status === '배차완료').length
)

const pendingOrders = computed(() => 
  props.orders.filter(order => order.status === '배차요청').length
)

const completionRate = computed(() => {
  if (totalOrders.value === 0) return 0
  return Math.round((completedOrders.value / totalOrders.value) * 100)
})

const getStatusColor = (status) => {
  switch (status) {
    case '배차완료':
      return 'success'
    case '배차요청':
      return 'warning'
    default:
      return 'grey'
  }
}
</script>