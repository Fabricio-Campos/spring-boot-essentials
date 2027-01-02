# Spring Boot Essentials

API REST para gestão de academia (alunos, avaliações físicas, exercícios e treinos), feita para estudo.

## Tecnologias
Java 25, Spring Boot 4, Spring Data JPA, MySQL, Bean Validation, Lombok, Maven e Swagger (springdoc)

## Como rodar
1. Tenha o MySQL rodando em `localhost:3306`. O banco `gym` é criado automaticamente.
2. Defina as variáveis de ambiente `DATABASE_USERNAME` e `DATABASE_PASSWORD`.
3. Execute a classe `SpringBootEssentialsApplication`.

Swagger: http://localhost:8080/swagger-ui/index.html

## Endpoints
| Método | Rota | Descrição |
|---|---|---|
| POST | /v1/alunos | Cadastra um aluno |
| GET | /v1/alunos/{alunoId}/avaliacao | Busca a avaliação física do aluno |
| DELETE | /v1/alunos/{alunoId} | Remove o aluno, seus treinos e sua avaliação |
| POST | /v1/avaliacoes | Cadastra uma avaliação física |
| GET | /v1/avaliacoes | Lista as avaliações |
| GET | /v1/avaliacoes/page/{page}/size/{size} | Lista as avaliações com paginação (começa na página 0) |
| POST | /v1/exercicios | Cadastra um exercício |
| GET | /v1/exercicios | Lista os exercícios |
| GET | /v1/exercicios/grupos/{grupoMuscular} | Filtra por grupo muscular |
| POST | /v1/treinos | Cria um treino para um aluno |

## Exemplos de corpo

Aluno:
```json
{ "nome": "Maria Silva", "email": "maria@exemplo.com" }
```

Avaliação física:
```json
{ "alunoId": 1, "peso": 65.5, "altura": 1.68, "porcentagemGorduraCorporal": 22.4 }
```

Exercício:
```json
{ "nome": "Supino reto", "grupoMuscular": "Peito" }
```

Treino:
```json
{ "alunoId": 1, "nome": "Treino A", "exerciciosIds": [1, 2] }
```

## Documentação
![Swagger UI](docs/swagger-academia.png)