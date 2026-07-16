// src/main.js
import { createApp } from 'vue';
import App from './App.vue';
import router from './router'; // 确保指向上面那个空的路由文件

const app = createApp(App);
app.use(router);
app.mount('#app');