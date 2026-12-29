<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import DashboardChart from '../components/DashboardChart.vue'

const router = useRouter()
const dept = ref('全部')
const metricCode = ref('sales_amount')
const startDate = ref('2026-11-30')
const endDate = ref('2026-12-29')
const overview = ref([])
const trend = ref([])
const share = ref([])
const ranking = ref([])
const detail = ref([])
const detailDept = ref('')
const errorMsg = ref('')

async function fetchJson(path) {
  const token = localStorage.getItem('token')
  if (!token) { router.push('/login'); return null }
  const res = await fetch('http://localhost:8080' + path, {
    headers: { Authorization:token}
  })
  const result = await res.json()
  if (result.code !== 200) { errorMsg.value = result.msg; return null }
  return result.data
}
async function loadDashboard() {
   const deptParam = dept.value === '全部' ? '' : '&dept=' + encodeURIComponent(dept.value)
  const o = await fetchJson('/api/dashboard/overview?startDate='+startDate.value+'&endDate='+endDate.value+deptParam)
  if(o)overview.value=o
  const t=await fetchJson('/api/dashboard/trend?metricCode=' + metricCode.value + '&startDate=' + startDate.value + '&endDate=' + endDate.value + deptParam)
  if(t)trend.value=t
  const s=await fetchJson('/api/dashboard/dept-share?metricCode=' + metricCode.value + '&startDate=' + startDate.value + '&endDate=' + endDate.value)
  if(s)share.value=s
  const r = await fetchJson('/api/dashboard/dept-ranking?metricCode=' + metricCode.value + '&startDate=' + startDate.value + '&endDate=' + endDate.value)
  if (r) ranking.value = r
}
async function onDeptClick(deptName){
  detailDept.value = deptName
  const d = await fetchJson('/api/dashboard/dept-detail?metricCode=' + metricCode.value + '&dept=' + encodeURIComponent(deptName))
  if(d)detail.value=d
}
onMounted(loadDashboard)

</script>
<template>
  <div class="dashboard">
    <div class="header">
      <h1>企业数据看板</h1>
      <span>当前筛选：{{ dept }}</span>
    </div>

    <p v-if="errorMsg">{{ errorMsg }}</p>
    <div class="kpi-row">
      <div class="card" v-for="m in overview" :key="m.code">
        <p class="kpi-label">{{ m.name }}</p>
        <p class="kpi-value">{{ Number(m.total).toFixed(2) }} {{ m.unit }}</p>
        <p>日均 {{ Number(m.avgValue).toFixed(2) }}</p>
      </div>
    </div>

    <div class="filter-bar">
      <select v-model="metricCode">
        <option value="sales_amount">总销售额</option>
        <option value="order_count">总订单量</option>
        <option value="yield_rate">良品率</option>
        <option value="headcount">在职人数</option>
      </select>
      <select v-model="dept">
        <option value="全部">全部部门</option>
        <option value="华东">华东</option>
        <option value="华北">华北</option>
        <option value="华南">华南</option>
        <option value="西南">西南</option>
      </select>
      <input type="date" v-model="startDate">
      <input type="date" v-model="endDate">
      <button @click="loadDashboard">查询</button>
    </div>

    <div class="chart-row">
      <div class="card">
        <DashboardChart title="趋势" type="line"
          :labels="trend.map(r => String(r.statDate).slice(0, 10))"
          :values="trend.map(r => Number(r.total))" />
      </div>
      <div class="card">
        <DashboardChart title="部门占比" type="pie"
          :labels="share.map(r => r.deptName)"
          :values="share.map(r => Number(r.total))" />
      </div>
    </div>
    <div class="chart-row">
      <div class="card">
        <DashboardChart title="部门排名（点击下钻）" type="bar"
          :labels="ranking.map(r => r.deptName)"
          :values="ranking.map(r => Number(r.total))"
          @bar-click="onDeptClick" />
      </div>
      <div class="card">
        <DashboardChart :title="detailDept + ' 最近7天'" type="line"
          :labels="detail.map(r => String(r.statDate).slice(0, 10))"
          :values="detail.map(r => Number(r.total))" />
      </div>
    </div>
  </div>
</template>

<style scoped>
.dashboard { padding: 20px; background: #f5f6f8; min-height: 100vh; }
.header { display: flex; justify-content: space-between; align-items: center; }
.kpi-row { display: grid; grid-template-columns: repeat(4, 1fr); gap: 16px; margin: 16px 0; }
.chart-row { display: grid; grid-template-columns: repeat(2, 1fr); gap: 16px; }   /* TODO4：一排几个图 */
.filter-bar { display: flex; gap: 12px; margin-bottom: 16px; }
.card { background: #fff; border-radius: 8px; padding: 16px; }
.kpi-label { color: #888; margin: 0; }
.kpi-value { font-size: 28px; font-weight: bold; margin: 8px 0 0; }
</style>
