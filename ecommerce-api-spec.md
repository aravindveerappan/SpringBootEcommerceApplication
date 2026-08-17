# E-Commerce Spring Boot API Specification

Base URL: `http://localhost:8080/api`

Entities: `User`, `Category`, `Product`, `Cart`, `CartItem`, `Order`, `OrderItem`, `Payment`

---

## 1. Auth Module

### 1.1 Register
`POST /auth/register`

**Request**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "Passw0rd!",
  "role": "CUSTOMER"
}
```

**Response `201 Created`**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "role": "CUSTOMER",
  "createdAt": "2026-08-14T10:00:00"
}
```

### 1.2 Login
`POST /auth/login`

**Request**
```json
{
  "email": "john@example.com",
  "password": "Passw0rd!"
}
```

**Response `200 OK`**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tokenType": "Bearer",
  "expiresIn": 3600,
  "user": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "CUSTOMER"
  }
}
```

**Error `401 Unauthorized`**
```json
{ "timestamp": "2026-08-14T10:01:00", "status": 401, "error": "Invalid credentials" }
```

---

## 2. User Module

### 2.1 Get current user
`GET /users/me` — header: `Authorization: Bearer <token>`

**Response `200 OK`**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "role": "CUSTOMER",
  "address": "12 MG Road, Bangalore"
}
```

### 2.2 Update user
`PUT /users/{id}`

**Request**
```json
{
  "name": "John A. Doe",
  "address": "45 Residency Road, Bangalore"
}
```

**Response `200 OK`**
```json
{
  "id": 1,
  "name": "John A. Doe",
  "email": "john@example.com",
  "address": "45 Residency Road, Bangalore"
}
```

### 2.3 List users (admin)
`GET /users?page=0&size=10`

**Response `200 OK`**
```json
{
  "content": [
    { "id": 1, "name": "John Doe", "email": "john@example.com", "role": "CUSTOMER" },
    { "id": 2, "name": "Admin User", "email": "admin@example.com", "role": "ADMIN" }
  ],
  "page": 0,
  "size": 10,
  "totalElements": 2,
  "totalPages": 1
}
```

### 2.4 Delete user (admin)
`DELETE /users/{id}` → **Response `204 No Content`**

---

## 3. Category Module

### 3.1 Create category
`POST /categories`

**Request**
```json
{ "name": "Electronics", "description": "Phones, laptops, accessories" }
```

**Response `201 Created`**
```json
{ "id": 1, "name": "Electronics", "description": "Phones, laptops, accessories" }
```

### 3.2 Get all categories
`GET /categories`

**Response `200 OK`**
```json
[
  { "id": 1, "name": "Electronics" },
  { "id": 2, "name": "Clothing" }
]
```

### 3.3 Get category by id
`GET /categories/{id}`

**Response `200 OK`**
```json
{ "id": 1, "name": "Electronics", "description": "Phones, laptops, accessories" }
```

### 3.4 Update category
`PUT /categories/{id}`

**Request**
```json
{ "name": "Electronics & Gadgets", "description": "Updated description" }
```

**Response `200 OK`**
```json
{ "id": 1, "name": "Electronics & Gadgets", "description": "Updated description" }
```

### 3.5 Delete category
`DELETE /categories/{id}` → **Response `204 No Content`**

---

## 4. Product Module

### 4.1 Create product (admin)
`POST /products`

**Request**
```json
{
  "name": "iPhone 15",
  "description": "128GB, Blue",
  "price": 799.99,
  "stock": 50,
  "categoryId": 1,
  "imageUrl": "https://cdn.example.com/iphone15.jpg"
}
```

**Response `201 Created`**
```json
{
  "id": 101,
  "name": "iPhone 15",
  "description": "128GB, Blue",
  "price": 799.99,
  "stock": 50,
  "category": { "id": 1, "name": "Electronics" },
  "imageUrl": "https://cdn.example.com/iphone15.jpg",
  "createdAt": "2026-08-14T10:10:00"
}
```

### 4.2 Get all products (paginated, filterable)
`GET /products?page=0&size=10&categoryId=1&sort=price,asc&search=iphone`

**Response `200 OK`**
```json
{
  "content": [
    {
      "id": 101,
      "name": "iPhone 15",
      "price": 799.99,
      "stock": 50,
      "category": { "id": 1, "name": "Electronics" }
    }
  ],
  "page": 0,
  "size": 10,
  "totalElements": 1,
  "totalPages": 1
}
```

### 4.3 Get product by id
`GET /products/{id}`

**Response `200 OK`**
```json
{
  "id": 101,
  "name": "iPhone 15",
  "description": "128GB, Blue",
  "price": 799.99,
  "stock": 50,
  "category": { "id": 1, "name": "Electronics" },
  "imageUrl": "https://cdn.example.com/iphone15.jpg"
}
```

**Error `404 Not Found`**
```json
{ "timestamp": "2026-08-14T10:12:00", "status": 404, "error": "Product not found with id 999" }
```

### 4.4 Update product (admin)
`PUT /products/{id}`

**Request**
```json
{
  "name": "iPhone 15",
  "price": 749.99,
  "stock": 40
}
```

