<template>
  <v-card flat class="ma-5 pa-0">
    <template v-slot:text>
      <v-text-field
        v-model="search"
        label="Search"
        prepend-inner-icon="mdi-magnify"
        variant="outlined"
        hide-details
        single-line
      ></v-text-field>
    </template>

    <v-data-table
      :headers="headers"
      :items="list"
      :search="search"
      hover
      :loading="loading"
    >
      <template v-slot:item="{ index, item }">
        <tr @click="rowClick(item)">
          <td>{{ index + 1 }}</td>
          <td>{{ item.prgCd }}</td>
          <td>{{ item.prgNm }}</td>
          <!-- <td>{{ item.prgUrl }}</td> -->
          <td>
            <v-chip :color="item.isUse === 'Y' ? 'primary' : 'error'">
              {{ item.isUse }}
            </v-chip>
          </td>
          <td>{{ item.remark }}</td>
        </tr>
      </template>
    </v-data-table>
  </v-card>
  <v-dialog v-model="dialog" max-width="500">
    <v-card>
      <v-card-title class="headline">업데이트</v-card-title>
      <v-card-text
        >이미 프로그램 코드가 있습니다.<br />
        해당 데이터를 업데이트 하시겠습니까?</v-card-text
      >
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="green darken-1" text @click="confirmUpdate">확인</v-btn>
        <v-btn color="red darken-1" text @click="dialog = false">취소</v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
  <v-dialog v-model="confirmDelete" max-width="500">
    <v-card>
      <v-card-title class="headline">삭제 확인</v-card-title>
      <v-card-text>삭제하시겠습니까?</v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="green darken-1" text @click="deleteItem">확인</v-btn>
        <v-btn color="red darken-1" text @click="confirmDelete = false"
          >취소</v-btn
        >
      </v-card-actions>
    </v-card>
  </v-dialog>
  <v-dialog v-model="confirmSave" max-width="500">
    <v-card>
      <v-card-title class="headline">저장 확인</v-card-title>
      <v-card-text>[{{ menuName }}] 메뉴 추가하시겠습니까?</v-card-text>
      <v-card-actions>
        <v-spacer></v-spacer>
        <v-btn color="green darken-1" text @click="confirmRowClick">확인</v-btn>
        <v-btn color="red darken-1" text @click="confirmSave = false"
          >취소</v-btn
        >
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>

<script setup>
const api = inject('$api')
import { ref } from 'vue'
import { defineEmits } from 'vue'
import { useToastStore } from '@/stores/useToastStore'
const useToast = useToastStore()
// emit 함수를 정의합니다.
const emit = defineEmits(['data-selected'])
const confirmSave = ref(false)
const selectedItem = ref(null)
const menuName = ref('')

// props 정의
const props = defineProps({
  menuList: {
    type: Array,
    required: true,
  },
})

const rowClick = (item) => {
  confirmSave.value = true
  selectedItem.value = item
  menuName.value = item.prgNm
}

const confirmRowClick = () => {
  console.log('Row clicked:', selectedItem.value)
  emit('data-selected', selectedItem.value)
  confirmSave.value = false
}

const list = ref([])

const search = ref('')
const dialog = ref(false)
const loading = ref(false)
const confirmDelete = ref(false)

const fetchList = async () => {
  try {
    loading.value = true
    const response = await api.post('/prg/list', {})
    console.log('API Response:', response)

    if (response.status === 'OK') {
      const data = Array.isArray(response.data) ? response.data : []
      console.log('Original Data:', data)

      list.value = data
      console.log('List:', list.value)
    } else {
      useToast.error(response.message)
    }
  } catch (err) {
    console.error('API Error:', err)
  } finally {
    loading.value = false
  }
}
fetchList()

const headers = [
  {
    title: 'No',
    align: 'center',
    key: 'No',
    sortable: true,
  },
  {
    title: '프로그램 코드',
    align: 'left',
    key: 'prgCd',
    sortable: true,
  },
  {
    title: '프로그램 명',
    align: 'left',
    key: 'prgNm',
    sortable: true,
  },
  //   {
  //     title: 'URL',
  //     align: 'left',
  //     key: 'prgUrl',
  //     sortable: true,
  //   },
  {
    title: '사용여부',
    align: 'center',
    key: 'isUse',
    sortable: false,
  },
  {
    title: '비고',
    align: 'center',
    key: 'remark',
    sortable: false,
  },
]
</script>
