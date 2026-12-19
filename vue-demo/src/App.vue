<script setup>
import { ref, onMounted } from 'vue'
import ScoreItem from './components/ScoreItem.vue'

const scores = ref([])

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
async function loadScores() {
  const loginRes = await fetch('http://localhost:8080/auth/login',{
    method: 'POST',
    headers: {'Content-Type': 'application/json' },
    body:JSON.stringify({username : 'test1219' , password :'123456'})
  })
  const loginData = await loginRes.json()
  token = loginData.data
  const res = await fetch('http://localhost:8080/scores',{
    headers:{Authorization: token}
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
  <input v-model="newName" placeholder = "名字"/>
  <input v-model="newScore" placeholder = "分数"/>
  <button @click="addStudent">加一个学生</button>
  <ul>
    <ScoreItem v-for="(s,index) in scores" :key="s.name" :student="s" @delete="removeStudent(index)" />
  </ul>

</template>
