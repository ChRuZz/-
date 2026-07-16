<script setup>
import { ref } from 'vue';
// 确保这里指向你 src 目录下存放数据的 data.js
// 如果 data.js 在 src 根目录，views 文件夹里的文件要跳出来一级用 ../data.js
import { J_series } from '../data.js';

// 用于绑定添加表单的数据
const form = ref({ layer1: '', layer2: '', name: '', phone: '' });

// 添加功能
const addData = () => {
  if (!form.value.name || !form.value.layer1) return alert("请至少填写部门和姓名！");
  
  // 检查是否重名
  if (J_series.value.find(item => item.name === form.value.name)) {
    return alert("该姓名已存在，请使用唯一名称！");
  }
  
  J_series.value.push({ ...form.value });
  // 清空表单
  form.value = { layer1: '', layer2: '', name: '', phone: '' };
};

// 删除功能
const removeData = (index) => {
  J_series.value.splice(index, 1);
};
</script>

<template>
  <div class="main-container">
    <h1>通讯录管理系统</h1>
    
    <div class="control-panel">
      <input v-model="form.layer1" placeholder="部门" />
      <input v-model="form.layer2" placeholder="小组" />
      <input v-model="form.name" placeholder="姓名 (唯一ID)" />
      <input v-model="form.phone" placeholder="电话" />
      <button @click="addData" class="btn-add">➕ 添加成员</button>
    </div>

    <table class="data-table">
      <thead>
        <tr>
          <th>部门</th>
          <th>小组</th>
          <th>姓名</th>
          <th>电话</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(item, index) in J_series" :key="item.name">
          <td>{{ item.layer1 }}</td>
          <td>{{ item.layer2 }}</td>
          <td>{{ item.name }}</td>
          <td>{{ item.phone }}</td>
          <td>
            <button @click="removeData(index)" class="btn-del">🗑️ 删除</button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<style scoped>
.main-container { 
  padding: 40px; 
  font-family: 'Segoe UI', sans-serif;
  min-height: 100vh;
}

.control-panel { 
  display: flex; gap: 10px; margin-bottom: 30px; 
  padding: 20px; background: rgba(255, 255, 255, 0.9); 
  border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1);
}

input { padding: 10px; border: 1px solid #ddd; border-radius: 4px; flex: 1; }

.data-table { 
  width: 100%; border-collapse: collapse; 
  background: rgba(255, 255, 255, 0.9); border-radius: 8px; overflow: hidden;
}

th, td { padding: 15px; border-bottom: 1px solid #eee; text-align: left; }
th { background: #333; color: white; }

.btn-add { background: #27ae60; color: white; border: none; padding: 10px 20px; border-radius: 4px; cursor: pointer; }
.btn-del { background: #c0392b; color: white; border: none; padding: 8px 15px; border-radius: 4px; cursor: pointer; }

.btn-add:hover { background: #2ecc71; }
.btn-del:hover { background: #e74c3c; }
</style>