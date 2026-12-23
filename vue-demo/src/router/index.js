import{createRouter , createWebHistory} from 'vue-router'
import Login from '../views/Login.vue'
import Scores from '../views/Scores.vue'
import Dashboard from '../views/Dashboard.vue'

const router = createRouter({
    history: createWebHistory(),
    routes:[
        {path:'/', redirect:'/login'},
        {path:'/login',component:Login},
        {path:'/scores',component:Scores},
        {path:'/dashboard',component:Dashboard}
    ]
})
export default router