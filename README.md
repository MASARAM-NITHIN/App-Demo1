# LaptopHub - Online Laptop Shopping System

LaptopHub is a full-stack laptop shopping portfolio application with a React + Bootstrap storefront and a Spring Boot 3 / Java 21 REST API secured with JWT authentication.

## Features

- JWT register, login, profile, change password, BCrypt password storage, role-based admin routes.
- Product catalog with search, sorting, pagination, specifications, discounts, stock, ratings, and image URLs.
- Cart, wishlist, mock checkout, order tracking, reviews, and admin status updates.
- Admin dashboard metrics for products, users, orders, revenue, pending orders, and out-of-stock products.
- Responsive Bootstrap 5 UI with sticky navbar, hero banner, product cards, cart, login/register, 404, and admin dashboard.
- MySQL schema/seed script with 50 realistic laptop products.

## Structure

```text
backend/   Spring Boot MVC API: controller, service, repository, entity, dto, config, security, jwt, exception
frontend/  React app with React Router, Axios, Context API, Bootstrap 5
database/  MySQL schema and sample data
postman/   API collection
```


## Preview

- Static visual mockup: open `docs/preview.svg` in a browser or image viewer.
- Dependency-light HTML preview: open `frontend/preview.html` directly in a browser to see the storefront and dashboard layout before running the full React/Spring Boot stack.

## Backend Setup

1. Install Java 21, Maven, and MySQL.
2. Create/update MySQL credentials in `backend/src/main/resources/application.properties`.
3. Run the API:

```bash
cd backend
mvn spring-boot:run
```

The API starts on `http://localhost:8080`.

## Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

The UI starts on `http://localhost:5173`.

## Database

Import seed data after the application creates tables:

```bash
mysql -u root -p < database/schema.sql
```

> Replace the demo admin BCrypt hash with a known BCrypt password before production use.

## API Documentation

- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/auth/profile`
- `PUT /api/auth/change-password`
- `GET /api/products`
- `GET /api/products/{id}`
- `POST /api/admin/products`
- `PUT /api/admin/products/{id}`
- `DELETE /api/admin/products/{id}`
- `GET /api/admin/users`
- `DELETE /api/admin/users/{id}`
- `PUT /api/admin/users/status`
- `GET /api/cart`
- `POST /api/cart/add`
- `PUT /api/cart/update`
- `DELETE /api/cart/remove`
- `POST /api/wishlist/add`
- `DELETE /api/wishlist/remove`
- `POST /api/orders`
- `GET /api/orders`
- `PUT /api/admin/orders/{id}`
- `POST /api/reviews`
- `GET /api/reviews/{productId}`

## Production Notes

Use strong JWT secrets, HTTPS, strict CORS origins, external object storage for uploads, real payment provider integration, and managed MySQL backups before production deployment.
