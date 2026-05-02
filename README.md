# IGA Identity Governance Lab

API Spring Boot para demonstrar fluxos básicos de Identity Governance and Administration (IGA): Joiner, Mover, Leaver, auditoria, business roles, access assignments e access requests com aprovação ou rejeição.

## Stack

- Java 25
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Bean Validation
- H2 Database
- Spring Security liberando os endpoints para uso em laboratório

## Como executar

```bash
./mvnw spring-boot:run
```

Endpoints principais:

- API: `http://localhost:8080`
- H2 Console: `http://localhost:8080/h2-console`
- Health check: `GET /actuator/health`

## Fluxos implementados

### Joiner

Cria uma identidade com status `PENDING`.

```http
POST /api/identities/joiner
```

```json
{
  "fullName": "Valkiria Santos",
  "email": "valkiria.santos@example.com",
  "username": "valkiria.santos",
  "department": "Finance",
  "jobTitle": "Financial Analyst",
  "managerUsername": "ana.manager"
}
```

### Aprovar Joiner

Ativa a identidade pendente.

```http
POST /api/identities/{id}/approve-joiner
```

```json
{
  "approverUsername": "ana.manager",
  "comment": "Approved by manager"
}
```

### Mover

Atualiza departamento, cargo e gestor de uma identidade ativa.

```http
POST /api/identities/{id}/move
```

```json
{
  "department": "IT",
  "jobTitle": "IT Support Analyst",
  "managerUsername": "bruno.manager",
  "actorUsername": "hr.admin",
  "comment": "Moved from Finance to IT"
}
```

### Leaver

Termina a identidade e revoga os acessos ativos.

```http
POST /api/identities/{id}/leaver
```

```json
{
  "actorUsername": "hr.admin",
  "comment": "Employee left the company"
}
```

## Business Roles

Cria e lista papéis de negócio.

```http
POST /api/business-roles
GET  /api/business-roles
```

```json
{
  "name": "FINANCE_VIEWER",
  "description": "Can view finance information",
  "actorUsername": "iga.admin"
}
```

Exemplos de roles para o laboratório:

- `FINANCE_VIEWER`
- `FINANCE_APPROVER`
- `IT_SUPPORT`
- `HR_ANALYST`

## Access Assignments

Concede, revoga e consulta acessos de uma identidade.

```http
POST /api/access-assignments
POST /api/access-assignments/{id}/revoke
GET  /api/access-assignments
GET  /api/identities/{identityId}/access-assignments
```

```json
{
  "identityId": 1,
  "businessRoleId": 1,
  "assignedBy": "iga.admin"
}
```

## Access Requests

Fluxo de solicitação de acesso com aprovação ou rejeição. Ao aprovar, o sistema cria automaticamente um `AccessAssignment`.

```http
POST /api/access-requests
POST /api/access-requests/{id}/approve
POST /api/access-requests/{id}/reject
GET  /api/access-requests
```

Criar solicitação:

```json
{
  "identityId": 1,
  "businessRoleId": 1,
  "requesterUsername": "valkiria.santos",
  "justification": "Need access for monthly close activities"
}
```

Aprovar ou rejeitar:

```json
{
  "approverUsername": "ana.manager",
  "decisionComment": "Approved for current responsibilities"
}
```

## Auditoria

Todos os eventos principais registram auditoria:

- Criação de Joiner
- Aprovação de Joiner
- Mover
- Leaver
- Criação de Business Role
- Concessão de acesso
- Revogação de acesso
- Criação de Access Request
- Aprovação ou rejeição de Access Request

```http
GET /api/audit-events
```

## Checklist de conclusão

- Joiner + aprovação
- Auditoria
- Mover
- Leaver com revogação de acessos
- Business Roles
- Access Assignments
- Access Request com aprovação/rejeição
- README com fluxo de demonstração
