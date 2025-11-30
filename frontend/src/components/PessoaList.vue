<template>
  <div class="list row">
    <div class="col-md-12">
      <div class="input-group mb-3">
        <input type="text" class="form-control" placeholder="Pesquisar por Nome ou CPF" v-model="searchQuery" />
        <div class="input-group-append">
          <button class="btn btn-outline-secondary" type="button" @click="filterPessoas">
            Filtrar
          </button>
        </div>
      </div>
    </div>
    <div class="col-md-12">
      <h4>Lista de Pessoas</h4>
      <table class="table table-striped table-hover">
        <thead>
          <tr>
            <th>Nome</th>
            <th>CPF/CNPJ</th>
            <th>Email</th>
            <th>Telefone</th>
            <th>Ações</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="pessoa in filteredPessoas" :key="pessoa.id">
            <td>{{ pessoa.nome }}</td>
            <td>{{ pessoa.cpfCnpj }}</td>
            <td>{{ pessoa.email }}</td>
            <td>{{ pessoa.telefone }}</td>
            <td>
              <router-link :to="'/editar/' + pessoa.id" class="btn btn-sm btn-warning me-2">Editar</router-link>
              <button class="btn btn-sm btn-danger" @click="prepareDelete(pessoa)">Excluir</button>
            </td>
          </tr>
          <tr v-if="filteredPessoas.length === 0">
            <td colspan="5" class="text-center">Nenhum registro encontrado.</td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Modal de Confirmação -->
    <div class="modal fade" id="deleteModal" tabindex="-1" aria-labelledby="deleteModalLabel" aria-hidden="true" ref="deleteModal">
      <div class="modal-dialog">
        <div class="modal-content">
          <div class="modal-header">
            <h5 class="modal-title" id="deleteModalLabel">Confirmar Exclusão</h5>
            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
          </div>
          <div class="modal-body">
            Tem certeza que deseja excluir <strong>{{ pessoaToDelete?.nome }}</strong>?
          </div>
          <div class="modal-footer">
            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
            <button type="button" class="btn btn-danger" @click="confirmDelete">Excluir</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import PessoaService from "../services/PessoaService";
import { Modal } from 'bootstrap';

export default {
  name: "PessoaList",
  data() {
    return {
      pessoas: [],
      filteredPessoas: [],
      searchQuery: "",
      pessoaToDelete: null,
      deleteModalInstance: null
    };
  },
  methods: {
    // Busca a lista de pessoas da API
    retrievePessoas() {
      PessoaService.getAll()
        .then(response => {
          this.pessoas = response.data;
          this.filteredPessoas = response.data;
        })
        .catch(e => {
          console.log(e);
        });
    },
    // Filtra a lista localmente com base na pesquisa
    filterPessoas() {
      const query = this.searchQuery.toLowerCase();
      this.filteredPessoas = this.pessoas.filter(p => 
        p.nome.toLowerCase().includes(query) || 
        p.cpfCnpj.includes(query)
      );
    },
    // Abre o modal de confirmação antes de excluir
    prepareDelete(pessoa) {
      this.pessoaToDelete = pessoa;
      this.deleteModalInstance.show();
    },
    // Executa a exclusão após confirmação no modal
    confirmDelete() {
      if (this.pessoaToDelete) {
        PessoaService.delete(this.pessoaToDelete.id)
          .then(() => {
            this.retrievePessoas();
            this.deleteModalInstance.hide();
            this.pessoaToDelete = null;
          })
          .catch(e => {
            console.log(e);
          });
      }
    }
  },
  mounted() {
    this.retrievePessoas();
    this.deleteModalInstance = new Modal(this.$refs.deleteModal);
  }
};
</script>

<style>
.list {
  text-align: left;
  max-width: 900px;
  margin: auto;
}
</style>
