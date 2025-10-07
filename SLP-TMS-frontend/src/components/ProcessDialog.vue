<template>
  <v-dialog
    class="d-flex justify-center"
    v-model="loading"
    persistent
    :max-width="type === 'linear' ? 400 : 60"
  >
    <template v-if="type === 'linear'">
      <v-card width="400px" class="d-flex justify-center pa-0 ma-0">
        <v-card-title class="justify-center align-center">
          <!-- align-center 추가 -->
          <v-progress-linear
            v-if="type === 'linear'"
            indeterminate
            color="green"
            height="8"
          ></v-progress-linear>
        </v-card-title>
      </v-card>
    </template>
    <template v-if="type === 'circular'">
      <v-row
        width="40px"
        justify="center"
        class="pa-0 ma-0 bg-black"
        align="center"
      >
        <v-progress-circular
          indeterminate
          color="green"
          size="60"
        ></v-progress-circular>
      </v-row>
    </template>
  </v-dialog>
</template>

<script setup>
const props = defineProps({
  loading: {
    type: Boolean,
    default: false,
  },
  type: {
    type: String,
    default: 'linear',
  },
})
let loading = computed(() => props.loading) // props.loading을 반영하도록 수정
</script>
