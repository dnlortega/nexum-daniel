# Cadastro de Pessoas - Desafio Nexum

Este projeto é uma aplicação Full Stack (SPA) para gerenciamento de pessoas, desenvolvida como parte do desafio técnico.

## Tecnologias Utilizadas

### Backend
- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database** (Banco de dados em memória)
- **Maven**

### Frontend
- **Vue.js 3**
- **Bootstrap 5**
- **Vue Router**
- **Axios**

## Estrutura do Projeto

- `backend/`: Código fonte da API Spring Boot.
- `frontend/`: Código fonte da aplicação Vue.js.

## Pré-requisitos

- Java JDK 17 ou superior
- Maven 3.6+
- Node.js 18+ e npm

## Como Executar

### 1. Backend

Navegue até a pasta `backend`.

**Opção Recomendada (Windows):**
Utilize o script `run.bat` que configura automaticamente o `JAVA_HOME` e inicia a aplicação:
```powershell
cd backend
.\run.bat
```

**Opção Padrão:**
Utilize o Maven Wrapper incluído no projeto:
```bash
cd backend
.\mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`.
O endpoint principal é `http://localhost:8080/api/pessoas`.
O Console H2 pode ser acessado em `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:testdb`, User: `sa`, Password: `password`).

### 2. Frontend

Em um novo terminal, navegue até a pasta `frontend`, instale as dependências e inicie o servidor de desenvolvimento:

```bash
cd frontend
npm install
npm run dev
```

A aplicação estará disponível em `http://localhost:5173` (ou outra porta indicada pelo Vite).

## Solução de Problemas Comuns

### Erro: Porta 8080 já está em uso
Se ao iniciar o backend você ver o erro `Web server failed to start. Port 8080 was already in use`, significa que o servidor já está rodando em outro terminal ou em segundo plano.
**Solução:** Feche os terminais abertos ou procure o processo Java no Gerenciador de Tarefas e encerre-o.

### Erro: JAVA_HOME inválido
Se o comando falhar informando que o `JAVA_HOME` aponta para uma pasta inexistente, use o script `run.bat` (no Windows) que corrige isso automaticamente para a sessão atual.

## Funcionalidades

1. **Listagem**: Visualização de todas as pessoas cadastradas com opções de filtragem por Nome ou CPF.
2. **Cadastro**: Formulário para adicionar novas pessoas com validação de campos obrigatórios.
3. **Edição**: Atualização de dados de pessoas existentes.
4. **Exclusão**: Remoção de registros com confirmação via modal.

## Autor

Desenvolvido por Daniel Ortega Pereira
