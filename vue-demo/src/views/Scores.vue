<script setup>
import { ref, onMounted, computed, watch } from 'vue'
import ScoreItem from '../components/ScoreItem.vue'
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
const editingName = ref('')    // 正在改谁，空 = 没在编辑
const editingScore = ref('')   // 编辑框里的新分数

const filteredScores = computed(() => {
  if (keyword.value === '') return scores.value
  return scores.value.filter(s => s.name.includes(keyword.value))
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
async function removeStudent(index) {
  const name =scores.value[index].name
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
  editingName.value = student.name    // 记下正在改谁
  editingScore.value = student.score     // 把当前分数填进编辑框
}

// TODO6：saveEdit。需求：
// 1. async 函数，fetch 发 PUT 到 http://localhost:8080/scores/ + editingName.value（模板字符串）
// 2. headers 带 Content-type 和 Authorization（同 addStudent）
// 3. body 是 JSON.stringify({ name: editingName.value, score: Number(editingScore.value) })
// 4. result.code === 200 时：清空 editingName 和 editingScore，调 loadScores()
// 5. 否则 alert(result.msg)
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
    token = localStorage.getItem('token')
    if(!token){
        router.push('/login')
        return
    }
  const res = await fetch('http://localhost:8080/scores',{
    headers: {Authorization: token}
  })
  const result = await res.json()
  scores.value = result.data
}
onMounted(()=>{
  loadScores()
})
</script>

<template>
  <h1>成绩列表</h1>
  <p>平均分：{{ avgScore }} ｜ 及格人数：{{ passCount }} / {{ scores.length }} ｜ 最高分：{{ topStudent ? topStudent.name + ' ' + topStudent.score : '暂无' }}</p>
  <input v-model="newName" placeholder = "名字"/>
  <input v-model="newScore" placeholder = "分数"/>
  <button @click="addStudent">加一个学生</button>
  <input v-model="keyword" placeholder="按名字搜索" />
  <div v-if="editingName">
    正在改 {{ editingName }} 的分数：
    <input v-model="editingScore" placeholder="新分数" />
    <button @click="saveEdit">保存</button>
    <button @click="editingName = ''">取消</button>
  </div>
  <ul>
    <ScoreItem v-for="(s,index) in filteredScores" :key="s.name" :student="s" @delete="removeStudent(index)" @edit="startEdit(s)" />
  </ul>

</template>
