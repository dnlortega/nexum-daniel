import { createRouter, createWebHistory } from 'vue-router';
import PessoaList from '../components/PessoaList.vue';
import PessoaForm from '../components/PessoaForm.vue';
import Sobre from '../components/Sobre.vue';

const routes = [
    {
        path: '/',
        name: 'pessoas-list',
        component: PessoaList
    },
    {
        path: '/novo',
        name: 'pessoa-add',
        component: PessoaForm
    },
    {
        path: '/editar/:id',
        name: 'pessoa-edit',
        component: PessoaForm
    },
    {
        path: '/sobre',
        name: 'sobre',
        component: Sobre
    }
];

const router = createRouter({
    history: createWebHistory(),
    routes
});

export default router;
