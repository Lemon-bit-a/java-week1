<script setup>
import {ref} from 'vue'
import { useRouter } from 'vue-router'
const username = ref('')
const password = ref('')
const router = useRouter()

async function login() {
    const res = await fetch('http://localhost:8080/auth/login',{
        method: 'POST',
        headers:{'Content-Type':'application/json'},
        body: JSON.stringify({username:username.value, password:password.value})
    })
    const result = await res.json()
    if(result.code === 200){
        localStorage.setItem('token',result.data)
        router.push('/scores')
    }
    else{
        alert(result.msg)
    }
}
</script>

<template>
    <h1>登录</h1>
    <input v-model="username" placeholder="用户名"/>
    <input v-model="password" type="password"  placeholder="密码"/>
    <button @click="login">登录</button>
</template>