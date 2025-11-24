<template>
  <div class="submit-form">
    <div v-if="!submitted">
      <h4>{{ isEdit ? 'Editar Pessoa' : 'Nova Pessoa' }}</h4>
      <form @submit.prevent="savePessoa">
        <div class="form-group mb-3">
          <label for="nome">Nome Completo</label>
          <input
            type="text"
            class="form-control"
            id="nome"
            required
            v-model="pessoa.nome"
            name="nome"
          />
        </div>

        <div class="form-group mb-3">
          <label for="cpfCnpj">CPF/CNPJ</label>
          <input
            type="text"
            class="form-control"
            id="cpfCnpj"
            required
            v-model="pessoa.cpfCnpj"
            name="cpfCnpj"
          />
        </div>

        <div class="form-group mb-3">
          <label for="email">E-mail</label>
          <input
            type="email"
            class="form-control"
            id="email"
            required
            v-model="pessoa.email"
            name="email"
          />
        </div>

        <div class="form-group mb-3">
          <label for="telefone">Telefone</label>
          <input
            type="text"
            class="form-control"
            id="telefone"
            v-model="pessoa.telefone"
            name="telefone"
          />
        </div>

        <button type="submit" class="btn btn-success me-2">Salvar</button>
        <router-link to="/" class="btn btn-secondary">Cancelar</router-link>
      </form>
    </div>

    <div v-else>
      <h4>Salvo com sucesso!</h4>
      <button class="btn btn-success" @click="newPessoa">Adicionar Outro</button>
      <router-link to="/" class="btn btn-primary ms-2">Voltar para Lista</router-link>
    </div>
  </div>
</template>

<script>
import PessoaService from "../services/PessoaService";

export default {
  name: "PessoaForm",
  data() {
    return {
      pessoa: {
        id: null,
        nome: "",
        cpfCnpj: "",
        email: "",
        telefone: ""
      },
      submitted: false,
      isEdit: false
    };
  },
  methods: {
    getPessoa(id) {
      PessoaService.get(id)
        .then(response => {
          this.pessoa = response.data;
        })
        .catch(e => {
          console.log(e);
        });
    },
    savePessoa() {
      var data = {
        nome: this.pessoa.nome,
        cpfCnpj: this.pessoa.cpfCnpj,
        email: this.pessoa.email,
        telefone: this.pessoa.telefone
      };

      if (this.isEdit) {
        PessoaService.update(this.pessoa.id, data)
          .then(() => {
            this.submitted = true;
            // Redirect after short delay or let user choose
            setTimeout(() => this.$router.push('/'), 1000);
          })
          .catch(e => {
            console.log(e);
          });
      } else {
        PessoaService.create(data)
          .then(response => {
            this.pessoa.id = response.data.id;
            this.submitted = true;
             setTimeout(() => this.$router.push('/'), 1000);
          })
          .catch(e => {
            console.log(e);
          });
      }
    },
    newPessoa() {
      this.submitted = false;
      this.pessoa = {};
    }
  },
  mounted() {
    if (this.$route.params.id) {
      this.isEdit = true;
      this.getPessoa(this.$route.params.id);
    }
  }
};
</script>

<style>
.submit-form {
  max-width: 600px;
  margin: auto;
}
</style>
