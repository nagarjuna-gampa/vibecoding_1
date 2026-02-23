# E-Commerce Product Service

A Spring Boot REST API microservice for managing products in an e-commerce platform. Built with Spring Boot, MongoDB, and Apache Kafka for event-driven communication.

## 🔹 Technical Stack

- **Java 17**: Modern Java version with latest features
- **Spring Boot 3.2.0**: Latest Spring Boot framework
- **Maven**: Build and dependency management
- **MongoDB**: NoSQL database for product storage
- **Apache Kafka**: Event-driven communication (optional)
- **Lombok**: Reducing boilerplate code
- **Spring Data MongoDB**: Repository abstraction layer

## 📁 Project Structure

```
ecommerce-product-service/
├── pom.xml                                      # Maven configuration
├── src/
│   └── main/
│       ├── java/com/ecommerce/product/
│       │   ├── EcommerceProductServiceApplication.java  # Application entry point
│       │   ├── controller/
│       │   │   └── ProductController.java      # REST API endpoints
│       │   ├── service/
│       │   │   ├── IProductService.java        # Service interface
│       │   │   ├── ProductService.java         # Service implementation
│       │   │   └── KafkaProducerService.java   # Kafka producer
│       │   ├── repository/
│       │   │   └── ProductRepository.java      # MongoDB repository
│       │   ├── entity/
│       │   │   └── Product.java                # Product entity
│       │   ├── dto/
│       │   │   ├── ProductDTO.java             # Product DTO
│       │   │   └── ProductPriceDTO.java        # Price DTO
│       │   ├── exception/
│       │   │   ├── ProductNotFoundException.java
│       │   │   ├── InvalidProductDataException.java
│       │   │   ├── ErrorResponse.java          # Error response model
│       │   │   └── GlobalExceptionHandler.java # Exception handling
│       │   └── config/
│       │       ├── KafkaProducerConfig.java    # Kafka configuration
│       │       └── MongoDBConfig.java          # MongoDB configuration
│       └── resources/
│           ├── application.properties          # Application configuration
│           └── logback.xml                     # Logging configuration
└── README.md                                    # This file
```

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.8+
- MongoDB (running on localhost:27017 by default)
- Apache Kafka (optional, running on localhost:9092 by default)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd ecommerce-product-service
   ```

2. **Install MongoDB**
   ```bash
   # Using Docker (recommended)
   docker run -d -p 27017:27017 --name mongodb mongo:latest
   ```

3. **Install Apache Kafka** (optional)
   ```bash
   # Using Docker Compose
   docker-compose up -d
   ```

4. **Build the project**
   ```bash
   mvn clean install
   ```

5. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

   Or run the JAR file:
   ```bash
   java -jar target/ecommerce-product-service-1.0.0.jar
   ```

The application will start on `http://localhost:8080`

## 📖 API Endpoints

### Product Management Endpoints

#### 1. **Fetch All Products**
```http
GET /api/v1/products
```
**Response:** 200 OK
```json
[
    {
        "id": "507f1f77bcf86cd799439011",
        "productName": "Laptop",
        "description": "High-performance laptop",
        "price": 1299.99,
        "stockQuantity": 50,
        "category": "Electronics",
        "sku": "LAPTOP001",
        "active": true,
        "createdAt": "2026-02-23T10:00:00",
        "updatedAt": "2026-02-23T10:00:00",
        "imageUrl": "https://example.com/laptop.jpg"
    }
]
```

#### 2. **Get Product by ID**
```http
GET /api/v1/products/{productId}
```
**Parameters:** productId (path)
**Response:** 200 OK

#### 3. **Fetch All Product Prices**
```http
GET /api/v1/products/prices/all
```
**Response:** 200 OK
```json
[
    {
        "id": "507f1f77bcf86cd799439011",
        "productName": "Laptop",
        "price": 1299.99,
        "stockQuantity": 50,
        "sku": "LAPTOP001"
    }
]
```

#### 4. **Get Product Price by ID**
```http
GET /api/v1/products/{productId}/price
```
**Response:** 200 OK

#### 5. **Get Active Products**
```http
GET /api/v1/products/active/all
```
**Response:** 200 OK

#### 6. **Get Products by Category**
```http
GET /api/v1/products/category/{category}
```
**Parameters:** category (path)
**Response:** 200 OK

#### 7. **Create Product**
```http
POST /api/v1/products
```
**Request Body:**
```json
{
    "productName": "Laptop",
    "description": "High-performance laptop",
    "price": 1299.99,
    "stockQuantity": 50,
    "category": "Electronics",
    "sku": "LAPTOP001",
    "imageUrl": "https://example.com/laptop.jpg"
}
```
**Response:** 201 Created

