# Transaction Management (Declarative & Programmatic)

### Goal
Learn how to manage transactions in Spring Boot:
- Declarative (`@Transactional`)
- Programmatic (using `PlatformTransactionManager`)

---

### Key Concepts
? **Declarative Transactions** – handled automatically by Spring via `@Transactional`.  
? **Programmatic Transactions** – manually controlled commit/rollback using Transaction Manager.  
? **Rollback on Exceptions** – any runtime exception triggers rollback by default.

---

### Endpoints
```bash
POST /api/accounts/transfer?from=1&to=2&amount=1000
POST /api/accounts/programmatic-transfer?from=1&to=2&amount=6000
