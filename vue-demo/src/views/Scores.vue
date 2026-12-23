<script setup>
import { ref, onMounted, computed, watch } from 'vue'
import ScoreItem from '../components/ScoreItem.vue'
import ScoreChart from '../components/ScoreChart.vue'
import { useRouter } from 'vue-router'
const router = useRouter()

const scores = ref([])

const avgScore = computed(() => {
  if (scores.value.length === 0) return 0
  const total = scores.value.reduce((sum, s) => sum+s.score, 0)
  return (total / scores.value.length).toFixed(1)
})

const passCount = computed(() => {
  return scores.value.filter(s => s.score>=60).length
})

const topStudent = computed(() => {
  if (scores.value.length === 0) return null
  return scores.value.reduce((best, s) => s.score>best.score ? s:best, scores.value[0])
})

const keyword = ref('')
const editingName = ref('')    
const editingScore = ref('')   
const loading = ref(false)  
const errorMsg = ref('')     

const filteredScores = computed(() => {
  if (keyword.value === '') return scores.value
  return scores.value.filter(s => s.name.includes(keyword.value))
})

const sortDesc = ref(true)
const chartType = ref('bar')   // 当前图类型：'bar' 柱状 / 'line' 折线 / 'pie' 饼图   
const sortedScores = computed(() => {
  return [...filteredScores.value].sort((a, b) =>
    sortDesc.value ? b.score - a.score:a.score - b.score 
  )
})
watch(keyword, (newVal, oldVal) => {
  console.log(oldVal,newVal)
})

const newName = ref('')
const newScore = ref('')
let token = ''

async function addStudent() {
  const res = await fetch('http://localhost:8080/scores',{
    method :'POST',
    headers :{
      'Content-type':'application/json',Authorization: token
    },
    body: JSON.stringify({name:newName.value,score:Number(newScore.value)})
  })
  const result = await res.json()
  if(result.code == 200){
    newName.value = ''
    newScore.value = ''
    loadScores()
  }
  else{
    alert(result.msg)
  }
}
async function removeStudent(name) {
  const res = await fetch(`http://localhost:8080/scores/${name}`,{
    method:'DELETE',
    headers:{Authorization:token}
  }) 
  const result = await res.json()
  if(result.code === 200){
    loadScores()
  }
  else{
    alert(result.msg)
  }
}
function startEdit(student) {
  editingName.value = student.name    
  editingScore.value = student.score    
}

async function saveEdit() {
  const res = await fetch(`http://localhost:8080/scores/${editingName.value}`,{
    method:'PUT',
    headers:{'content-type':'application/json',Authorization:token},
    body:JSON.stringify({name:editingName.value,score:Number(editingScore.value)})
  })
  const result = await res.json()
  if(result.code ==200){
    editingName.value=''
    editingScore.value=''
    loadScores()
  }
  else{
    alert(result.msg)
  }
}

async function loadScores() {
  loading.value = true
  errorMsg.value = ''
  try {
    token = localStorage.getItem('token')
    if (!token) {
      router.push('/login')
      return
    }
    const res = await fetch('http://localhost:8080/scores', {
      headers: {Authorization: token}
    })
    const result = await res.json()
    if (result.code === 200) {
      scores.value = result.data         
    } else {
      errorMsg.value = result.msg        
    }
  } catch (e) {
    errorMsg.value = '连不上后端，请确认后端已启动（8080）'
  } finally {
    loading.value = false          
  }
}
onMounted(()=>{
  loadScores()
})
</script>

<template>
  <h1>成绩列表</h1>
  <p>平均分：{{ avgScore }} ｜ 及格人数：{{ passCount }} / {{ scores.length }} ｜ 最高分：{{ topStudent ? topStudent.name + ' ' + topStudent.score : '暂无' }}</p>
  <div>
    <button @click="chartType = 'bar'">柱状图</button>
    <button @click="chartType = 'line'">折线图</button>
    <button @click="chartType = 'pie'">饼图</button>
  </div>
  <ScoreChart :scores="sortedScores" :chart-type="chartType" />   <!-- TODO5：左边子组件收件人名字（横杠写法），右边父组件的值 -->
  <input v-model="newName" placeholder = "名字"/>
  <input v-model="newScore" placeholder = "分数"/>
  <button @click="addStudent">加一个学生</button>
  <p v-if="loading">加载中…</p>
  <p v-if="errorMsg" style="color: red">{{ errorMsg }}</p>
  <input v-model="keyword" placeholder="按名字搜索" />
  <button @click="sortDesc = !sortDesc">
    按分数排序：{{ sortDesc ? '从高到低' : '从低到高' }}
  </button>
  <div v-if="editingName">
    正在改 {{ editingName }} 的分数：
    <input v-model="editingScore" placeholder="新分数" />
    <button @click="saveEdit">保存</button>
    <button @click="editingName = ''">取消</button>
  </div>
  <ul>
    <ScoreItem v-for="(s,index) in sortedScores" :key="s.name" :student="s" @delete="removeStudent(s.name)" @edit="startEdit(s)" />
  </ul>

</template>
