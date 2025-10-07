<!-- src/components/CSButtonGroup.vue -->
<template>
  <v-card class="pa-0 ma-0" elevation="6">
    <v-card-text class="d-flex justify-left">
      <v-item-group v-model="selected">
        <v-item v-for="(item, index) in level" :key="index" :value="index">
          <template v-slot:default="{ isSelected }">
            <v-btn
              class="text-none auto-size-btn ml-1"
              :color="isSelected ? 'primary' : ''"
              variant="tonal"
              @click="handleClick(index, item)"
            >
              {{ item }}
            </v-btn>
          </template>
        </v-item>
      </v-item-group>
    </v-card-text>
  </v-card>
</template>

<script setup>
import { defineProps, toRefs } from 'vue'

const props = defineProps({
  level: {
    type: Array,
    required: true,
  },
  selected: {
    type: Number,
    required: true,
  },
  onSelect: {
    type: Function,
    required: true,
  },
})

const { level, selected, onSelect } = toRefs(props)

const handleClick = (index, item) => {
  onSelect.value(index, item)
  console.log('Selected item:', item)
  // 차후에 items값을 가져올때 사용 해야함
}
</script>
