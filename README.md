# Spring Boot Essentials

API REST de produtos feita com Java e Spring Boot, para estudo.

## Tecnologias
Java, Spring Boot, Lombok, Maven e Swagger (springdoc)

## Como rodar
Execute a classe `SpringBootEssentialsApplication` na sua IDE.

Swagger: http://localhost:8080/swagger-ui/index.html

## Endpoints
| Método | Rota | Descrição |
|---|---|---|
| GET | /v1/produtos | Lista os produtos |
| POST | /v1/produtos | Cria um produto |
| PUT | /v1/produtos/{id} | Atualiza um produto |
| DELETE | /v1/produtos/{id} | Remove um produto |

## Exemplo de corpo (POST e PUT)
```json
{ "nome": "Notebook", "preco": 4000, "quantidade": 2 }
```

Os dados ficam em memória e são perdidos ao reiniciar a aplicação.

## Documentação
![Swagger UI](docs/swagger.png)