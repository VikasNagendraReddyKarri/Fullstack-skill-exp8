# Product Search E-commerce Application

A Spring Boot REST API application for searching and filtering products by category, price, and other criteria.

## Features

✅ Product Entity with JPA annotations
✅ Spring Data JPA Repository with custom queries
✅ Derived Query Methods (findByCategory, findByPriceBetween)
✅ JPQL Queries using @Query annotation
✅ Category Search API
✅ Price Range Filter API
✅ Sorting by Price API
✅ Expensive Product Search API
✅ H2 In-Memory Database
✅ REST Controller with multiple endpoints

## Project Structure

```
productsearch
├── pom.xml
├── README.md
├── .gitignore
└── src
    ├── main
    │   ├── java/com/ecommerce/productsearch
    │   │   ├── ProductsearchApplication.java
    │   │   ├── controller
    │   │   │   └── ProductController.java
    │   │   ├── model
    │   │   │   └── Product.java
    │   │   └── repository
    │   │       └── ProductRepository.java
    │   └── resources
    │       └── application.properties
    └── test
        └── java
```

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- VS Code (optional, for development)

## Getting Started

### 1. Clone or Create the Project

Navigate to the project directory:
```bash
cd productsearch
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The server will start on: `http://localhost:8080`

## API Endpoints

### 1. Insert Sample Products
```
POST http://localhost:8080/products/add
Response: "Sample products added"
```

### 2. Search by Category
```
GET http://localhost:8080/products/category/{category}
Example: http://localhost:8080/products/category/Electronics
```

### 3. Filter by Price Range
```
GET http://localhost:8080/products/filter?min=1000&max=10000
```

### 4. Get Products Sorted by Price
```
GET http://localhost:8080/products/sorted
Returns products in ascending order by price
```

### 5. Find Expensive Products
```
GET http://localhost:8080/products/expensive/{price}
Example: http://localhost:8080/products/expensive/20000
Returns products with price greater than specified value
```

## Sample Data

The following products are inserted when calling `/products/add`:

| ID | Name | Category | Price |
|----|------|----------|-------|
| 1 | Laptop | Electronics | 70,000 |
| 2 | Mobile | Electronics | 20,000 |
| 3 | Shoes | Fashion | 3,000 |
| 4 | Watch | Fashion | 5,000 |
| 5 | Refrigerator | Home | 45,000 |

## Test Cases

Try these URLs in your browser or Postman:

| Case | URL |
|------|-----|
| Electronics | http://localhost:8080/products/category/Electronics |
| Fashion | http://localhost:8080/products/category/Fashion |
| Price range 2000-10000 | http://localhost:8080/products/filter?min=2000&max=10000 |
| Sorted products | http://localhost:8080/products/sorted |
| Expensive (>30000) | http://localhost:8080/products/expensive/30000 |

## Database

This project uses H2 in-memory database with the following configuration:

- **URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (blank)
- **Console**: Enabled at `http://localhost:8080/h2-console`

Tables are automatically created on application startup using JPA DDL.

## Technology Stack

- **Spring Boot**: 3.2.0
- **Java**: 17
- **Spring Data JPA**: Latest
- **H2 Database**: Latest
- **Lombok**: For reducing boilerplate code
- **Maven**: Build tool

## License

This project is open-source and available for educational purposes.
