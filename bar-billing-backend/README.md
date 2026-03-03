# Bar Billing Backend (Standalone)

This is a separate backend project so your existing CropConnect backend remains unaffected.

## Roles via header
Use `X-USER-ROLE` header with one of:
- `WAITER`
- `MANAGER`
- `ADMIN`

## APIs
- `GET /products/menu` (WAITER/MANAGER/ADMIN)
- `GET /products/inventory` (MANAGER/ADMIN)
- `POST /products` (MANAGER/ADMIN)
- `PUT /products/{id}/stock` (MANAGER/ADMIN)
- `POST /orders` (WAITER/MANAGER/ADMIN)
- `GET /orders` (MANAGER/ADMIN)
- `GET /stats?range=weekly|monthly` (MANAGER/ADMIN)
- `GET /stats/download?range=weekly|monthly` (MANAGER/ADMIN)

## Run
```bash
cd bar-billing-backend
mvn spring-boot:run
```
