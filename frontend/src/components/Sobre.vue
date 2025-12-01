<template>
  <div class="about-page container mt-4">
    <div class="card">
      <div class="card-body">
        <h1 class="card-title mb-4">Cadastro de Pessoas - Desafio Nexum</h1>
        
        <p class="lead">
          Este projeto é uma aplicação Full Stack (SPA) para gerenciamento de pessoas, desenvolvida como parte do desafio técnico.
        </p>

        <hr>

        <h2 class="mt-4">Tecnologias Utilizadas</h2>
        
        <div class="row">
          <div class="col-md-6">
            <h3>Backend</h3>
            <ul>
              <li><strong>Java 17</strong></li>
              <li><strong>Spring Boot 3.2.0</strong></li>
              <li><strong>Spring Data JPA</strong></li>
              <li><strong>H2 Database</strong> (Banco de dados em memória para facilidade de execução)</li>
              <li><strong>Maven</strong></li>
            </ul>
          </div>
          <div class="col-md-6">
            <h3>Frontend</h3>
            <ul>
              <li><strong>Vue.js 3</strong></li>
              <li><strong>Bootstrap 5</strong></li>
              <li><strong>Vue Router</strong></li>
              <li><strong>Axios</strong></li>
            </ul>
          </div>
        </div>

        <h2 class="mt-4">Estrutura do Projeto</h2>
        <ul>
          <li><code>backend/</code>: Código fonte da API Spring Boot.</li>
          <li><code>frontend/</code>: Código fonte da aplicação Vue.js.</li>
        </ul>

        <h2 class="mt-4">Pré-requisitos</h2>
        <ul>
          <li>Java JDK 17 ou superior</li>
          <li>Maven 3.6+</li>
          <li>Node.js 18+ e npm</li>
        </ul>

        <h2 class="mt-4">Como Executar</h2>

        <div class="alert alert-info">
          <h4>1. Backend</h4>
          <p>Navegue até a pasta <code>backend</code> e execute a aplicação Spring Boot:</p>
          <pre class="bg-dark text-white p-3 rounded"><code>cd backend
mvn spring-boot:run</code></pre>
          <p>
            A API estará disponível em: <a href="http://localhost:8080" target="_blank">http://localhost:8080</a>
          </p>
          <p>
            O Console H2 pode ser acessado em: <a href="http://localhost:8080/h2-console" target="_blank">http://localhost:8080/h2-console</a>
          </p>
          <ul>
            <li><strong>JDBC URL:</strong> <code>jdbc:h2:mem:testdb</code></li>
            <li><strong>User:</strong> <code>sa</code></li>
            <li><strong>Password:</strong> <code>password</code></li>
          </ul>
        </div>

        <div class="alert alert-secondary">
          <h4>2. Frontend</h4>
          <p>Em um novo terminal, navegue até a pasta <code>frontend</code>, instale as dependências e inicie o servidor de desenvolvimento:</p>
          <pre class="bg-dark text-white p-3 rounded"><code>cd frontend
npm install
npm run dev</code></pre>
          <p>
            A aplicação estará disponível em: <a href="http://localhost:5173" target="_blank">http://localhost:5173</a> (ou outra porta indicada pelo Vite).
          </p>
        </div>

        <h2 class="mt-4">Funcionalidades</h2>
        <ol>
          <li><strong>Listagem</strong>: Visualização de todas as pessoas cadastradas com opções de filtragem por Nome ou CPF.</li>
          <li><strong>Cadastro</strong>: Formulário para adicionar novas pessoas com validação de campos obrigatórios.</li>
          <li><strong>Edição</strong>: Atualização de dados de pessoas existentes.</li>
          <li><strong>Exclusão</strong>: Remoção de registros com confirmação via modal.</li>
        </ol>

        <hr>

        <h2 class="mt-4">Autor</h2>
        <p>Desenvolvido por <strong>Daniel Ortega Pereira</strong></p>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "Sobre"
};
</script>

<style scoped>
.about-page {
  max-width: 900px;
}
pre {
  margin-bottom: 1rem;
}
</style>
