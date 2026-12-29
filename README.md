# IT ASSISTANT AI

Assistente de suporte técnico e Help Desk com inteligência artificial local e em nuvem.

## Objetivo

Projeto acadêmico e demonstrativo, para uso com dados fictícios. Não está preparado para produção.

## Funcionalidades

- Cadastro de funcionários com setor de trabalho e login por perfil
- Chat de suporte com escolha manual entre IA local e em nuvem
- Histórico de conversas
- Abertura e acompanhamento de chamados
- Dashboard com indicadores calculados sobre os dados gravados
- Base de conhecimento consultada pela IA (RAG simplificado)
- Repouso semanal da IA: sexta 23:59 até segunda 05:00 (America/Sao_Paulo)

## Tecnologias

- Java 21, Spring Boot 3.5.16, Spring Security, JWT, Spring Data JPA, Maven
- LangChain4j 1.25.0, Ollama, Google Gemini ou Groq
- PostgreSQL (Supabase)
- React, Vite, React Router

O suporte de código aberto do Spring Boot 3.5 terminou em 30/06/2026. Para produção, migrar para a linha 4.x.

## Arquitetura

```
React  ->  API REST (controller)  ->  service  ->  repository  ->  PostgreSQL
                                        |
                                     AiRouter  ->  OllamaClient (local)
                                              ->  CloudAiClient (Gemini/Groq)
```

Decisões principais:

- O roteador nunca troca de mecanismo sozinho.
- Cada conversa usa um único mecanismo, então o histórico local não é enviado à nuvem.
- Na nuvem, a consulta a documentos internos começa desmarcada.
- O RAG divide os documentos em trechos e compara palavras-chave. A evolução natural é usar embeddings.

## Estrutura de pastas

```
backend/src/main/java/com/itassistant/
  ai/          contrato, local/, cloud/, router/
  config/      propriedades e tratamento de erros
  controller/  endpoints
  dto/         entrada e saída da API
  model/       entidades
  repository/  acesso ao banco
  security/    JWT e regras de acesso
  service/     regras de negócio
frontend/src/
  api/  auth/  components/  hooks/  pages/  styles/  utils/
database/      schema.sql e seed.sql
```

## Interface

Menu lateral recolhível no computador, menu deslizante no celular e tema claro ou escuro. O layout usa Tailwind CSS e componentes baseados em Radix.

Testes do frontend (permissões de acesso): `cd frontend && npm install && npm test`.

## Publicação para demonstração

O frontend é publicado no GitHub Pages pelo workflow `.github/workflows/deploy-pages.yml`. O backend Java usa o Dockerfile da raiz e pode ser publicado no Railway conectando este repositório.

O plano Railway Free custa US$ 0 e não exige cartão. Ele concede até US$ 5 de créditos de uso por ciclo; cada serviço tem limite de 1 vCPU e 0,5 GB de RAM. O container pode dormir após 5–10 minutos sem tráfego de saída e acorda quando recebe outra chamada. Se o consumo alcançar os créditos do ciclo, o serviço para até a renovação ou uma mudança de plano. Portanto, é gratuito enquanto permanecer no Free, mas pode ficar indisponível entre acessos ou após esgotar os créditos; não faça upgrade nem adicione cartão para esta demonstração.

Passos para publicar:

