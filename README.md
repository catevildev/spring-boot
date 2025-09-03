# 🚀 Spring Boot CRUD API - Atividade de POO

## 📋 Índice
- [Visão Geral](#visão-geral)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Como Executar](#como-executar)
- [Endpoints da API](#endpoints-da-api)
- [Arquitetura](#arquitetura)
- [Banco de Dados](#banco-de-dados)
- [Exemplos de Uso](#exemplos-de-uso)
- [Troubleshooting](#troubleshooting)

---

## 🎯 Visão Geral

Este é um projeto **Spring Boot** completo que implementa uma **API REST** com operações **CRUD** (Create, Read, Update, Delete) para três entidades principais:
- 👥 **Usuários** - Gerenciamento de usuários do sistema
- 📦 **Produtos** - Catálogo de produtos disponíveis
- 🛒 **Pedidos** - Sistema de pedidos com relacionamentos

### ✨ Características Principais
- ✅ **CRUD completo** para todas as entidades
- ✅ **Banco SQLite** para simplicidade e portabilidade
- ✅ **Arquitetura em camadas** bem definida
- ✅ **Validação de dados** e tratamento de erros
- ✅ **CORS habilitado** para integração frontend
- ✅ **Logging detalhado** para debugging

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão | Descrição |
|------------|--------|-----------|
| **Java** | 17 | Linguagem de programação |
| **Spring Boot** | 3.2.0 | Framework principal |
| **Spring Data JPA** | 6.1.1 | Persistência de dados |
| **Hibernate** | 6.3.1 | ORM (Object-Relational Mapping) |
| **SQLite** | 3.43.2.0 | Banco de dados |
| **Maven** | 3.9+ | Gerenciamento de dependências |
| **HikariCP** | 5.0.1 | Pool de conexões |

---

## 📁 Estrutura do Projeto

```
SPRING-BOOT/
├── 📄 pom.xml                                    # Configurações Maven e dependências
├── 📁 src/
│   ├── 📁 main/
│   │   ├── 📁 java/
│   │   │   └── 📁 com/ads/khristtony/
│   │   │       ├── 🚀 SpringBootCrudApplication.java    # Classe principal
│   │   │       ├── 📁 controller/                       # Camada de controle
│   │   │       │   ├── 🏠 HomeController.java           # Endpoints básicos
│   │   │       │   ├── 👥 UsuarioController.java        # CRUD de usuários
│   │   │       │   ├── 📦 ProdutoController.java        # CRUD de produtos
│   │   │       │   └── 🛒 PedidoController.java         # CRUD de pedidos
│   │   │       ├── 📁 service/                          # Camada de negócio
│   │   │       │   ├── 👥 UsuarioService.java           # Lógica de usuários
│   │   │       │   ├── 📦 ProdutoService.java           # Lógica de produtos
│   │   │       │   └── 🛒 PedidoService.java            # Lógica de pedidos
│   │   │       ├── 📁 repository/                       # Camada de acesso a dados
│   │   │       │   ├── 👥 UsuarioRepository.java        # Interface JPA usuários
│   │   │       │   ├── 📦 ProdutoRepository.java        # Interface JPA produtos
│   │   │       │   └── 🛒 PedidoRepository.java         # Interface JPA pedidos
│   │   │       ├── 📁 entity/                           # Entidades JPA
│   │   │       │   ├── 👥 Usuario.java                  # Entidade usuário
│   │   │       │   ├── 📦 Produto.java                  # Entidade produto
│   │   │       │   └── 🛒 Pedido.java                   # Entidade pedido
│   │   │       └── 📁 dto/                              # Data Transfer Objects
│   │   │           ├── 👥 UsuarioDTO.java               # DTO usuário
│   │   │           ├── 📦 ProdutoDTO.java               # DTO produto
│   │   │           └── 🛒 PedidoDTO.java                # DTO pedido
│   │   └── 📁 resources/
│   │       ├── 📄 application.properties                # Configurações da aplicação
│   │       └── 📁 static/
│   │           └── 📄 index.html                        # Dashboard web interativo
│   └── 📁 test/                                         # Testes unitários
└── 📄 README.md                                         # Este arquivo
```

---

## 🚀 Como Executar

### 📋 Pré-requisitos
- **Java 17** ou superior
- **Maven 3.9** ou superior
- **Git** (opcional)

### ⚡ Execução Rápida

1. **Clone ou baixe o projeto**
   ```bash
   git clone <url-do-repositorio>
   cd SPRING-BOOT
   ```

2. **Execute a aplicação**
   ```bash
   mvn spring-boot:run
   ```

3. **Acesse a aplicação**
   - 🌐 **URL Base:** `http://localhost:8080`
   - 🏠 **Home:** `http://localhost:8080/`
   - 💚 **Health:** `http://localhost:8080/health`
   - 🎨 **Dashboard Web:** `http://localhost:8080/index.html`

### 🎨 **Dashboard Web Interativo**

Além da API REST, criamos uma **página web interativa** que permite:
- ✅ **Testar todos os endpoints** diretamente no navegador
- ✅ **Formulários visuais** para criar usuários, produtos e pedidos
- ✅ **Monitoramento em tempo real** do status da API
- ✅ **Interface responsiva** que funciona em desktop e mobile
- ✅ **Respostas visuais** com formatação JSON colorida
- ✅ **Navegação por abas** organizada por funcionalidade

### 🔧 Execução com Maven

```bash
# Compilar o projeto
mvn clean compile

# Executar testes
mvn test

# Executar a aplicação
mvn spring-boot:run

# Criar JAR executável
mvn clean package
```

---

## 🌐 Endpoints da API

### 🏠 **Home Controller**
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/` | Página inicial com boas-vindas |
| `GET` | `/health` | Status de saúde da aplicação |

### 👥 **Usuários** (`/api/usuarios`)
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `POST` | `/api/usuarios` | Criar novo usuário |
| `GET` | `/api/usuarios` | Listar todos os usuários |
| `GET` | `/api/usuarios/{id}` | Buscar usuário por ID |
| `GET` | `/api/usuarios/email/{email}` | Buscar usuário por email |
| `GET` | `/api/usuarios/nome/{nome}` | Buscar usuários por nome |
| `PUT` | `/api/usuarios/{id}` | Atualizar usuário |
| `DELETE` | `/api/usuarios/{id}` | Excluir usuário |

### 📦 **Produtos** (`/api/produtos`)
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `POST` | `/api/produtos` | Criar novo produto |
| `GET` | `/api/produtos` | Listar todos os produtos |
| `GET` | `/api/produtos/{id}` | Buscar produto por ID |
| `GET` | `/api/produtos/categoria/{categoria}` | Buscar por categoria |
| `GET` | `/api/produtos/nome/{nome}` | Buscar por nome |
| `GET` | `/api/produtos/preco?min=X&max=Y` | Buscar por faixa de preço |
| `GET` | `/api/produtos/estoque?min=X` | Buscar por estoque mínimo |
| `PUT` | `/api/produtos/{id}` | Atualizar produto |
| `DELETE` | `/api/produtos/{id}` | Excluir produto |

### 🛒 **Pedidos** (`/api/pedidos`)
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `POST` | `/api/pedidos` | Criar novo pedido |
| `GET` | `/api/pedidos` | Listar todos os pedidos |
| `GET` | `/api/pedidos/{id}` | Buscar pedido por ID |
| `GET` | `/api/pedidos/usuario/{usuarioId}` | Buscar por usuário |
| `GET` | `/api/pedidos/status/{status}` | Buscar por status |
| `PUT` | `/api/pedidos/{id}` | Atualizar pedido |
| `PATCH` | `/api/pedidos/{id}/status` | Atualizar status |
| `DELETE` | `/api/pedidos/{id}` | Excluir pedido |

---

## 🏗️ Arquitetura

### 📐 **Padrão em Camadas (Layered Architecture)**

```
┌─────────────────────────────────────┐
│           🌐 Controller             │ ← Recebe requisições HTTP
├─────────────────────────────────────┤
│           🧠 Service                │ ← Lógica de negócio
├─────────────────────────────────────┤
│           📊 Repository             │ ← Acesso a dados
├─────────────────────────────────────┤
│           🗄️ Database              │ ← SQLite
└─────────────────────────────────────┘
```

### 🔄 **Fluxo de Dados**

1. **Controller** recebe requisição HTTP
2. **Service** processa lógica de negócio
3. **Repository** acessa banco de dados
4. **Entity** representa tabela do banco
5. **DTO** transfere dados entre camadas

### 🎯 **Princípios Aplicados**

- ✅ **Separation of Concerns** - Cada camada tem responsabilidade específica
- ✅ **Dependency Injection** - Spring gerencia dependências
- ✅ **Repository Pattern** - Abstração do acesso a dados
- ✅ **DTO Pattern** - Transferência segura de dados
- ✅ **RESTful API** - Endpoints seguindo padrões REST

---

## 🗄️ Banco de Dados

### 📊 **SQLite - Por que escolhemos?**

- 🚀 **Simplicidade** - Arquivo único, sem instalação
- 📱 **Portabilidade** - Funciona em qualquer sistema
- 🔧 **Configuração mínima** - Ideal para desenvolvimento
- 💾 **Persistência** - Dados mantidos entre execuções

### ⚙️ **Configurações**

```properties
# application.properties
spring.datasource.url=jdbc:sqlite:database.db
spring.datasource.driver-class-name=org.sqlite.JDBC
spring.jpa.database-platform=org.hibernate.community.dialect.SQLiteDialect
spring.jpa.hibernate.ddl-auto=update
```

### 🗂️ **Estrutura das Tabelas**

```sql
-- Usuários
CREATE TABLE usuarios (
    id BIGINT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    senha VARCHAR(255) NOT NULL,
    telefone VARCHAR(255)
);

-- Produtos
CREATE TABLE produtos (
    id BIGINT PRIMARY KEY,
    nome VARCHAR(255),
    descricao VARCHAR(255),
    preco NUMERIC(38,2),
    quantidade_estoque INTEGER,
    categoria VARCHAR(255)
);

-- Pedidos
CREATE TABLE pedidos (
    id BIGINT PRIMARY KEY,
    usuario_id BIGINT,
    quantidade INTEGER,
    valor_total NUMERIC(38,2),
    data_pedido TIMESTAMP,
    status VARCHAR(255)
);

-- Relacionamento Pedido-Produto
CREATE TABLE pedido_produtos (
    pedido_id BIGINT NOT NULL,
    produto_id BIGINT NOT NULL
);
```

---

## 🎨 Dashboard Web Interativo

### 🌟 **Características do Dashboard**

Criamos uma **interface web completa** que transforma nossa API em uma experiência visual e interativa:

- **🎨 Design Moderno** - Interface com gradientes e animações CSS
- **📱 Responsivo** - Funciona perfeitamente em desktop e mobile
- **🔍 Monitoramento** - Status da API em tempo real com indicador visual
- **📋 Formulários Intuitivos** - Campos organizados e validação visual
- **🎯 Navegação por Abas** - Organização clara por funcionalidade
- **📊 Respostas Visuais** - JSON formatado com cores para sucesso/erro

### 🚀 **Como Acessar**

1. **Inicie a aplicação Spring Boot**
   ```bash
   mvn spring-boot:run
   ```

2. **Abra o navegador e acesse:**
   ```
   http://localhost:8080/index.html
   ```

3. **Explore as funcionalidades:**
   - 🏠 **Home** - Visão geral e navegação
   - 👥 **Usuários** - CRUD completo de usuários
   - 📦 **Produtos** - CRUD completo de produtos
   - 🛒 **Pedidos** - CRUD completo de pedidos

### 🎯 **Funcionalidades do Dashboard**

#### **👥 Gerenciamento de Usuários**
- Formulário para criar usuários
- Botão para listar todos os usuários
- Resposta visual em tempo real
- Validação de campos obrigatórios

#### **📦 Gerenciamento de Produtos**
- Formulário completo para produtos
- Controle de preço, estoque e categoria
- Listagem visual de todos os produtos
- Interface intuitiva para operações CRUD

#### **🛒 Gerenciamento de Pedidos**
- Criação de pedidos com relacionamentos
- Seleção de usuário e produtos
- Cálculo de valores e quantidades
- Status visual dos pedidos

### 🔧 **Tecnologias do Frontend**

- **HTML5** - Estrutura semântica
- **CSS3** - Estilos modernos com gradientes e animações
- **JavaScript ES6+** - Lógica interativa e comunicação com API
- **Fetch API** - Comunicação assíncrona com o backend
- **CSS Grid & Flexbox** - Layout responsivo e moderno

---

## 💡 Exemplos de Uso

### 👥 **Criar Usuário**

```bash
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Silva",
    "email": "joao@email.com",
    "senha": "123456",
    "telefone": "11999999999"
  }'
```

**Resposta:**
```json
{
  "id": 1,
  "nome": "João Silva",
  "email": "joao@email.com",
  "senha": "123456",
  "telefone": "11999999999"
}
```

### 📦 **Criar Produto**

```bash
curl -X POST http://localhost:8080/api/produtos \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Notebook Dell",
    "descricao": "Notebook i5 8GB 256GB SSD",
    "preco": 2999.99,
    "quantidadeEstoque": 10,
    "categoria": "Informática"
  }'
```

### 🛒 **Criar Pedido**

```bash
curl -X POST http://localhost:8080/api/pedidos \
  -H "Content-Type: application/json" \
  -d '{
    "usuarioId": 1,
    "produtoIds": [1],
    "quantidade": 2,
    "valorTotal": 5999.98
  }'
```

---

## 🔧 Troubleshooting

### ❌ **Problemas Comuns**

#### 1. **Porta 8080 já em uso**
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8080
kill -9 <PID>
```

#### 2. **Erro de conexão com banco**
```bash
# Remover banco antigo
rm database.db

# Reiniciar aplicação
mvn spring-boot:run
```

#### 3. **Erro de compilação Java**
```bash
# Verificar versão Java
java -version

# Deve ser Java 17 ou superior
```

#### 4. **Dependências Maven**
```bash
# Limpar e baixar dependências
mvn clean install
```

### 📝 **Logs Importantes**

- **Inicialização:** `Started SpringBootCrudApplication in X seconds`
- **Banco:** `HikariPool-1 - Start completed`
- **Endpoints:** `Mapped to [Controller]#[Method]`

---

## 🎓 **O que Aprendemos**

### 🚀 **Spring Boot**
- **Framework** que simplifica desenvolvimento Java
- **Auto-configuração** inteligente
- **Starter POMs** para dependências comuns
- **Embedded servers** (Tomcat, Jetty, Undertow)

### 🗄️ **JPA/Hibernate**
- **ORM** para mapear objetos Java para tabelas
- **Repository Pattern** para acesso a dados
- **Transações** automáticas
- **Mapeamento** de relacionamentos

### 🌐 **REST API**
- **Endpoints** padronizados
- **HTTP Methods** apropriados
- **Status Codes** corretos
- **JSON** para troca de dados

### 🏗️ **Arquitetura**
- **Separação de responsabilidades**
- **Injeção de dependências**
- **Padrões de projeto** (DTO, Repository)
- **Tratamento de erros**

---

## 🔮 **Próximos Passos**

### 🚀 **Melhorias Sugeridas**

1. **🔐 Autenticação e Autorização**
   - JWT tokens
   - Spring Security
   - Roles e permissões

2. **📊 Validação de Dados**
   - Bean Validation
   - Mensagens personalizadas
   - Validação customizada

3. **📝 Documentação da API**
   - Swagger/OpenAPI
   - Postman Collections
   - Exemplos de uso

4. **🧪 Testes**
   - Testes unitários
   - Testes de integração
   - Testes de API

5. **📈 Monitoramento**
   - Actuator endpoints
   - Métricas personalizadas
   - Health checks avançados

---

## 📞 **Suporte**

### 🐛 **Reportar Problemas**
- Crie uma **issue** no repositório
- Inclua **logs de erro**
- Descreva **passos para reproduzir**

### 💡 **Contribuições**
- **Fork** o projeto
- Crie uma **branch** para sua feature
- Faça **commit** das mudanças
- Abra um **Pull Request**

---

## 📄 **Licença**

Este projeto está sob a licença **MIT**. Veja o arquivo `LICENSE` para mais detalhes.

---

## 🙏 **Agradecimentos**

- **Spring Team** pelo framework incrível
- **Hibernate** pela implementação JPA
- **SQLite** pelo banco simples e eficiente
- **Comunidade Java** pelo suporte contínuo

---
