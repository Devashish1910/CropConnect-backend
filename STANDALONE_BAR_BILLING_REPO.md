# Standalone Bar Billing Repository

As requested, the Bar Billing app is in a **separate repository** (not inside CropConnect):

- `/workspace/BarBilling-backend`

## What is added there
- Role-based APIs (`X-USER-ROLE`: `WAITER`, `MANAGER`, `ADMIN`)
- Product menu/inventory APIs
- Order APIs with inventory auto-deduction
- Weekly/monthly sales stats + CSV download
- Swagger/OpenAPI docs

## Swagger
After startup:
- Swagger UI: `http://localhost:8081/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8081/v3/api-docs`

## Run commands
```bash
cd /workspace/BarBilling-backend
mvn spring-boot:run
```

## End-to-end testing flow (step-by-step)
1. Start app and open Swagger.
2. Add product as manager/admin (`POST /products`).
3. Check inventory (`GET /products/inventory`).
4. Check waiter menu (`GET /products/menu`).
5. Create order from waiter (`POST /orders`) with product IDs and quantity.
6. Re-check inventory to confirm stock deduction.
7. List all orders as manager/admin (`GET /orders`).
8. Get stats (`GET /stats?range=weekly` / `monthly`).
9. Download CSV report (`GET /stats/download?range=monthly`).

## Minimum before selling to a real bar owner
Current project is a good MVP demo, but **not fully production-ready** yet. Before charging money, add:
- Real authentication (JWT/session), not only role header
- User management (owner/manager/waiter accounts)
- Invoice/tax/GST-compliant bill generation
- Payment integration + reconciliation
- Audit logs and refund/cancel flows
- Data backup/restore and monitoring
- Automated tests (unit + integration)
- Deployment, SSL, domain, uptime monitoring, and support process
