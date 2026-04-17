# dt_web2_1 — CRUD de Usuários

Aplicação **Spring Boot** com CRUD completo de usuários, utilizando **Hibernate** e **JpaRepository**.

## Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.4 |
| Spring Data JPA / Hibernate | (incluso no Boot) |
| Banco de dados | H2 (em memória) |
| Maven | 3.x |

## Endpoints da API

| Método | URL | Descrição |
|---|---|---|
| GET | `/usuarios` | Lista todos os usuários |
| GET | `/usuarios/{id}` | Busca um usuário por ID |
| POST | `/usuarios` | Cria um novo usuário |
| PUT | `/usuarios/{id}` | Atualiza um usuário existente |
| DELETE | `/usuarios/{id}` | Remove um usuário |

## Como executar

```bash
# Clonar o repositório
git clone https://github.com/jalesmonteiro/dt_web2_1.git
cd dt_web2_1

# Compilar e executar
mvn spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.

## Console H2

Durante o desenvolvimento, acesse o console do banco H2 em:
`http://localhost:8080/h2-console`

- **JDBC URL:** `jdbc:h2:mem:usuariosdb`
- **User:** `sa`
- **Password:** *(vazio)*

## Exemplos de uso

### Criar usuário
```bash
curl -X POST http://localhost:8080/usuarios \
  -H "Content-Type: application/json" \
  -d '{"nome":"João Silva","email":"joao@email.com","senha":"senha123"}'
```

### Listar usuários
```bash
curl http://localhost:8080/usuarios
```

### Buscar por ID
```bash
curl http://localhost:8080/usuarios/1
```

### Atualizar usuário
```bash
curl -X PUT http://localhost:8080/usuarios/1 \
  -H "Content-Type: application/json" \
  -d '{"nome":"João Atualizado","email":"joao.novo@email.com","senha":"novasenha"}'
```

### Deletar usuário
```bash
curl -X DELETE http://localhost:8080/usuarios/1
```

## Estrutura do projeto

```
src/
└── main/
    ├── java/com/example/usuarios/
    │   ├── UsuariosApplication.java       # Classe principal
    │   ├── entity/
    │   │   └── Usuario.java               # Entidade JPA (Hibernate)
    │   ├── repository/
    │   │   └── UsuarioRepository.java     # JpaRepository
    │   ├── service/
    │   │   └── UsuarioService.java        # Regras de negócio
    │   ├── controller/
    │   │   └── UsuarioController.java     # Endpoints REST
    │   └── exception/
    │       ├── GlobalExceptionHandler.java
    │       ├── UsuarioNaoEncontradoException.java
    │       └── EmailJaCadastradoException.java
    └── resources/
        └── application.properties         # Configurações
```
