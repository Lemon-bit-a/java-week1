<script setup>
    defineProps({student:Object})
    const emit = defineEmits(['delete'])
// TODO1：声明接收一个叫 student 的 prop
// TODO2：声明能发出 delete 事件
</script>

<template>
  <li>
    {{ student.name }} - {{ student.score }}
    <button @click="emit('delete')">删除</button>
  </li>
</template>