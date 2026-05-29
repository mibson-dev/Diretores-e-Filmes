# Locadora de Filmes — API REST (Projeto de Treinamento)

Projeto desenvolvido com fins educacionais para fixação e evolução de conceitos de **Spring Boot**, construído como continuação de estudos iniciados no projeto [https://github.com/mibson-dev/gerenciador-descontos-api](https://github.com/UnluckyZinn/gerenciador-descontos-api).

---

## Objetivo

Praticar e consolidar conceitos de desenvolvimento de APIs REST com Java e Spring Boot, com foco em organização em camadas, transferência de dados via DTOs e tratamento estruturado de exceções.

---

## O que foi aprendido neste projeto

Em comparação com o projeto anterior (`gerenciador-descontos-api`), este projeto introduziu e reforçou os seguintes conceitos:

### DTOs sem Lombok
No projeto anterior, os DTOs eram implementados com **Java Records** e **Lombok**, abstraindo construtores, getters e setters automaticamente. Neste projeto, os DTOs foram implementados **manualmente**, com:
- Construtor vazio (exigido pelo Spring para desserialização)
- Construtor completo
- Getters e setters explícitos

Isso reforça o entendimento do que o Lombok faz por baixo dos panos.

### Separação clara entre RequestDTO e ResponseDTO
Implementação explícita de dois tipos de DTO por entidade:
- **RequestDTO** — define o que o cliente pode enviar (sem `id`, sem dados internos)
- **ResponseDTO** — define o que a API devolve (controle sobre o que é exposto)

### Conversão manual entre DTO e Entidade no Service
O fluxo de conversão foi implementado manualmente no Service:
1. `RequestDTO` → `Entidade` (antes de salvar)
2. `Entidade` → `ResponseDTO` (antes de retornar)

### Relacionamento entre entidades com `@ManyToOne`
Mapeamento de relacionamento JPA entre `Filme` e `Diretor`, onde um diretor pode ter vários filmes e cada filme pertence a um único diretor.

### ErroResponse estruturado
Tratamento global de exceções com retorno de um objeto `ErroResponse` contendo `status`, `mensagem` e `timestamp`, em vez de uma `String` simples.

---

## Tecnologias

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven

---

## Estrutura do projeto

```
src/main/java/
├── controller/       → endpoints HTTP
├── services/         → regras de negócio
├── repositories/     → acesso ao banco
├── model/            → entidades JPA
├── DTOs/             → objetos de transferência de dados
└── exceptions/       → tratamento global de erros
```

---

## Como executar

1. Clone o repositório
2. Crie um banco PostgreSQL
3. Crie um arquivo `.env` na raiz com base no `.env.example`:
```
DB_URL=jdbc:postgresql://localhost:5432/nome_do_banco
DB_USERNAME=seu_usuario
DB_PASSWORD=sua_senha
```
4. Execute a aplicação pelo IntelliJ ou via Maven:
```bash
./mvnw spring-boot:run
```

---

## Endpoints

### Diretores
| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/diretores` | Lista todos os diretores |
| GET | `/diretores/{id}` | Busca diretor por ID |
| POST | `/diretores` | Cadastra um novo diretor |
| DELETE | `/diretores/{id}` | Remove um diretor |

### Filmes
| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/filmes` | Lista todos os filmes |
| GET | `/filmes/{id}` | Busca filme por ID |
| POST | `/filmes` | Cadastra um novo filme vinculado a um diretor |
| DELETE | `/filmes/{id}` | Remove um filme |

---

## Exemplos de requisição

### Cadastrar diretor
```json
POST /diretores
{
    "nome": "Akira Tanaka",
    "nacionalidade": "Japonesa"
}
```

### Cadastrar filme
```json
POST /filmes
{
    "titulo": "Horizonte Perdido",
    "anoDoLancamento": 2018,
    "genero": "Aventura",
    "diretor": {
        "id": 1
    }
}
```
