# Product Inventory Concurrency Lab

A small Spring Boot REST application for practicing product inventory updates. The `Product` entity includes a JPA `@Version` field as a foundation for an optimistic-locking lab; this Lab 0 purchase flow does not add custom locking, retries, or concurrency handling.

## Prerequisites

- Java 17
- Maven 3.6.3 or later
- MySQL 8

## Configure MySQL

Create a MySQL user with permission to create/use the `inventory_lab` database, or use an existing local development account. Edit `src/main/resources/application.yml` or set the following environment variables:

- `DB_URL` (defaults to `jdbc:mysql://localhost:3306/inventory_lab?...`)
- `DB_USERNAME` (defaults to `root`)
- `DB_PASSWORD` (defaults to an empty password)

Run the schema and sample data script from this project directory:

```shell
mysql -u root -p < database.sql
```

Change `root` to your MySQL username if needed. The script creates the database and table and inserts or resets the three sample products.

## Build and start

Run the tests and package the application:

```shell
mvn clean test
```

Start the application:

```shell
mvn spring-boot:run
```

The API listens on port `8080`. Hibernate validates the existing schema at startup; it does not create or modify tables.

## API

### Get all products

```http
GET http://localhost:8080/api/products
```

Example response:

```json
[
  {"id":101,"name":"Laptop","availableStock":10,"version":0},
  {"id":102,"name":"Mobile","availableStock":20,"version":0},
  {"id":103,"name":"Keyboard","availableStock":15,"version":0}
]
```

### Get a product by ID

```http
GET http://localhost:8080/api/products/101
```

Example response:

```json
{"id":101,"name":"Laptop","availableStock":10,"version":0}
```

### Purchase a product

```http
POST http://localhost:8080/api/products/101/purchase?quantity=2
```

Example response:

```json
{"id":101,"name":"Laptop","availableStock":8,"version":0}
```

Quantities must be greater than zero. A missing product returns `404`, insufficient stock returns `409`, invalid quantities return `400`, and unexpected errors return `500`, each with a JSON `error` message.
