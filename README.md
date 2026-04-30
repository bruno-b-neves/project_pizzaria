# Projeto Livre (Pizzaria)

> Projeto em desenvolvimento para gestão completa de uma pizzaria. Atualmente focado na administração de Pizzas e Clientes, com expansão planeada para pedidos, gestão de funcionários e entregadores.

Este projeto é uma aplicação Full Stack composta por uma API REST em Java e um Frontend moderno em Nuxt.js.

### ✅ Checklist de Evolução
[x] Setup inicial Backend (Spring Boot) & Frontend (Nuxt 3)

[x] CRUD de Pizzas (Listagem, Cadastro, Edição de Preço e Exclusão)

[x] Listagem de Clientes

[ ] Sistema de Efetuar Pedidos

[ ] Cadastro de Funcionários e Entregadores

[ ] Dashboard de Vendas e Relatórios

### 📂 Estrutura do Projeto
pizzaria-projeto/
├── backend/
│   └── pizzaria-api/          # API Spring Boot (Java 21)
│       ├── src/
│       ├── build.gradle       # Configuração do Gradle
│       └── gradlew            # Executável do Gradle Wrapper
├── frontend/
│   └── pizzaria-nuxt/         # Interface Nuxt 4 (Vue 3 + Tailwind)
│       ├── components/
│       │   ├── Pizza/         # Componentes de Gestão de Pizzas
│       │   └── Cliente/       # Componentes de Gestão de Clientes
│       ├── pages/
│       │   └── index.vue      # Dashboard Principal
│       └── ...
└── README.md

### ⚙️ Backend: Spring Boot
* Tecnologias: Java 21, Spring Boot 3.x, Spring Data JPA, MySQL.
* Localização: `backend/pizzaria-api`
* Como Rodar:
	1. Configure a conexão MySQL no ficheiro src/main/resources/application.properties.
	2. No terminal, navegue até a pasta: `cd backend/pizzaria-api`
	3. Execute o projeto usando o Gradle Wrapper: `./gradlew bootRun`
	4. A API estará disponível em: `http://localhost:8080`

### 🎨 Frontend: Nuxt.js
* Tecnologias: Nuxt 4, Vue 3, TailwindCSS.
* Localização: `frontend/pizzaria-nuxt`
* Como Rodar:
	1. No terminal, navegue até a pasta: `cd frontend/pizzaria-nuxt`
	2. Instale as dependências: `npm install`
	3. Inicie o servidor de desenvolvimento: `npm run dev`
	4. Acesse a interface em: `http://localhost:3000`

#### 💡 Notas Importantes
* *Ordem de Execução*: Inicia sempre o Backend antes do Frontend para garantir que a sincronização de dados (Hydration) ocorra sem erros.
* 

### Observações
* O frontend consome a API do backend para exibir e manipular dados.
* Certifique-se de que o backend esteja rodando antes de usar o frontend.
* O projeto é modular e pode ser expandido facilmente.
