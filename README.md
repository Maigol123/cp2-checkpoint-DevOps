cat > ~/checkpoint/README.md << 'EOF'
CP2 - Cloud Computing & DevOps - FIAP

Aluno
- Nome: Miguel Henrique Oliveira Dias
- RM: RM565492
- Turma: 2TDSPW-2026

Descrição
Aplicação Java/Spring Boot com CRUD completo conectada a dois containers MySQL rodando em uma VM Ubuntu na Azure.


- Interface Web: http://20.62.126.252

Tecnologias
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- MySQL 8.0
- Docker / Docker Compose
- Maven

Containers Docker
| Container | Banco | Porta |

| mysql-db1 | db_alunos | 3306 |
| mysql-db2 | db_produtos | 3307 |

Endpoints — Alunos
| Método | Endpoint | Descrição |

| GET | http://20.62.126.252/alunos | Lista todos os alunos |
| GET | http://20.62.126.252/alunos/{id} | Busca aluno por ID |
| POST | http://20.62.126.252/alunos | Cria novo aluno |
| PUT | http://20.62.126.252/alunos/{id} | Atualiza aluno |
| DELETE | http://20.62.126.252/alunos/{id} | Deleta aluno |

## Endpoints — Produtos
| Método | Endpoint | Descrição |

| GET | http://20.62.126.252/produtos | Lista todos os produtos |
| GET | http://20.62.126.252/produtos/{id} | Busca produto por ID |
| POST | http://20.62.126.252/produtos | Cria novo produto |
| PUT | http://20.62.126.252/produtos/{id} | Atualiza produto |
| DELETE | http://20.62.126.252/produtos/{id} | Deleta produto |

Exemplos de Requisição

POST /alunos
```json
{
    "nome": "Miguel Silva",
    "email": "miguel@fiap.com.br",
    "rm": "RM565492"
}
```

 POST /produtos
```json
{
    "nome": "Notebook FIAP",
    "preco": 3500.00,
    "estoque": 10
}
```

 Como executar localmente
```bash
# Subir containers MySQL
docker-compose up -d

# Rodar aplicação
./mvnw spring-boot:run
```
EOF
