import{createRouter , createWebHistory} from 'vue-router'
import Login from '../views/Login.vue'
import Scores from '../views/Scores.vue'

const router = createRouter({
    history: createWebHistory(),
    routes:[
        {path:'/', redirect:'/login'},
        {path:'/login',component:Login},
        {path:'/scores',component:Scores}
    ]
})
export default router