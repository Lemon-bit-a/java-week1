import{createRouter , createWebHistory} from 'vue-router'
import Login from '../views/Login.vue'
import Scores from '../views/Scores.vue'
import Dashboard from '../views/Dashboard.vue'
import Metrics from '../views/Metrics.vue'
import Products from '../views/Products.vue'

const router = createRouter({
    history: createWebHistory(),
    routes:[
        {path:'/', redirect:'/login'},
        {path:'/login',component:Login},
        {path:'/scores',component:Scores},
        {path:'/dashboard',component:Dashboard},
        {path:'/metrics', component: Metrics },
        {path:'/products',component:Products}
    ]
})
export default router