#### 8. **Update Product**
```http
PUT /api/v1/products/{productId}
```
**Request Body:** Same as Create (only required fields to be updated)
**Response:** 200 OK

#### 9. **Delete Product**
```http
DELETE /api/v1/products/{productId}
```
**Response:** 200 OK
```json
{
    "message": "Product deleted successfully with id: 507f1f77bcf86cd799439011"
}
```

## ⚙️ Configuration

### MongoDB Configuration

Edit `src/main/resources/application.properties`:
```properties
# Default MongoDB URI
spring.data.mongodb.uri=mongodb://localhost:27017/ecommerce_db

# Or specify individual properties
spring.data.mongodb.host=localhost
spring.data.mongodb.port=27017
spring.data.mongodb.database=ecommerce_db
```

### Kafka Configuration

```properties
# Kafka Bootstrap Servers
spring.kafka.bootstrap-servers=localhost:9092
kafka.bootstrap-servers=localhost:9092
```

### Application Port

```properties
server.port=8080
```

## 🏗️ Architecture

### Layered Architecture

The application follows a clean, layered architecture:

1. **Controller Layer** → Handles HTTP requests/responses
2. **Service Layer** → Contains business logic
3. **Repository Layer** → Database operations using Spring Data MongoDB
4. **Entity Layer** → Database models
5. **DTO Layer** → Data transfer objects for API contracts
6. **Exception Handling** → Centralized exception handling

### Design Patterns

- **Repository Pattern**: Using Spring Data MongoDB
- **Service Pattern**: Business logic separation
- **DTO Pattern**: API request/response abstraction
- **Producer Pattern**: Kafka event publishing

## 🔌 Event-Driven Communication (Kafka)

### Product Delete Event

When a product is deleted, an event is published to Kafka topic: `product-delete-events`

**Event Structure:**
```json
{
    "productId": "507f1f77bcf86cd799439011",
    "productName": "Laptop",
    "eventType": "PRODUCT_DELETED",
    "timestamp": "2026-02-23T10:00:00"
}
```

## ❌ Error Handling

The application uses centralized exception handling with consistent error response format:

```json
{
    "message": "Product not found with id: 507f1f77bcf86cd799439011",
    "errorCode": "PRODUCT_NOT_FOUND",
    "httpStatus": 404,
    "timestamp": "2026-02-23T10:00:00",
    "path": "/api/v1/products/507f1f77bcf86cd799439011"
}
```

### Exception Types

- **ProductNotFoundException** (404): Product not found
- **InvalidProductDataException** (400): Invalid product data
- **Global Exception Handler** (500): Unexpected errors

## 🧪 Testing

### Run Tests
```bash
mvn test
```

### Integration Tests
The project includes MongoDB embedded test configuration for integration testing.

## 📊 Monitoring & Actuator

The application exposes monitoring endpoints:

```http
GET /actuator/health     # Health check
GET /actuator/info       # Application info
GET /actuator/metrics    # Application metrics
```

## 📝 Logging

Logs are configured using Logback:
- **Console Output:** INFO level and above
- **File Output:** All logs written to `logs/ecommerce-product-service.log`
- **Rolling Policy:** Files rotate daily or when they reach 10MB

## 🛠️ Building and Deployment

### Build JAR

```bash
mvn clean package
```

### Docker Integration

Create a `Dockerfile` to containerize the application:

```dockerfile
FROM openjdk:17-jdk-slim
COPY target/ecommerce-product-service-1.0.0.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

Build and run:
```bash
docker build -t ecommerce-product-service:1.0.0 .
docker run -p 8080:8080 ecommerce-product-service:1.0.0
```

## 📚 Dependencies

All dependencies are managed through Maven. Key dependencies include:
- spring-boot-starter-web
- spring-boot-starter-data-mongodb
- spring-kafka
- lombok
- jackson-databind
- spring-boot-starter-validation

## 🔒 Security Considerations

- Input validation using Jakarta Bean Validation
- SQL Injection protection (N/A for MongoDB but follows best practices)
- Exception handling prevents information leakage
- Logging doesn't include sensitive information

## 🚧 Future Enhancements

- Add Spring Security for authentication/authorization
- Implement caching with Redis
- Add comprehensive unit and integration tests
- Implement pagination and sorting
- Add API versioning strategy
- Implement rate limiting
- Add GraphQL support
- Add OpenAPI/Swagger documentation

## 📞 Support

For issues, questions, or contributions, please open an issue in the repository.

## 📄 License

This project is licensed under the MIT License.

---

**Last Updated:** February 23, 2026
