# Pizzaria — aplicação de estudo em desenvolvimento

Projeto com frontend em **Nuxt 4, Vue 3, JavaScript e Tailwind CSS**, integrado a uma API de estudo em Java/Spring Boot. A estrutura mantém frontend e backend separados.

## Escopo atual

| Área | Situação |
| --- | --- |
| Pizzas | Interface de listagem e cadastro; edição de preço e exclusão por consumo de API |
| Estados da interface | Carregamento, erro e lista vazia; validação de nome/preço; bloqueio de operações repetidas e mensagens de falha |
| Clientes | Componentes de interface presentes; fluxo completo ainda precisa de validação |
| Pedidos | Componentes em desenvolvimento; fechamento completo ainda não validado |
| Funcionários, entregadores e dashboard | Evoluções planejadas |

O objetivo é praticar interfaces e integração. Os estudos de backend são complementares à atuação profissional frontend.

## Organização

| Diretório | Responsabilidade |
| --- | --- |
| `frontend/pizzaria-nuxt/` | Aplicação Nuxt e testes de fluxo |
| `frontend/pizzaria-nuxt/app/components/Pizza/` | Listagem, edição e cadastro de pizzas |
| `backend/` | API de estudo em Java |

## Executar o frontend

Utilize uma versão de Node compatível com as dependências declaradas no projeto. Os testes de lógica desta revisão foram executados com Node 22.19.0.

```sh
cd frontend/pizzaria-nuxt
npm ci
npm run dev
```

A aplicação usa `runtimeConfig.public.apiBase` para localizar a API. Confira `nuxt.config.ts` e a configuração do backend no seu ambiente. A API precisa estar acessível para executar os fluxos integrados; não há demonstração pública validada nesta revisão.

## Testes

```sh
cd frontend/pizzaria-nuxt
npm test
```

A suíte usa `node:test` e lê os scripts dos componentes. Simula as fronteiras de Nuxt e HTTP para verificar validação, preço editado, preservação de dados após erro, prevenção de requisições duplicadas e falha de atualização da lista após uma gravação bem-sucedida.

Foram verificados 11 cenários de lógica. A suíte não monta os templates Vue e não substitui testes visuais, de acessibilidade ou de integração com o backend.

## Validação pendente

Executar `npm run build`, percorrer os fluxos com a API, conferir responsividade a 360 px e validar teclado, foco e mensagens com tecnologia assistiva. Os controles de interface auxiliam o usuário; validação e autorização também precisam existir no servidor.

## Origem e créditos

Preservar os créditos e autorias registrados nos arquivos e commits. A origem de trechos guiados ou de templates deve ser identificada antes de apresentar a aplicação como projeto inteiramente autoral.
