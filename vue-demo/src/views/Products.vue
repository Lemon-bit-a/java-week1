<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const products = ref([])
const keyword = ref('')
const category = ref('')
const errorMsg = ref('')
const form = ref({ sku: '', name: '', category: '', price: '', stock: 0 })
const selected = ref(null)
const records = ref([])
const qty = ref('')
const remark = ref('')

async function loadProducts(){
    const token=localStorage.getItem('token')
    if(!token){
        router.push('/login')
        return
    }
    const params = new URLSearchParams()
    if(keyword.value)params.append('keyword',keyword.value)
    if(category.value)params.append('category',category.value)
    const res=await fetch('http://localhost:8080/api/products'+'?'+params.toString(),{
    headers:{Authorization:token}
    })
    const result=await res.json()
    if(result.code===200){
        products.value=result.data
    }
    else{
        errorMsg.value=result.msg
    } 
}

async function addProduct() {
    const token=localStorage.getItem('token')
    const body={
        sku:form.value.sku,
        name:form.value.name,
        category:form.value.category,
        price:Number(form.value.price),
        stock:Number(form.value.stock)
    }
    const res=await fetch('http://localhost:8080/api/products',{
        method:'POST',
        headers:{'Content-Type':'application/json',Authorization:token},
        body:JSON.stringify(body)
    })
    const result=await res.json()
    if(result.code===200){
        form.value.sku=''
        form.value.name=''
        loadProducts()
    }
    else{
        errorMsg.value=result.msg
    } 
}

async function loadRecords() {
    const token=localStorage.getItem('token')
    const res=await fetch('http://localhost:8080/api/products/'+selected.value.id+'/records',{
        headers:{Authorization:token}
    })
    const result=await res.json()
    if(result.code===200){
        records.value=result.data
    }
    else{
       errorMsg.value=result.msg 
    }
}
function selectProduct(p){
    selected.value=p
    loadRecords()
}
async function adjustStock(type){
    const token=localStorage.getItem('token')
    const res=await fetch('http://localhost:8080/api/products/'+selected.value.id+'/stock',{
        method:'POST',
        headers:{'Content-Type':'application/json',Authorization:token},
        body:JSON.stringify({type:type,qty:Number(qty.value),remark:remark.value})
    })
    const result=await res.json()
    if(result.code===200){
        qty.value=''
        remark.value=''
        loadProducts()
        loadRecords()
    }
    else{
        errorMsg.value=result.msg
    }
}
onMounted(loadProducts)
</script>
<template>
 <div>
  <h1>商品库存</h1>
  <p v-if="errorMsg">{{errorMsg}}</p>
  <input v-model="keyword" placeholder="关键词(名称或SKU)"/>
  <input v-model="category" placeholder="分类"/>
  <button @click="loadProducts">查询</button>
  <ul>
      <li v-for="p in products" :key="p.id">
        {{ p.sku }} - {{ p.name }} - {{ p.category }} - ¥{{ p.price }} - 库存 {{ p.stock }}
        <button @click="selectProduct(p)">流水</button>
      </li>
    </ul>
 
    <input v-model="form.sku" placeholder="SKU" />
    <input v-model="form.name" placeholder="名称" />
    <input v-model="form.category" placeholder="分类" />
    <input v-model="form.price" placeholder="价格" />
    <button @click="addProduct">新增商品</button>
 
    <div v-if="selected">
      <h2>{{ selected.name }} 的流水</h2>
      <input v-model="qty" placeholder="数量" />
      <input v-model="remark" placeholder="备注" />
      <button @click="adjustStock('IN')">入库</button>
      <button @click="adjustStock('OUT')">出库</button>
      <ul>
        <li v-for="r in records" :key="r.id">
          {{ r.type }} {{ r.qty }} - {{ r.remark }}
        </li>
      </ul>
    </div>
 </div>
</template>