<script setup>
import{ref, onMounted} from 'vue'
import { useRouter } from 'vue-router';

const router = useRouter()
const metrics = ref([])
const category = ref('')
const keyword = ref('')
const errorMsg = ref('')
const form = ref({ code: '', name: '', unit: '', category: '', enabled:1 , sortOrder: 9})

async function loadMetrics() {
    const token = localStorage.getItem('token')
    if(!token){
        router.push("/login")
        return
    }
    const params = new URLSearchParams()
    if(category.value) params.append('category',category.value)
    if(keyword.value) params.append('keyword',keyword.value)
    const res = await fetch('http://localhost:8080/api/metrics'+'?'+params.toString(),{
        headers:{ Authorization: token}
    })
    const result = await res.json()
    if(result.code === 200){
        metrics.value = result.data
    }
    else{
        errorMsg.value = result.msg
    }
}
async function addMetric() {
  const token = localStorage.getItem('token')
  const res = await fetch('http://localhost:8080/api/metrics', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
      Authorization: token
    },
    body: JSON.stringify(form.value)
  })
  const result = await res.json()
  if (result.code === 200) {
    form.value.code = ''
    form.value.name = ''
    loadMetrics()
  } else {
    errorMsg.value = result.msg
  }
}
async function removeMetric(id) {
  const token = localStorage.getItem('token')
  const res = await fetch('http://localhost:8080/api/metrics/' + id, {
    method: 'DELETE',
    headers: { Authorization: token }
  })
  const result = await res.json()
  if (result.code === 200) {
    loadMetrics()
  } else {
    errorMsg.value = result.msg
  }
}
onMounted(loadMetrics)
</script>
<template>
  <div>
    <h1>指标配置</h1>
    <p v-if="errorMsg">{{ errorMsg }}</p>

    <select v-model="category">
      <option value="">全部</option>
      <option value="经营">经营</option>
      <option value="生产">生产</option>
      <option value="人力">人力</option>
    </select>
    <input v-model="keyword" placeholder="关键词" />
    <button @click="loadMetrics">查询</button>

    <ul>
      <li v-for="m in metrics" :key="m.id">
        {{ m.code }} - {{ m.name }} - {{ m.unit }} - {{ m.category }} - {{ m.sortOrder }}
        <button @click="removeMetric(m.id)">删除</button>
      </li>
    </ul>

    <input v-model="form.code" placeholder="code" />
    <input v-model="form.name" placeholder="名称" />
    <input v-model="form.unit" placeholder="单位" />
    <input v-model="form.category" placeholder="分类" />
    <button @click="addMetric">新增</button>
  </div>
</template>