1. Entre em [railway.com](https://railway.com/) com GitHub e crie um projeto a partir do repositório `Rdgptn/it-assistant-ai`. O Railway detecta o `Dockerfile` da raiz.
2. Mantenha o projeto no plano **Free**. Em **Variables**, configure `DB_URL` e `DB_USER` com os valores do `.env.example`, e informe `DB_PASSWORD` diretamente no painel seguro do Railway. Não coloque senhas ou tokens neste repositório, em issues ou no chat.
3. Configure `CORS_ALLOWED_ORIGINS=https://rdgptn.github.io` e `AI_SCHEDULE_ZONE=America/Sao_Paulo`. Para habilitar a IA Gemini, defina `CLOUD_AI_PROVIDER=gemini` e informe `CLOUD_AI_API_KEY` diretamente no painel; essa chave é opcional para a demonstração.
4. Em **Settings > Networking**, gere um domínio público para a API e confirme que `/api/health` responde.
5. No GitHub, defina a variável de repositório `API_BASE_URL` com a URL Railway, sem barra final, e execute novamente o workflow **Deploy frontend to GitHub Pages**. A página usa `https://rdgptn.github.io/it-assistant-ai/`.

As credenciais e variáveis secretas devem permanecer no painel Railway. A publicação é demonstrativa, não está preparada para produção, e a primeira chamada após o repouso pode demorar.

## Requisitos

- JDK 21
- Maven 3.9+
- Node.js 20.19+ ou 22.12+
- Conta no Supabase
- Ollama (para a IA local)

## Configuração

### 1. Supabase

1. Crie um projeto.
2. No SQL Editor, execute `database/schema.sql` e depois `database/seed.sql`.
3. Em **Connect**, copie os dados do **Session pooler** (funciona em redes IPv4).

O backend se conecta ao PostgreSQL do Supabase por JDBC. O cadastro é salvo em `usuarios`; conversas e mensagens são salvas em `conversas` e `mensagens` após resposta da IA. Para uma base já criada, execute `database/migration-002-departamento-usuario.sql` antes de iniciar a versão que contém o cadastro por setor. Isso usa a tabela própria do projeto, não Supabase Auth.

### 2. Ollama

Instale o Ollama e baixe o modelo:

```bash
ollama pull llama3.2:3b
```

Em computadores com 8 GB, feche programas pesados. A primeira resposta demora mais.

### 3. IA em nuvem (opcional)

- Gemini: gere a chave no Google AI Studio. Modelo padrão: `gemini-3.8-flash`.
- Groq: gere a chave no console da Groq. Modelo padrão: `openai/gpt-oss-20b`.

Para Gemini, o backend usa a API compatível com OpenAI em `https://generativelanguage.googleapis.com/v1beta/openai/`. Veja a [documentação oficial de compatibilidade](https://ai.google.dev/gemini-api/docs/openai) e a [lista de modelos](https://ai.google.dev/gemini-api/docs/models).

Os limites e modelos gratuitos mudam com frequência; confira no site do provedor. Planos gratuitos podem usar o conteúdo enviado, então envie apenas dados fictícios.

### 4. Variáveis de ambiente

Copie `.env.example` para `.env`, na raiz do projeto, e preencha os dados do banco e do provedor de IA. Evite barra invertida (`\`) nos valores.

| Variável | Uso |
|---|---|
| `DB_URL`, `DB_USER`, `DB_PASSWORD` | Conexão com o banco |
| `JWT_SECRET` | Chave de assinatura (opcional na demonstração; se vazia, o backend gera uma chave temporária e os tokens expiram ao reiniciar) |
| `OLLAMA_BASE_URL`, `OLLAMA_MODEL` | IA local |
| `CLOUD_AI_PROVIDER`, `CLOUD_AI_API_KEY`, `CLOUD_AI_MODEL` | IA em nuvem |
| `SERVER_PORT` | Porta do backend. Se mudar, ajuste `frontend/vite.config.js` |
| `AI_SCHEDULE_ZONE` | Fuso da janela semanal de repouso; padrão `America/Sao_Paulo` |

O repouso bloqueia chamadas novas aos motores de IA e os mostra indisponíveis no chat; login, chamados e histórico continuam acessíveis. A agenda usa o horário local do fuso configurado e se recalcula após reinício do backend.

Para uso real, defina um `JWT_SECRET` aleatório com pelo menos 32 caracteres para manter os tokens válidos entre reinícios. Em modo demonstrativo, uma chave aleatória é gerada em memória a cada inicialização.

## Execução

```bash
# Terminal 1
cd backend
mvn spring-boot:run

# Terminal 2
cd frontend
npm install
npm run dev
```

Acesse http://localhost:5173.

| Perfil | E-mail | Senha |
|---|---|---|
| Administrador | admin@empresa.test | Demo@2026 |
| Funcionário | funcionario@empresa.test | Demo@2026 |

São credenciais de demonstração. Não use em um ambiente exposto.

## Testes automatizados

```bash
cd backend
mvn test
```

Usam um banco em memória e não precisam de Supabase, Ollama ou chave de API.

## Roteiro de demonstração

1. Cadastre um funcionário em `/cadastro`, escolha o setor e entre; ou use a conta de demonstração.
2. No chat, com a IA local, pergunte: "Meu computador está no Wi-Fi, mas não acessa a internet."
3. Mostre os documentos consultados.
4. Abra um chamado na Central de chamados.
5. Selecione a IA em nuvem e mostre o aviso de envio externo.
6. Entre como administrador, altere o status e mostre o dashboard.
7. Cadastre um documento e faça uma pergunta sobre ele.

## Endpoints

| Método | Rota | Acesso |
|---|---|---|
| POST | `/api/auth/login` | público |
| POST | `/api/auth/register` | público; cria funcionário com setor e devolve sessão |
| GET | `/api/health` | público |
| POST | `/api/ai/chat` | autenticado |
| GET | `/api/ai/history`, `/api/ai/history/{id}` | autenticado |
| GET | `/api/ai/engines` | autenticado |
| POST, GET | `/api/tickets` | autenticado |
| PUT | `/api/tickets/{id}` | administrador |
| GET | `/api/categories` | autenticado |
| GET | `/api/admin/dashboard` | administrador |
| GET | `/api/documents` | autenticado |
| POST | `/api/documents` | administrador |
