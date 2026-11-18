# Desafio Itaú

Teste técnico de vaga do Itaú, desenvolvido durante as aulas e adaptado com a minha própria implementação.

## 📋 Descrição

Aplicação Spring Boot que gerencia transações financeiras e fornece estatísticas sobre elas. Permite adicionar transações, consultar estatísticas e deletar todas as transações.

## 🔧 Pré-requisitos

- Java 17 ou superior (ajuste para a versão que você usa)
- Maven 3.6+ ou o Maven Wrapper incluído no projeto (`mvnw` ou `mvnw.cmd`)
- Git (para clonar o repositório)

Verificando as instalações:

```bash
java -version
mvn -version
```

## 🏗️ Como buildar

Com o Maven Wrapper (recomendado):

```bash
# Linux/macOS
./mvnw clean install

# Windows
mvnw.cmd clean install
```

Sem executar os testes:

```bash
./mvnw clean install -DskipTests
```

## 🚀 Como rodar

Com Maven:

```bash
./mvnw spring-boot:run
```

Com o JAR gerado:

```bash
java -jar target/desafioItau-0.0.1-SNAPSHOT.jar
```

A aplicação fica disponível em `http://localhost:8080`.

## 🧪 Como testar

```bash
./mvnw test
```

Teste específico:

```bash
./mvnw test -Dtest=TransacaoControllerTest
```

Relatórios de teste em `target/surefire-reports/`.

## 📡 Endpoints da API

### Transações

**POST /transacao** — adiciona uma nova transação.

```bash
curl -X POST http://localhost:8080/transacao \
  -H "Content-Type: application/json" \
  -d '{
    "valor": 100.50,
    "dataHora": "2024-01-15T10:30:00Z"
  }'
```

Respostas:

- `201 Created`: transação criada com sucesso
- `422 Unprocessable Entity`: transação rejeitada pelas regras de negócio
- `400 Bad Request`: requisição inválida ou erro inesperado

**DELETE /transacao** — deleta todas as transações armazenadas.

```bash
curl -X DELETE http://localhost:8080/transacao
```

Resposta: `200 OK`

### Estatísticas

**GET /estatistica** — retorna as estatísticas das transações dos últimos N segundos (configurável).

```bash
curl http://localhost:8080/estatistica
```

Exemplo de resposta:

```json
{
  "soma": 100.50,
  "min": 100.50,
  "max": 100.50,
  "media": 100.50,
  "quantidade": 1
}
```

## 📖 Documentação (Swagger)

Com a aplicação rodando, a documentação interativa fica em:

`http://localhost:8080/swagger-ui/index.html`

## ⚙️ Configuração

As configurações ficam em `src/main/resources/application.properties`:

```properties
# ajuste para o nome real da sua propriedade (classe EstatisticaProperties)
estatistica.segundos=60
```

Esse valor define quantos segundos no passado são considerados no cálculo das estatísticas.

## 🛠️ Tecnologias utilizadas

- Spring Boot
- Java 17
- Maven
- Bean Validation (`@Valid`)
- Swagger / OpenAPI
- JUnit 5 e Mockito
- JaCoCo (cobertura de testes)

## 📁 Estrutura do projeto

```
desafioItau/
├── src/
│   ├── main/
│   │   ├── java/com/desafios/desafioItau/
│   │   │   ├── config/        # SwaggerConfig
│   │   │   ├── controller/    # TransacaoController, EstatisticaController
│   │   │   ├── docs/          # Interfaces de documentação dos controllers
│   │   │   ├── dto/           # Objetos de requisição e resposta
│   │   │   ├── exceptions/    # ExceptionGlobalHandler
│   │   │   ├── mapper/        # Conversão entre DTOs e models
│   │   │   ├── model/         # Transacao, Estatistica
│   │   │   ├── repository/    # TransacaoRepository
│   │   │   ├── service/       # TransacaoService
│   │   │   ├── DesafioItauApplication.java
│   │   │   └── EstatisticaProperties.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/              # Testes unitários
├── pom.xml
└── README.md
```

## 🐛 Solução de problemas

**"Java version not found"**: instale o Java 17 e configure no PATH.

**"Port 8080 already in use"**: pare a aplicação que usa a porta ou altere em `application.properties`:

```properties
server.port=8081
```

**Erro ao executar `./mvnw`**: dê permissão de execução:

```bash
chmod +x mvnw
```

## 📝 Notas

- As transações são armazenadas **em memória** (sem banco de dados).
- As estatísticas consideram apenas transações dos últimos N segundos.
- Ao reiniciar a aplicação, todas as transações são perdidas.

## 📄 Licença

Projeto desenvolvido para fins de estudo e teste técnico.