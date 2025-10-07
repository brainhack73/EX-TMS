<template>
  <v-container fluid>
    <v-row>
      <v-col cols="12">
        <v-card>
          <v-card-title class="d-flex justify-space-between align-center">
            대시보드
            <v-menu
              ref="menu"
              v-model="menu"
              :close-on-content-click="false"
              transition="scale-transition"
              offset-y
            >
              <template v-slot:activator="{ on, attrs }">
                <v-text-field
                  v-model="selectedDate"
                  label="날짜 선택"
                  prepend-icon="mdi-calendar"
                  readonly
                  v-bind="attrs"
                  dense
                  hide-details
                  class="shrink"
                ></v-text-field>
              </template>
              <v-date-picker
                v-model="selectedDate"
                @input="menu = false"
              ></v-date-picker>
            </v-menu>
          </v-card-title>
        </v-card>
      </v-col>
    </v-row>

    <v-row>
      <v-col cols="12" sm="4">
        <v-card>
          <v-card-text>
            <div class="text-h6 grey--text">일일 방문자</div>
            <div class="text-h4 mt-2">2,543</div>
            <v-chip small color="success" class="mt-2">
              <v-icon left small>mdi-arrow-up</v-icon>
              12.5%
            </v-chip>
          </v-card-text>
        </v-card>
      </v-col>

      <v-col cols="12" sm="4">
        <v-card>
          <v-card-text>
            <div class="text-h6 grey--text">매출액</div>
            <div class="text-h4 mt-2">₩4,123,000</div>
            <v-chip small color="success" class="mt-2">
              <v-icon left small>mdi-arrow-up</v-icon>
              8.3%
            </v-chip>
          </v-card-text>
        </v-card>
      </v-col>

      <v-col cols="12" sm="4">
        <v-card>
          <v-card-text>
            <div class="text-h6 grey--text">신규 회원</div>
            <div class="text-h4 mt-2">127</div>
            <v-chip small color="error" class="mt-2">
              <v-icon left small>mdi-arrow-down</v-icon>
              2.1%
            </v-chip>
          </v-card-text>
        </v-card>
      </v-col>
    </v-row>

    <v-row>
      <v-col cols="12">
        <v-card>
          <v-card-title>월별 매출 추이</v-card-title>
          <v-card-text>
            <v-sheet height="400">
              <canvas ref="salesChart"></canvas>
            </v-sheet>
          </v-card-text>
        </v-card>
      </v-col>
    </v-row>
  </v-container>
</template>

<script>
import Chart from 'chart.js/auto'

export default {
  name: 'DashBoard',
  data() {
    return {
      selectedDate: new Date().toISOString().substr(0, 10),
      menu: false,
      chart: null,
    }
  },
  mounted() {
    this.initChart()
  },
  methods: {
    initChart() {
      const ctx = this.$refs.salesChart.getContext('2d')
      this.chart = new Chart(ctx, {
        type: 'line',
        data: {
          labels: ['1월', '2월', '3월', '4월', '5월', '6월'],
          datasets: [
            {
              label: '월별 매출',
              data: [1200, 1900, 3000, 5000, 4000, 3000],
              borderColor: this.$vuetify.theme.themes.light.primary,
              tension: 0.1,
            },
          ],
        },
        options: {
          responsive: true,
          maintainAspectRatio: false,
          plugins: {
            legend: {
              position: 'top',
            },
          },
        },
      })
    },
  },
}
</script>
