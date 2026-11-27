# E-commerce Order Management – Spring Boot Microservices

A learning/portfolio starter built with Java 17, Spring Boot 3.3.5, Spring Cloud 2023.0.3, Maven, Eureka, Spring Cloud Gateway, Spring Data JPA and H2.

## Services and ports
- Discovery Server: `8761`
- API Gateway: `8080`
- Product Service: `8081`
- Inventory Service: `8082`
- Order Service: `8083`

Each service uses its own in-memory H2 database. Data is reset when that service restarts. This is a development starter, not production-ready. Order cancellation currently changes order status but does not restock inventory; distributed rollback, authentication, payment, messaging, DTO validation, centralized exception handling and automated tests are suitable next enhancements.

## Requirements
- JDK 17
- Maven 3.8+

## Run in Windows PowerShell
Open the project root folder. In separate terminals, run these commands in this order:

```powershell
mvn -pl discovery-server spring-boot:run
mvn -pl product-service spring-boot:run
mvn -pl inventory-service spring-boot:run
mvn -pl order-service spring-boot:run
mvn -pl api-gateway spring-boot:run
```

Open Eureka dashboard: `http://localhost:8761`

## Test APIs (use gateway port 8080)
Create a product:
```http
POST http://localhost:8080/api/products
Content-Type: application/json

{"name":"Keyboard","description":"Mechanical keyboard","price":2499.00}
```
Create stock for product ID 1:
```http
POST http://localhost:8080/api/inventory
Content-Type: application/json

{"productId":1,"quantity":20}
```
Create an order:
```http
POST http://localhost:8080/api/orders
Content-Type: application/json

{"productId":1,"quantity":2}
```
List orders: `GET http://localhost:8080/api/orders`
Get product: `GET http://localhost:8080/api/products/1`
Get inventory: `GET http://localhost:8080/api/inventory/1`
Cancel order: `PUT http://localhost:8080/api/orders/1/cancel`

## Build all modules
```powershell
mvn clean package
```

If the first Maven run fails while downloading dependencies, check internet/proxy settings and retry. The project source is provided; it has not been built in your local environment.
