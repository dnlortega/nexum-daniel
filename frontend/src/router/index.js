import { createRouter, createWebHistory } from 'vue-router';
import PessoaList from '../components/PessoaList.vue';
import PessoaForm from '../components/PessoaForm.vue';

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
    }
];

const router = createRouter({
    history: createWebHistory(),
    routes
});

export default router;
