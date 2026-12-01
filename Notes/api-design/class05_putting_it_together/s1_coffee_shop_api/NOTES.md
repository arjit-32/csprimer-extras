# Coffee Shop API (Capstone)

## 1. Requirements
- Customers browse drinks and place orders; staff manage the menu.
- Only logged-in users order; JSON over HTTPS.

## 2. Resources
- `drinks` (menu), `orders` (a customer's order with line items).

## 3. Endpoints
| Method | Path | Auth | Success |
| :--- | :--- | :--- | :--- |
| GET | `/v1/drinks?limit=&offset=` | no | 200 (paginated) |
| GET | `/v1/drinks/{id}` | no | 200 / 404 |
| POST | `/v1/drinks` | staff | 201 + `Location` |
| DELETE | `/v1/drinks/{id}` | staff | 204 |
| POST | `/v1/orders` | user | 201 |
| GET | `/v1/orders/{id}` | owner | 200 / 403 / 404 |

## 4. Errors
- One format everywhere: `application/problem+json` with `type`, `title`, `status`, `detail`.
- 400/422 validation, 401 no/bad token, 403 not allowed, 404 missing, 429 rate limited.

## 5. Auth
- `Authorization: Bearer <token>`; 401 if missing, 403 if the role is wrong.

## 6. Versioning
- Put the major version in the path (`/v1`); add fields freely, never remove or rename within a version.
- Deprecate with notice before retiring a version.

## 7. Gotchas
- Check ownership of each order, not just "is logged in".
- Cap `limit` (e.g. 100) so one call cannot dump the table.

Demo: `node CoffeeShopDemo.js`
