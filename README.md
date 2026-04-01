# 📋 Controlador de Tarefas

> API REST para gerenciamento de tarefas construída com Java 17 e Spring Boot 3.

[![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)](https://openjdk.org/projects/jdk/17/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4-brightgreen?logo=springboot)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-Wrapper-blue?logo=apachemaven)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-lightgrey)](LICENSE)

---

## 📌 Sobre o Projeto

Aplicação web para gerenciar tarefas (CRUD completo) exposta via API REST. O projeto demonstra o uso de boas práticas de desenvolvimento back-end com o ecossistema Spring, incluindo separação de camadas, validação de entrada, tratamento centralizado de erros e configuração por perfis de ambiente.

---

## 🏗️ Arquitetura

```
src/main/java/
├── config/
│   └── SecurityConfig.java          # Spring Security 6 (lambda DSL)
├── controller/
│   └── TarefaController.java        # Endpoints REST (GET, POST, PUT, DELETE)
├── dto/
│   └── TarefaRequest.java           # DTO de entrada com validação
├── exception/
│   ├── GlobalExceptionHandler.java  # Tratamento centralizado de erros
│   └── TarefaNotFoundException.java # Exceção de domínio customizada
├── model/
│   └── Tarefa.java                  # Entidade JPA com Bean Validation
├── repository/
│   └── TarefaRepository.java        # Spring Data JPA
└── service/
    └── TarefaService.java           # Camada de regras de negócio
```

---

## ✨ Funcionalidades

- ✅ Listar todas as tarefas
- ✅ Buscar tarefa por ID
- ✅ Criar nova tarefa com validação de entrada
- ✅ Atualizar tarefa existente
- ✅ Deletar tarefa
- ✅ Respostas de erro estruturadas em JSON

---

## 🛠️ Tecnologias

| Tecnologia | Versão | Uso |
|---|---|---|
| Java | 17 | Linguagem |
| Spring Boot | 3.4 | Framework principal |
| Spring Web | — | API REST |
| Spring Data JPA | — | Persistência (ORM) |
| Spring Security | 6 | Segurança |
| Hibernate | — | Implementação JPA |
| Bean Validation | — | Validação de entrada |
| Lombok | — | Redução de boilerplate |
| H2 | — | Banco em memória (dev) |
| MySQL 8 | — | Banco de dados (produção) |
| Maven | Wrapper | Build e dependências |

---

## 🚀 Como Executar

### Pré-requisitos

- Java 17+
- Nada mais! (banco H2 embutido é usado por padrão)

### 1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/ControladorDeTarefas.git
cd ControladorDeTarefas/ControladordeTarefas
```

### 2. Execute a aplicação

```bash
./mvnw spring-boot:run
```

A API estará disponível em: **http://localhost:8080**

> 💡 O banco H2 é iniciado automaticamente em memória. Nenhuma instalação de banco de dados é necessária.

### Console H2 (opcional)

Acesse **http://localhost:8080/h2-console** com as credenciais:
- **JDBC URL:** `jdbc:h2:mem:controlador_db`
- **User:** `sa`
- **Password:** *(vazio)*

---

## 📡 Endpoints da API

Base URL: `http://localhost:8080/api/v1`

| Método | Endpoint | Descrição | Status |
|---|---|---|---|
| `GET` | `/tarefas` | Lista todas as tarefas | `200 OK` |
| `GET` | `/tarefas/{id}` | Busca tarefa por ID | `200 OK` |
| `POST` | `/tarefas` | Cria uma nova tarefa | `201 Created` |
| `PUT` | `/tarefas/{id}` | Atualiza uma tarefa | `200 OK` |
| `DELETE` | `/tarefas/{id}` | Remove uma tarefa | `204 No Content` |

### Exemplos com cURL

**Criar tarefa:**
```bash
curl -X POST http://localhost:8080/api/v1/tarefas \
  -H "Content-Type: application/json" \
  -d '{"descricao": "Estudar Spring Boot", "concluida": false}'
```

**Listar tarefas:**
```bash
curl http://localhost:8080/api/v1/tarefas
```

**Atualizar tarefa:**
```bash
curl -X PUT http://localhost:8080/api/v1/tarefas/1 \
  -H "Content-Type: application/json" \
  -d '{"descricao": "Estudar Spring Boot", "concluida": true}'
```

**Deletar tarefa:**
```bash
curl -X DELETE http://localhost:8080/api/v1/tarefas/1
```

---

## ⚙️ Perfis de Configuração

| Perfil | Banco | Ativação |
|---|---|---|
| `default` (dev) | H2 em memória | *(automático)* |
| `prod` | MySQL 8 | `--spring.profiles.active=prod` |

### Executando em produção com MySQL

Configure as variáveis de ambiente e ative o perfil `prod`:

```bash
export DB_USERNAME=seu_usuario
export DB_PASSWORD=sua_senha
export DB_URL=jdbc:mysql://localhost:3306/ControladorDeTarefas?useSSL=false&serverTimezone=UTC

./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```

---

## 📄 Licença

Distribuído sob a licença MIT. Veja [LICENSE](LICENSE) para mais detalhes.
