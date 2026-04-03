# 🛍️ Produtos API

API REST para gerenciamento de produtos, desenvolvida com **Java** e **Spring Boot**.  
Permite criar, buscar, atualizar e excluir produtos através de endpoints HTTP.

---

## 🚀 Tecnologias

- **Java 21**
- **Spring Boot 3.5.13**
- **Spring Data JPA**
- **Spring Web (REST)**
- **H2 Database** (banco em memória para desenvolvimento)
- **Maven**

---

## 📋 Endpoints

| Método   | Rota                     | Descrição                  |
|----------|--------------------------|----------------------------|
| `POST`   | `/produtos`              | Cadastrar um novo produto  |
| `GET`    | `/produtos/{id}`         | Buscar produto por ID      |
| `GET`    | `/produtos?nome={nome}`  | Buscar produtos por nome   |
| `PUT`    | `/produtos/{id}`         | Atualizar produto por ID   |
| `DELETE` | `/produtos/{id}`         | Excluir produto por ID     |

---

## 📦 Exemplo de Requisições

### Cadastrar produto
```http
POST http://localhost:8080/produtos
Content-Type: application/json

{
  "nome": "Camiseta Azul",
  "descricao": "Camiseta de algodão azul tamanho M",
  "preco": 49.90
}
```

### Buscar por nome
```http
GET http://localhost:8080/produtos?nome=Camiseta
```

### Buscar por ID
```http
GET http://localhost:8080/produtos/{id}
```

### Atualizar produto
```http
PUT http://localhost:8080/produtos/{id}
Content-Type: application/json

{
  "nome": "Camiseta Vermelha",
  "descricao": "Camiseta de algodão vermelha tamanho G",
  "preco": 59.90
}
```

### Excluir produto
```http
DELETE http://localhost:8080/produtos/{id}
```

---

## ▶️ Como rodar localmente

### Pré-requisitos
- Java 21+
- Maven

### Passos

```bash
# 1. Clone o repositório
git clone https://github.com/seu-usuario/produtos-api.git

# 2. Acesse a pasta
cd produtos-api

# 3. Execute a aplicação
./mvnw spring-boot:run
```

A API estará disponível em: **http://localhost:8080**

> Ou abra o projeto no **IntelliJ IDEA** e rode a classe `ProdutosapiApplication.java` diretamente.

---

## 🗂️ Estrutura do Projeto

```
src/
└── main/
    └── java/
        └── io/github/luisfernandojv/produtosapi/
            ├── ProdutosapiApplication.java   # Classe principal
            ├── controller/
            │   └── ProdutoController.java    # Endpoints REST
            ├── model/
            │   └── Produto.java              # Entidade JPA
            └── repository/
                └── ProdutoRepository.java    # Acesso ao banco
```

---

## 🔗 Frontend

Interface web desenvolvida em React para consumir esta API:  
👉 [produtos-frontend](https://github.com/luisFernandoJv/produtos-frontend)

---

## 👨‍💻 Autor

Feito por **Luis Fernando** — [Linkedin](https://www.linkedin.com/in/luisfernando-eng)
