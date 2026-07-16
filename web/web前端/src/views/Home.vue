<template>
  <div class="home-container">
    <div class="overlay">
      <h1>公司通讯录管理系统</h1>
      <p>高效管理员工信息，实时便捷操作</p>
      
      <router-link to="/manage" class="enter-btn">
        🚀 进入管理系统
      </router-link>
    </div>
  </div>
</template>

<style scoped>
.home-container {
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  /* 这里设置背景图，如果还没弄好，先用背景色 */
  background-color: #f0f2f5;
  text-align: center;
}

.overlay {
  background: rgba(255, 255, 255, 0.8);
  padding: 40px;
  border-radius: 15px;
  box-shadow: 0 8px 16px rgba(0,0,0,0.1);
}

.enter-btn {
  display: inline-block;
  margin-top: 20px;
  padding: 15px 30px;
  background-color: #3498db;
  color: white;
  text-decoration: none;
  border-radius: 5px;
  font-size: 18px;
  transition: background 0.3s;
}

.enter-btn:hover {
  background-color: #2980b9;
}
</style>