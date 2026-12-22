<script setup>
import { ref, onMounted, watch } from 'vue'
import * as echarts from 'echarts'

// 父组件把成绩数组传进来，名字叫 scores
const props = defineProps(['scores'])

const chartRef = ref(null)
let chart = null

function render() {
  if (!chart) return
  chart.setOption({
    title: { text: '成绩分布' },
    tooltip: {},
    xAxis: { type: 'category', data:props.scores.map(s=>s.name)},   // TODO1：横轴是每个人的名字
    yAxis: { type: 'value', max: 100 },
    series: [
      {
        name: '分数',
        type: 'bar',                            // TODO2：柱状图的类型字符串
        data: props.scores.map(s=>s.score)                            // TODO3：每根柱子的高度
      }
    ]
  })
}

onMounted(() => {
  chart = echarts.init(chartRef.value)
  render()
})

// TODO4：scores 变了就重画。提示：watch 的第一个参数写箭头函数，
//        第三个参数是 { deep: true }，中间传 render 函数名（不加括号）
watch(()=>props.scores, render, { deep: true })
</script>

<template>
  <div ref="chartRef" style="width: 600px; height: 400px"></div>
</template>
