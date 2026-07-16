import { createRouter, createWebHistory } from 'vue-router';
import Home from '../views/Home.vue';
import Manage from '../views/Manage.vue';

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', redirect: '/home' }, // 自动跳转到首页
    { path: '/home', component: Home },
    { path: '/manage', component: Manage }
  ]
});

export default router;