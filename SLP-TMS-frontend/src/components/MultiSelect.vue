<template>
  <v-select
    v-model="selected"
    :items="items"
    :item-title="(item) => item.label"
    :item-value="(item) => item.value"
    color="primary"
    variant="solo-filled"
    density="comfortable"
    :label="label"
    multiple
    @change="emitSelected"
  >
    <template v-slot:prepend-item>
      <v-list-item title="전체" @click="toggle">
        <template v-slot:prepend>
          <v-checkbox-btn
            :color="Unit ? 'primary' : undefined"
            :indeterminate="Unit && !All"
            :model-value="All"
          ></v-checkbox-btn>
        </template>
      </v-list-item>

      <v-divider class="mt-2"></v-divider>
    </template>
  </v-select>
</template>

<script setup>
import { computed, shallowRef, ref, watch } from 'vue'

const props = defineProps(['items', 'label', 'selectAll', 'value'])
const emit = defineEmits(['update:selected'])

const selected = ref(props.value)

const All = computed(() => {
  return selected.value.length === props.items.length
})
const Unit = computed(() => {
  return selected.value.length > 0
})

function toggle() {
  console.log(All.value)
  if (All.value) {
    selected.value = []
  } else {
    selected.value = props.items.map((item) => item.value).slice()
  }
}

// 선택된 값을 부모에게 전달하는 함수
function emitSelected() {
  emit('update:selected', selected.value)
}

// 선택된 값이 변경될 때마다 부모에게 전달
watch(selected, emitSelected)
</script>
