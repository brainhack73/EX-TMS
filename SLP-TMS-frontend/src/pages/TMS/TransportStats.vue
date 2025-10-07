<template>
  <v-container fluid>
    <v-row>
      <v-col cols="12">
        <v-card>
          <v-card-title class="d-flex justify-space-between align-center">
            <span>운송통계</span>
            <div>
              <v-btn color="primary" @click="exportStats">
                <v-icon left>mdi-download</v-icon>
                엑셀 다운로드
              </v-btn>
            </div>
          </v-card-title>
          
          <v-card-text>
            <!-- Search Filters -->
            <v-row class="mb-4">
              <v-col cols="12" md="3">
                <v-text-field
                  v-model="search.startDate"
                  type="date"
                  label="시작일"
                  variant="outlined"
                  density="compact"
                ></v-text-field>
              </v-col>
              <v-col cols="12" md="3">
                <v-text-field
                  v-model="search.endDate"
                  type="date"
                  label="종료일"
                  variant="outlined"
                  density="compact"
                ></v-text-field>
              </v-col>
              <v-col cols="12" md="3">
                <v-btn color="primary" @click="performSearch">
                  <v-icon left>mdi-magnify</v-icon>
                  검색
                </v-btn>
              </v-col>
            </v-row>

            <!-- Summary Cards -->
            <v-row class="mb-6">
              <v-col cols="12" md="3">
                <v-card color="primary" dark>
                  <v-card-text>
                    <div class="text-h4">{{ summary.total_orders || 0 }}</div>
                    <div>총 주문수</div>
                  </v-card-text>
                </v-card>
              </v-col>
              <v-col cols="12" md="3">
                <v-card color="success" dark>
                  <v-card-text>
                    <div class="text-h4">{{ summary.total_dispatches || 0 }}</div>
                    <div>총 배차수</div>
                  </v-card-text>
                </v-card>
              </v-col>
              <v-col cols="12" md="3">
                <v-card color="info" dark>
                  <v-card-text>
                    <div class="text-h4">{{ summary.total_vehicles || 0 }}</div>
                    <div>운행 차량수</div>
                  </v-card-text>
                </v-card>
              </v-col>
              <v-col cols="12" md="3">
                <v-card color="warning" dark>
                  <v-card-text>
                    <div class="text-h4">{{ formatCurrency(summary.total_fee) }}</div>
                    <div>총 운송료</div>
                  </v-card-text>
                </v-card>
              </v-col>
            </v-row>

            <!-- Tabs -->
            <v-tabs v-model="activeTab" class="mb-4">
              <v-tab value="client">화주별 통계</v-tab>
              <v-tab value="route">노선별 통계</v-tab>
              <v-tab value="driver">기사별 통계</v-tab>
            </v-tabs>

            <v-tabs-window v-model="activeTab">
              <!-- Client Stats -->
              <v-tabs-window-item value="client">
                <v-data-table
                  :headers="clientHeaders"
                  :items="clientStats"
                  :loading="loading"
                  class="elevation-1"
                >
                  <template v-slot:item.total_fee="{ item }">
                    {{ formatCurrency(item.total_fee) }}
                  </template>
                </v-data-table>
              </v-tabs-window-item>

              <!-- Route Stats -->
              <v-tabs-window-item value="route">
                <v-data-table
                  :headers="routeHeaders"
                  :items="routeStats"
                  :loading="loading"
                  class="elevation-1"
                >
                  <template v-slot:item.total_fee="{ item }">
                    {{ formatCurrency(item.total_fee) }}
                  </template>
                </v-data-table>
              </v-tabs-window-item>

              <!-- Driver Stats -->
              <v-tabs-window-item value="driver">
                <v-data-table
                  :headers="driverHeaders"
                  :items="driverStats"
                  :loading="loading"
                  class="elevation-1"
                >
                  <template v-slot:item.total_fee="{ item }">
                    {{ formatCurrency(item.total_fee) }}
                  </template>
                </v-data-table>
              </v-tabs-window-item>
            </v-tabs-window>
          </v-card-text>
        </v-card>
      </v-col>
    </v-row>
  </v-container>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as XLSX from 'xlsx'

const loading = ref(false)
const activeTab = ref('client')

const search = ref({
  startDate: '',
  endDate: ''
})

const summary = ref({})
const clientStats = ref([])
const routeStats = ref([])
const driverStats = ref([])

const clientHeaders = [
  { title: '화주명', key: 'client_name', sortable: true },
  { title: '주문수', key: 'order_count', sortable: true },
  { title: '배차수', key: 'dispatch_count', sortable: true },
  { title: '총 운송료', key: 'total_fee', sortable: true }
]

const routeHeaders = [
  { title: '상차지', key: 'from_addr', sortable: true },
  { title: '하차지', key: 'to_addr', sortable: true },
  { title: '주문수', key: 'order_count', sortable: true },
  { title: '배차수', key: 'dispatch_count', sortable: true },
  { title: '총 운송료', key: 'total_fee', sortable: true }
]

const driverHeaders = [
  { title: '기사명', key: 'driver_name', sortable: true },
  { title: '전화번호', key: 'driver_phone', sortable: true },
  { title: '배차수', key: 'dispatch_count', sortable: true },
  { title: '총 운송료', key: 'total_fee', sortable: true }
]

const performSearch = async () => {
  try {
    loading.value = true
    const query = new URLSearchParams({
      startDate: search.value.startDate || '',
      endDate: search.value.endDate || ''
    })

    // Summary
    const summaryRes = await fetch(`${location.origin.replace(':5173', ':9090')}/tms/stats/summary?${query.toString()}`)
    const summaryJson = await summaryRes.json()
    summary.value = summaryJson?.data || {}

    // Client Stats
    const clientRes = await fetch(`${location.origin.replace(':5173', ':9090')}/tms/stats/by-client?${query.toString()}`)
    const clientJson = await clientRes.json()
    clientStats.value = clientJson?.data || []

    // Route Stats
    const routeRes = await fetch(`${location.origin.replace(':5173', ':9090')}/tms/stats/by-route?${query.toString()}`)
    const routeJson = await routeRes.json()
    routeStats.value = routeJson?.data || []

    // Driver Stats
    const driverRes = await fetch(`${location.origin.replace(':5173', ':9090')}/tms/stats/by-driver?${query.toString()}`)
    const driverJson = await driverRes.json()
    driverStats.value = driverJson?.data || []

  } catch (e) {
    console.error('Error fetching stats:', e)
  } finally {
    loading.value = false
  }
}

const formatCurrency = (value) => {
  if (!value) return '0원'
  return new Intl.NumberFormat('ko-KR').format(value) + '원'
}

const exportStats = () => {
  const allData = {
    summary: summary.value,
    clientStats: clientStats.value,
    routeStats: routeStats.value,
    driverStats: driverStats.value
  }
  
  const ws = XLSX.utils.json_to_sheet([allData])
  const wb = XLSX.utils.book_new()
  XLSX.utils.book_append_sheet(wb, ws, '운송통계')
  XLSX.writeFile(wb, '운송통계.xlsx')
}

onMounted(async () => {
  await performSearch()
})
</script>



