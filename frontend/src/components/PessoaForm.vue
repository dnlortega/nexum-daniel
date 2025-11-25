<template>
  <div class="submit-form">
    <div v-if="!submitted">
      <h4>{{ isEdit ? 'Editar Pessoa' : 'Nova Pessoa' }}</h4>
      
      <div v-if="errorMessage" class="alert alert-danger alert-dismissible fade show" role="alert">
        {{ errorMessage }}
        <button type="button" class="btn-close" @click="errorMessage = ''"></button>
      </div>

      <form @submit.prevent="savePessoa">
        <div class="form-group mb-3">
          <label for="nome">Nome Completo *</label>
          <input
            type="text"
            class="form-control"
            :class="{ 'is-invalid': errors.nome }"
            id="nome"
            required
            v-model="pessoa.nome"
            @input="pessoa.nome = pessoa.nome.toUpperCase()"
            name="nome"
            placeholder="Digite o nome completo"
          />
          <div v-if="errors.nome" class="invalid-feedback">{{ errors.nome }}</div>
        </div>

        <div class="form-group mb-3">
          <label for="cpfCnpj">CPF/CNPJ *</label>
          <input
            type="text"
            class="form-control"
            :class="{ 'is-invalid': errors.cpfCnpj }"
            id="cpfCnpj"
            required
            v-model="pessoa.cpfCnpj"
            @input="formatCpfCnpj"
            @blur="validateCpfCnpj"
            name="cpfCnpj"
            placeholder="000.000.000-00 ou 00.000.000/0000-00"
            maxlength="18"
          />
          <div v-if="errors.cpfCnpj" class="invalid-feedback">{{ errors.cpfCnpj }}</div>
        </div>

        <div class="form-group mb-3">
          <label for="email">E-mail *</label>
          <input
            type="email"
            class="form-control"
            :class="{ 'is-invalid': errors.email }"
            id="email"
            required
            v-model="pessoa.email"
            name="email"
            placeholder="exemplo@email.com"
          />
          <div v-if="errors.email" class="invalid-feedback">{{ errors.email }}</div>
        </div>

        <div class="form-group mb-3">
          <label for="telefone">Telefone</label>
          <input
            type="text"
            class="form-control"
            :class="{ 'is-invalid': errors.telefone }"
            id="telefone"
            v-model="pessoa.telefone"
            @input="formatTelefone"
            name="telefone"
            placeholder="(00) 00000-0000"
            maxlength="15"
          />
          <div v-if="errors.telefone" class="invalid-feedback">{{ errors.telefone }}</div>
        </div>

        <button type="submit" class="btn btn-success me-2" :disabled="loading">
          <span v-if="loading" class="spinner-border spinner-border-sm me-1"></span>
          Salvar
        </button>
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
      errors: {},
      errorMessage: "",
      submitted: false,
      isEdit: false,
      loading: false
    };
  },
  methods: {
    getPessoa(id) {
      PessoaService.get(id)
        .then(response => {
          this.pessoa = response.data;
        })
        .catch(e => {
          this.errorMessage = "Erro ao carregar dados da pessoa";
          console.log(e);
        });
    },
    
    formatCpfCnpj() {
      let value = this.pessoa.cpfCnpj.replace(/\D/g, '');
      
      if (value.length <= 11) {
        // CPF: 000.000.000-00
        value = value.replace(/(\d{3})(\d)/, '$1.$2');
        value = value.replace(/(\d{3})(\d)/, '$1.$2');
        value = value.replace(/(\d{3})(\d{1,2})$/, '$1-$2');
      } else {
        // CNPJ: 00.000.000/0000-00
        value = value.replace(/^(\d{2})(\d)/, '$1.$2');
        value = value.replace(/^(\d{2})\.(\d{3})(\d)/, '$1.$2.$3');
        value = value.replace(/\.(\d{3})(\d)/, '.$1/$2');
        value = value.replace(/(\d{4})(\d)/, '$1-$2');
      }
      
      this.pessoa.cpfCnpj = value;
    },
    
    formatTelefone() {
      let value = this.pessoa.telefone.replace(/\D/g, '');
      
      if (value.length <= 10) {
        // (00) 0000-0000
        value = value.replace(/^(\d{2})(\d)/, '($1) $2');
        value = value.replace(/(\d{4})(\d)/, '$1-$2');
      } else {
        // (00) 00000-0000
        value = value.replace(/^(\d{2})(\d)/, '($1) $2');
        value = value.replace(/(\d{5})(\d)/, '$1-$2');
      }
      
      this.pessoa.telefone = value;
    },
    
    validateCpfCnpj() {
      const cpfCnpj = this.pessoa.cpfCnpj.replace(/\D/g, '');
      
      if (cpfCnpj.length === 11) {
        if (!this.isValidCPF(cpfCnpj)) {
          this.errors.cpfCnpj = "CPF inválido";
        } else {
          delete this.errors.cpfCnpj;
        }
      } else if (cpfCnpj.length === 14) {
        if (!this.isValidCNPJ(cpfCnpj)) {
          this.errors.cpfCnpj = "CNPJ inválido";
        } else {
          delete this.errors.cpfCnpj;
        }
      } else if (cpfCnpj.length > 0) {
        this.errors.cpfCnpj = "CPF deve ter 11 dígitos ou CNPJ 14 dígitos";
      }
    },
    
    isValidCPF(cpf) {
      if (cpf.length !== 11 || /^(\d)\1{10}$/.test(cpf)) return false;
      
      let sum = 0;
      for (let i = 0; i < 9; i++) {
        sum += parseInt(cpf.charAt(i)) * (10 - i);
      }
      let digit1 = 11 - (sum % 11);
      if (digit1 >= 10) digit1 = 0;
      
      sum = 0;
      for (let i = 0; i < 10; i++) {
        sum += parseInt(cpf.charAt(i)) * (11 - i);
      }
      let digit2 = 11 - (sum % 11);
      if (digit2 >= 10) digit2 = 0;
      
      return parseInt(cpf.charAt(9)) === digit1 && parseInt(cpf.charAt(10)) === digit2;
    },
    
    isValidCNPJ(cnpj) {
      if (cnpj.length !== 14 || /^(\d)\1{13}$/.test(cnpj)) return false;
      
      const weights1 = [5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2];
      const weights2 = [6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2];
      
      let sum = 0;
      for (let i = 0; i < 12; i++) {
        sum += parseInt(cnpj.charAt(i)) * weights1[i];
      }
      let digit1 = sum % 11 < 2 ? 0 : 11 - (sum % 11);
      
      sum = 0;
      for (let i = 0; i < 13; i++) {
        sum += parseInt(cnpj.charAt(i)) * weights2[i];
      }
      let digit2 = sum % 11 < 2 ? 0 : 11 - (sum % 11);
      
      return parseInt(cnpj.charAt(12)) === digit1 && parseInt(cnpj.charAt(13)) === digit2;
    },
    
    savePessoa() {
      this.errors = {};
      this.errorMessage = "";
      this.loading = true;
      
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
            setTimeout(() => this.$router.push('/'), 1000);
          })
          .catch(e => {
            this.handleError(e);
          })
          .finally(() => {
            this.loading = false;
          });
      } else {
        PessoaService.create(data)
          .then(response => {
            this.pessoa.id = response.data.id;
            this.submitted = true;
            setTimeout(() => this.$router.push('/'), 1000);
          })
          .catch(e => {
            this.handleError(e);
          })
          .finally(() => {
            this.loading = false;
          });
      }
    },
    
    handleError(e) {
      if (e.response && e.response.data) {
        if (e.response.data.error) {
          this.errorMessage = e.response.data.error;
        } else if (typeof e.response.data === 'object') {
          this.errors = e.response.data;
          this.errorMessage = "Por favor, corrija os erros no formulário";
        } else {
          this.errorMessage = "Erro ao salvar dados";
        }
      } else {
        this.errorMessage = "Erro de conexão com o servidor";
      }
      console.log(e);
    },
    
    newPessoa() {
      this.submitted = false;
      this.pessoa = {
        id: null,
        nome: "",
        cpfCnpj: "",
        email: "",
        telefone: ""
      };
      this.errors = {};
      this.errorMessage = "";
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
