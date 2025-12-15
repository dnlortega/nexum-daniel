<template>
  <div class="about-page container py-5">
    <!-- Header Section -->
    <div class="text-center mb-5 fade-in-up">
      <h1 class="display-4 fw-bold text-gradient">Bem-vindo ao Nexum</h1>
      <p class="lead text-muted">Uma solução Full Stack elegante para gerenciamento de pessoas.</p>
    </div>

    <!-- Main Content Card -->
    <div class="card shadow-lg border-0 rounded-4 overflow-hidden fade-in-up delay-100">
      <div class="card-body p-5">
        
        <!-- Intro -->
        <section class="mb-5">
          <h2 class="h4 border-bottom pb-2 mb-3 text-primary">Sobre o Projeto</h2>
          <p class="text-secondary">
            Este sistema foi meticulosamente desenvolvido para demonstrar a integração harmoniosa entre um 
            backend robusto em <strong>Spring Boot</strong> e um frontend dinâmico em <strong>Vue.js</strong>. 
            O objetivo é oferecer uma experiência de usuário fluida para operações de CRUD (Criar, Ler, Atualizar, Deletar), 
            mantendo a simplicidade e eficiência.
          </p>
        </section>

        <!-- Tech Stack -->
        <section class="mb-5">
          <h2 class="h4 border-bottom pb-2 mb-4 text-primary">Stack Tecnológico</h2>
          <div class="row g-4">
            <div class="col-md-6">
              <div class="tech-card p-3 rounded-3 bg-light h-100 border-start border-4 border-success">
                <h3 class="h5 text-success mb-3">Backend (API)</h3>
                <ul class="list-unstyled mb-0">
                  <li class="mb-2">☕ <strong>Java 17</strong> - Linguagem base</li>
                  <li class="mb-2">🍃 <strong>Spring Boot 3.2.0</strong> - Framework robusto</li>
                  <li class="mb-2">💾 <strong>Spring Data JPA</strong> - Persistência de dados</li>
                  <li class="mb-0">🗄️ <strong>H2 Database</strong> - Banco em memória rápido</li>
                </ul>
              </div>
            </div>
            <div class="col-md-6">
              <div class="tech-card p-3 rounded-3 bg-light h-100 border-start border-4 border-info">
                <h3 class="h5 text-info mb-3">Frontend (UI)</h3>
                <ul class="list-unstyled mb-0">
                  <li class="mb-2">🟢 <strong>Vue.js 3</strong> - Framework reativo</li>
                  <li class="mb-2">🎨 <strong>Bootstrap 5</strong> - Estilização moderna</li>
                  <li class="mb-2">🛣️ <strong>Vue Router</strong> - Navegação SPA</li>
                  <li class="mb-0">🔌 <strong>Axios</strong> - Comunicação HTTP</li>
                </ul>
              </div>
            </div>
          </div>
        </section>

        <!-- Structure Info -->
        <section class="mb-5">
          <h2 class="h4 border-bottom pb-2 mb-3 text-primary">Arquitetura</h2>
          <div class="d-flex gap-3 flex-wrap">
            <span class="badge bg-secondary p-2">📂 backend/ (API Spring)</span>
            <span class="badge bg-secondary p-2">📂 frontend/ (Vue.js App)</span>
          </div>
        </section>

        <!-- Access Info -->
        <section class="mb-5">
          <h2 class="h4 border-bottom pb-2 mb-4 text-primary">Acesso Rápido</h2>
          
          <div class="row g-3">
             <div class="col-lg-6">
                <div class="access-card bg-dark text-white p-4 rounded-3 h-100">
                   <h5 class="text-warning mb-3">🖥️ Backend & API</h5>
                   <p class="small text-white-50">Documentação e Console do Banco de Dados</p>
                   <div class="d-grid gap-2">
                      <a href="http://localhost:8080/api/pessoas" target="_blank" class="btn btn-outline-light btn-sm text-start">
                        🔗 API Endpoint (JSON)
                      </a>
                      <a href="http://localhost:8080/h2-console" target="_blank" class="btn btn-outline-light btn-sm text-start">
                        🗄️ H2 Console
                      </a>
                   </div>
                   <div class="mt-3 p-2 bg-black rounded border border-secondary text-monospace small">
                      <div class="d-flex justify-content-between"><span>JDBC URL:</span> <span class="text-info">jdbc:h2:mem:testdb</span></div>
                      <div class="d-flex justify-content-between"><span>User:</span> <span class="text-info">sa</span></div>
                      <div class="d-flex justify-content-between"><span>Pass:</span> <span class="text-info">password</span></div>
                   </div>
                </div>
             </div>

             <div class="col-lg-6">
                <div class="access-card bg-primary text-white p-4 rounded-3 h-100">
                   <h5 class="text-white mb-3">🎨 Frontend</h5>
                   <p class="small text-white-50">Interface do Usuário</p>
                   <p>A aplicação roda nativamente na porta fornecida pelo Vite (geralmente 5173).</p>
                   <a href="/" class="btn btn-light w-100 fw-bold mt-auto">Ir para Início</a>
                </div>
             </div>
          </div>
        </section>

        <!-- Footer -->
        <div class="text-center pt-4 border-top">
          <p class="mb-0 text-muted small">Desenvolvido com ❤️ por <strong>Daniel Ortega Pereira</strong></p>
        </div>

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
.text-gradient {
  background: linear-gradient(45deg, #2c3e50, #3498db);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}

.text-monospace {
  font-family: 'Courier New', Courier, monospace;
}

.tech-card {
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.tech-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(0,0,0,0.1);
}

/* Animation Utilities */
.fade-in-up {
  animation: fadeInUp 0.8s ease-out forwards;
  opacity: 0;
  transform: translateY(20px);
}

.delay-100 {
  animation-delay: 0.2s;
}

@keyframes fadeInUp {
  to {
    opacity: 1;
    transform: translateY(0);
  }
}
</style>
