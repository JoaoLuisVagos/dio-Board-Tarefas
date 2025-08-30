# Kanban Spring Boot

Projeto Spring Boot (REST API) para gerenciamento de boards/colunas/cards.

## Requisitos
- Java 17+
- Maven
- MySQL

## Configuração
Defina variáveis de ambiente (opcional, há defaults):
- DB_URL (ex: jdbc:mysql://localhost:3306/kanban)
- DB_USER (ex: root)
- DB_PASS (ex: senha)

As entidades são geradas automaticamente (spring.jpa.hibernate.ddl-auto=update).

## Endpoints principais
- POST /api/boards?name=Nome - cria board com colunas iniciais (Backlog, Done, Cancelled)
- GET /api/boards - lista boards
- DELETE /api/boards - apaga todos boards (cuidado)

- POST /api/cards?boardId=1&title=...&desc=... - cria card na coluna inicial
- POST /api/cards/{id}/move - move card para próxima coluna (respeita bloqueio)
- POST /api/cards/{id}/cancel - cancela card (vai para coluna de cancelamento)
- POST /api/cards/{id}/block?reason=... - bloqueia card com motivo
- POST /api/cards/{id}/unblock?reason=... - desbloqueia com motivo
- GET /api/cards/board/{boardId} - lista cards do board

## Build e execução
```bash
mvn clean package
java -jar target/kanban-spring-0.0.1-SNAPSHOT.jar
```

