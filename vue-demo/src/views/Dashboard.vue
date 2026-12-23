<script setup>
import { ref } from 'vue'
import ScoreChart from '../components/ScoreChart.vue'

// 示例数据（临时练法：周四项目里换成 fetch 后端接口返回的数据，布局不动）
const demoScores = ref([
  { name: '华东', score: 90 },
  { name: '华北', score: 75 },
  { name: '华南', score: 82 },
  { name: '西南', score: 68 }
])
const dept = ref('全部')
</script>

<template>
  <div class="dashboard">
    <div class="header">
      <h1>企业数据看板（布局草稿）</h1>
      <span>当前筛选：{{ dept }}</span>
    </div>

    <!-- KPI 卡片区：一排 4 个大数字 -->
    <div class="kpi-row">
      <div class="card"><p class="kpi-label">总销售额</p><p class="kpi-value">128.6 万</p></div>
      <div class="card"><p class="kpi-label">订单量</p><p class="kpi-value">3,420</p></div>
      <div class="card"><p class="kpi-label">良品率</p><p class="kpi-value">98.2%</p></div>
      <div class="card"><p class="kpi-label">在职人数</p><p class="kpi-value">186</p></div>
    </div>

    <!-- 筛选栏 -->
    <div class="filter-bar">
      <select v-model="dept">   <!-- TODO1：绑上面定义的 dept -->
        <option value="全部">全部部门</option>
        <option value="华东">华东</option>
        <option value="华北">华北</option>
        <option value="华南">华南</option>
      </select>
      <button>查询</button>
    </div>

    <!-- 图表区：一排 2 个图，复用 ScoreChart -->
    <div class="chart-row">
      <div class="card">
        <ScoreChart :scores="demoScores" chart-type="line" />   <!-- TODO2：趋势图用折线 -->
      </div>
      <div class="card">
        <ScoreChart :scores="demoScores" chart-type="pie" />   <!-- TODO3：占比图用饼图 -->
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
