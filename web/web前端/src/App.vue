<template>
  <div class="app-container">
    <header class="header">
      <h1>校园通讯录管理系统</h1>
      <p>便携查询 · 高效沟通</p>
    </header>

    <div class="add-panel">
      <input v-model="form.name" placeholder="姓名" />
      <input v-model="form.department" placeholder="学院" />
      <input v-model="form.position" placeholder="职位" />
      <input v-model="form.phone" placeholder="电话" />
      <button @click="addData" class="btn-add">➕ 新增成员</button>
    </div>

    <nav class="dept-nav">
      <button v-for="dept in departments" :key="dept" @click="selectedDept = dept" :class="{ active: selectedDept === dept }">
        {{ dept }}
      </button>
      <button @click="selectedDept = null" :class="{ active: !selectedDept }">全部</button>
    </nav>

    <div class="main-layout">
      <aside class="panel list-panel">
        <h3>人员列表</h3>
        <div v-for="stu in filteredStudents" :key="stu.id" class="list-item" @click="currentStu = { ...stu }">
          <strong>{{ stu.name }}</strong>
          <span>{{ stu.position }}</span>
        </div>
      </aside>

      <main class="panel info-panel">
        <h3>人员详情</h3>
        <div v-if="currentStu" class="card">
          <div v-if="!isEditing">
            <p><strong>姓名:</strong> {{ currentStu.name }}</p>
            <p><strong>学院:</strong> {{ currentStu.department }}</p>
            <p><strong>职位:</strong> {{ currentStu.position }}</p>
            <p><strong>电话:</strong> {{ currentStu.phone }}</p>
            <div class="btn-group">
              <button @click="isEditing = true" class="btn-edit">编辑信息</button>
              <button @click="removeData(currentStu.id)" class="btn-del">删除此人</button>
            </div>
          </div>
          <div v-else class="edit-form">
            <p>姓名: <input v-model="currentStu.name" disabled /></p>
            <p>学院: <input v-model="currentStu.department" /></p>
            <p>职位: <input v-model="currentStu.position" /></p>
            <p>电话: <input v-model="currentStu.phone" /></p>
            <button @click="saveEdit" class="btn-add">保存修改</button>
            <button @click="isEditing = false" class="btn-cancel">取消</button>
          </div>
        </div>
        <div v-else class="empty-tip">← 请点击左侧列表查看详细信息</div>
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue';
import { J_series } from './data.js';

const currentStu = ref(null);
const selectedDept = ref(null);
const isEditing = ref(false);
const form = ref({ name: '', department: '', position: '', phone: '' });

const departments = computed(() => [...new Set(J_series.value.map(s => s.department))]);
const filteredStudents = computed(() => {
  if (!selectedDept.value) return J_series.value;
  return J_series.value.filter(s => s.department === selectedDept.value);
});

const addData = () => {
  if (!form.value.name) return alert("请填写姓名");
  J_series.value.push({ id: Date.now(), ...form.value });
  form.value = { name: '', department: '', position: '', phone: '' };
};

const saveEdit = () => {
  const index = J_series.value.findIndex(s => s.id === currentStu.value.id);
  J_series.value[index] = { ...currentStu.value };
  isEditing.value = false;
  alert("修改已保存！");
};

const removeData = (id) => {
  if (confirm("确定要删除这位成员吗？")) {
    J_series.value = J_series.value.filter(s => s.id !== id);
    currentStu.value = null;
  }
};
</script>

<style scoped>
.app-container { min-height: 100vh; background-color: #f4f7f6; font-family: 'Segoe UI', sans-serif; padding-bottom: 30px; }
.header { background: #2c3e50; color: white; padding: 25px; text-align: center; }
.add-panel { display: flex; justify-content: center; gap: 10px; padding: 20px; background: white; border-bottom: 1px solid #eee; }
.dept-nav { display: flex; justify-content: center; gap: 8px; padding: 15px; }
.dept-nav button { padding: 6px 15px; border-radius: 20px; border: 1px solid #ccc; background: #fff; cursor: pointer; }
.dept-nav button.active { background: #2c3e50; color: white; border: none; }
.main-layout { display: flex; gap: 20px; padding: 0 20px; max-width: 1000px; margin: 0 auto; }
.panel { background: white; padding: 20px; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.list-panel { width: 300px; }
.info-panel { flex: 1; }
.list-item { display: flex; justify-content: space-between; padding: 12px; border-bottom: 1px solid #f0f0f0; cursor: pointer; }
.list-item:hover { background: #f0f7ff; color: #2980b9; }
.btn-group { margin-top: 20px; display: flex; gap: 10px; }
.btn-add { background: #27ae60; color: white; border: none; padding: 8px 15px; border-radius: 4px; cursor: pointer; }
.btn-edit { background: #f39c12; color: white; border: none; padding: 8px 15px; border-radius: 4px; cursor: pointer; }
.btn-del { background: #e74c3c; color: white; border: none; padding: 8px 15px; border-radius: 4px; cursor: pointer; }
.btn-cancel { padding: 8px 15px; }
input { padding: 6px; border: 1px solid #ccc; border-radius: 4px; }
</style>