**Response `200 OK`**
```json
{ "id": 101, "name": "iPhone 15", "price": 749.99, "stock": 40 }
```

### 4.5 Delete product (admin)
`DELETE /products/{id}` → **Response `204 No Content`**

---

## 5. Cart Module

### 5.1 Get current user's cart
`GET /cart`

**Response `200 OK`**
```json
{
  "id": 5,
  "userId": 1,
  "items": [
    {
      "id": 20,
      "product": { "id": 101, "name": "iPhone 15", "price": 799.99 },
      "quantity": 2,
      "subtotal": 1599.98
    }
  ],
  "totalAmount": 1599.98
}
```

### 5.2 Add item to cart
`POST /cart/items`

**Request**
```json
{ "productId": 101, "quantity": 1 }
```

**Response `201 Created`**
```json
{
  "id": 21,
  "product": { "id": 101, "name": "iPhone 15", "price": 799.99 },
  "quantity": 1,
  "subtotal": 799.99
}
```

### 5.3 Update cart item quantity
`PUT /cart/items/{itemId}`

**Request**
```json
{ "quantity": 3 }
```

**Response `200 OK`**
```json
{ "id": 21, "quantity": 3, "subtotal": 2399.97 }
```

### 5.4 Remove item from cart
`DELETE /cart/items/{itemId}` → **Response `204 No Content`**

### 5.5 Clear cart
`DELETE /cart` → **Response `204 No Content`**

---

## 6. Order Module

### 6.1 Place order (checkout)
`POST /orders`

**Request**
```json
{
  "shippingAddress": "45 Residency Road, Bangalore",
  "paymentMethod": "CARD"
}
```

**Response `201 Created`**
```json
{
  "id": 500,
  "userId": 1,
  "status": "PENDING",
  "items": [
    {
      "productId": 101,
      "productName": "iPhone 15",
      "quantity": 1,
      "price": 799.99
    }
  ],
  "totalAmount": 799.99,
  "shippingAddress": "45 Residency Road, Bangalore",
  "createdAt": "2026-08-14T10:20:00"
}
```

### 6.2 Get all orders (current user)
`GET /orders?page=0&size=10`

**Response `200 OK`**
```json
{
  "content": [
    { "id": 500, "status": "PENDING", "totalAmount": 799.99, "createdAt": "2026-08-14T10:20:00" }
  ],
  "page": 0,
  "size": 10,
  "totalElements": 1,
  "totalPages": 1
}
```

### 6.3 Get order by id
`GET /orders/{id}`

**Response `200 OK`**
```json
{
  "id": 500,
  "status": "PENDING",
  "items": [
    { "productId": 101, "productName": "iPhone 15", "quantity": 1, "price": 799.99 }
  ],
  "totalAmount": 799.99,
  "shippingAddress": "45 Residency Road, Bangalore"
}
```

### 6.4 Update order status (admin)
`PATCH /orders/{id}/status`

**Request**
```json
{ "status": "SHIPPED" }
```

**Response `200 OK`**
```json
{ "id": 500, "status": "SHIPPED", "updatedAt": "2026-08-14T12:00:00" }
```
Valid statuses: `PENDING`, `CONFIRMED`, `SHIPPED`, `DELIVERED`, `CANCELLED`

### 6.5 Cancel order
`PATCH /orders/{id}/cancel` → **Response `200 OK`**
```json
{ "id": 500, "status": "CANCELLED" }
```

---

## 7. Payment Module

### 7.1 Initiate payment
`POST /payments`

**Request**
```json
{ "orderId": 500, "method": "CARD", "amount": 799.99 }
```

**Response `201 Created`**
```json
{
  "id": 900,
  "orderId": 500,
  "amount": 799.99,
  "method": "CARD",
  "status": "SUCCESS",
  "transactionId": "TXN-20260814-001",
  "paidAt": "2026-08-14T10:21:00"
}
```

### 7.2 Get payment by order id
`GET /payments/order/{orderId}`

**Response `200 OK`**
```json
{
  "id": 900,
  "orderId": 500,
  "amount": 799.99,
  "status": "SUCCESS",
  "transactionId": "TXN-20260814-001"
}
```

---

## Common Error Format (all endpoints)

```json
{
  "timestamp": "2026-08-14T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed: price must be positive",
  "path": "/api/products"
}
```

| Status | Meaning |
|---|---|
| 200 | Success (GET/PUT/PATCH) |
| 201 | Resource created (POST) |
| 204 | Deleted, no content |
| 400 | Validation error |
| 401 | Unauthorized (missing/invalid token) |
| 403 | Forbidden (wrong role) |
| 404 | Resource not found |
| 409 | Conflict (e.g., duplicate email, insufficient stock) |
| 500 | Server error |

---

## Suggested Entity Relationships
- `User` 1—1 `Cart`; `Cart` 1—N `CartItem`; `CartItem` N—1 `Product`
- `Category` 1—N `Product`
- `User` 1—N `Order`; `Order` 1—N `OrderItem`; `Order` 1—1 `Payment`
- Use `@OneToMany`/`@ManyToOne` with `@JsonIgnore` or DTOs to avoid infinite recursion in JSON responses.
