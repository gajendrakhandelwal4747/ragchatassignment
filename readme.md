```
# RAG Chat Storage - Spring Boot


A simple backend microservice to store chat sessions and messages for a RAG-based chatbot.


## Features
- Create/read/update/delete chat sessions
- Add and list chat messages
- API key auth via `X-API-KEY` header
- Rate limiting via Bucket4j
- Swagger/OpenAPI UI at `/swagger-ui.html`
- Dockerized with docker-compose example (Postgres + pgAdmin)


## Quickstart (local)
1. Copy project into IntelliJ as a Maven project.
2. Create `.env` from `.env.example` or set env variables.
3. Run Postgres locally (or use `docker-compose up -d`).
4. Build and run:


```bash
mvn clean package -DskipTests
java -jar target/rag-chat-storage-0.0.1-SNAPSHOT.jar
```


## Usage
- Provide `X-API-KEY` header with the value from `API_KEY` env variable.
- Swagger UI: `http://localhost:8080/swagger-ui.html`


## Notes
- This is a starter template and can be hardened further for production.
- Add migrations, monitoring, authentication, and storage encryption as needed.
```