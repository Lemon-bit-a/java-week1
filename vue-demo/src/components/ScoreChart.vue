<script setup>
import { ref, onMounted, watch } from 'vue'
import * as echarts from 'echarts'

// 父组件把成绩数组传进来，名字叫 scores
const props = defineProps(['scores', 'chartType'])

const chartRef = ref(null)
let chart = null

function render() {
  if (!chart) return
  chart.clear()
  if (props.chartType === 'pie') {
    // 饼图：没有坐标轴，data 是 {name, value} 对象数组
    chart.setOption({
      title: { text: '成绩占比' },
      tooltip: { trigger: 'item' },
      xAxis: null,
      yAxis: null,
      series: [
        {
          name: '分数',
          type: 'pie',              // TODO1：饼图的类型字符串
          radius: '60%',
          label: { formatter: '{b}: {d}%' },
          data: props.scores.map(s => ({name:s.name,value:s.score}))   // TODO2：把每个人变成 {name, value} 对象（注意括号）
        }
      ]
    })
  } else {
    // 柱状 / 折线共用：有坐标轴，data 是纯数字数组
    chart.setOption({
      title: { text: '成绩分布' },
      tooltip: {},
      xAxis: { type: 'category', data: props.scores.map(s => s.name) },
      yAxis: { type: 'value', max: 100 },
      series: [
        {
          name: '分数',
          type: props.chartType,               // TODO3：类型由父组件传进来，不写死
          smooth: true,
          data: props.scores.map(s => s.score)
        }
      ]
    })
  }
}

onMounted(() => {
  chart = echarts.init(chartRef.value)
  render()
})

// TODO4：scores 变了就重画。提示：watch 的第一个参数写箭头函数，
//        第三个参数是 { deep: true }，中间传 render 函数名（不加括号）
watch([() => props.scores, ()=>props.chartType], render, { deep: true })   // TODO4：第二个要盯的是 chartType，写法和第一个一样
</script>

<template>
  <div ref="chartRef" style="width: 600px; height: 400px"></div>
</template>
