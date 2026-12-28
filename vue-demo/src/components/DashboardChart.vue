<script setup>
import{ref ,onMounted , watch} from 'vue'
import *  as echarts from 'echarts'
const props = defineProps(['title', 'labels', 'values', 'type'])
const emit = defineEmits(['bar-click'])
const chartRef = ref(null)
let chart = null
function render() {
  if (!chart) return
  chart.clear()
  if (props.type === 'pie') {
    chart.setOption({
      title: { text: props.title }, tooltip: { trigger: 'item' },
      xAxis: null, yAxis: null,
      series: [{ type: 'pie', radius: '60%', label: { formatter: '{b}: {d}%' },
        data: props.labels.map((name, i) => ({ name, value: props.values[i] })) }]
    })
  } else {
    chart.setOption({
      title: { text: props.title }, tooltip: {},
      xAxis: { type: 'category', data: props.labels },
      yAxis: { type: 'value' },
      series: [{ type: props.type, smooth: true, data: props.values }]
    })
  }
}
onMounted(() => {
  chart = echarts.init(chartRef.value)
  chart.on('click', params => emit('bar-click', params.name))
  render()
})
watch([() => props.labels, () => props.values, () => props.type], render, { deep: true })
</script>
<template><div ref="chartRef" style="width:100%;height:400px"></div></template>