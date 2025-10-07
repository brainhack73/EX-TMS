<template>
  <v-container class="d-flex justify-start">
    <v-row>
      <v-col :cols="totalcols" class="ma-0 pa-3">
        <v-row>
          <v-col cols="4" class="d-flex align-center">
            <v-label class="font-weight-bold">{{ title }}</v-label>
          </v-col>
          <v-col cols="8" class="d-flex justify-end">
            <v-switch
              color="primary"
              density="comfortable"
              variant="solo-filled"
              :v-model="isYn"
              :true-value="'Y'"
              :false-value="'N'"
              style="height: 40px"
            ></v-switch>
          </v-col>
        </v-row>
        <v-row>
          <v-col :cols="frontcols" class="d-flex align-center">
            <v-label></v-label>
          </v-col>
          <v-col :cols="backcols" class="d-flex justify-end">
            <v-card class="w-100" color="gray" variant="outlined">
              <!-- v-list의 높이를 제한하고 스크롤을 활성화 -->
              <v-list
                class="ma-0 pa-1"
                density="compact"
                :style="{
                  maxHeight: height + 'px', // px 단위 추가
                  overflowY: 'auto',
                }"
              >
                <v-list-item
                  class="ma-0 pa-1"
                  v-for="(item, i) in items"
                  :key="i"
                  :value="i"
                  :active="selectIdx === i"
                  active-class="primary--text"
                  @click="selectIdx = i"
                  min-height="10px"
                >
                  <template v-slot:prepend>
                    <v-icon>{{ item.icon }}</v-icon>
                  </template>
                  <v-list-item-title>
                    {{ item.text }}
                  </v-list-item-title>
                </v-list-item>
              </v-list>
            </v-card>
          </v-col>
        </v-row>

        <v-row class="ma-0 pa-0 mt-2">
          <v-col class="ma-0 pa-0 w-25 d-flex align-center">
            <v-label></v-label>
          </v-col>
          <v-col class="ma-0 pa-0 w-74 d-flex justify-end">
            <v-btn
              class="ma-0 mr-2"
              color="orange"
              variant="outlined"
              @click="openModal"
            >
              등록
            </v-btn>
            <v-btn
              class="ma-0"
              color="white"
              variant="outlined"
              @click="deleteSelected"
            >
              삭제
            </v-btn>
          </v-col>
        </v-row>
      </v-col>
    </v-row>

    <TimeModal :value="isModalOpen" @close="closeModal" />
  </v-container>
</template>

<script>
import FormSwitchRow from '@/components/FormSwitchRow.vue'
import TimeModal from '@/components/TimeModal.vue'

export default {
  components: {
    FormSwitchRow,
    TimeModal,
  },
  name: 'TimeControlList',

  props: {
    totalcols: {
      type: Number,
      default: 12, // 기본값은 전체 열
    },
    frontcols: {
      type: Number,
      default: 3, // 기본값은 전체 열
    },
    backcols: {
      type: Number,
      default: 9, // 기본값은 전체 열
    },
    title: {
      type: String,
      default: '',
    },
    height: {
      type: Number,
      default: 105,
    },
    isYn: {
      type: String,
      default: 'N',
    },
    items: {
      type: Array,
      default: () => [
        { text: '23:00 ~ 01:00', icon: 'mdi-clock' },
        { text: '05:00 ~ 06:00', icon: 'mdi-clock' },
        { text: '12:00 ~ 13:00', icon: 'mdi-clock' },
        { text: '15:00 ~ 18:00', icon: 'mdi-clock' },
      ],
    },
  },
  emits: ['update:isYn'], // switch 상태 변경 이벤트
  data() {
    return {
      isModalOpen: false,
      selectIdx: null,
    }
  },
  methods: {
    openModal() {
      this.isModalOpen = true
    },
    closeModal() {
      this.isModalOpen = false
    },
    deleteSelected() {
      // 선택된 항목 삭제 로직 추가
    },
  },
}
</script>

<style scoped></style>
