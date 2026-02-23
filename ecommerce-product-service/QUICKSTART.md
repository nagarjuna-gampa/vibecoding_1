# Quick Start Guide - E-Commerce Product Service

## 🚀 30-Second Setup

### Option 1: Using Docker Compose (Recommended)

```bash
# Start all services (MongoDB, Kafka, Zookeeper)
docker-compose up -d

# Build and run the application
mvn clean install
mvn spring-boot:run
```

### Option 2: Manual Setup

#### 1. Start MongoDB
```bash
# Using Docker
docker run -d -p 27017:27017 --name mongodb mongo:latest

# Or using Homebrew (Mac/Linux)
brew install mongodb-community
brew services start mongodb-community
```

#### 2. Start Kafka (Optional)
```bash
# Download and extract Kafka from https://kafka.apache.org/downloads
# Then:
bin/zookeeper-server-start.sh config/zookeeper.properties &
bin/kafka-server-start.sh config/server.properties &
```

#### 3. Build and Run
```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run

# Or run the JAR directly
java -jar target/ecommerce-product-service-1.0.0.jar
```

## 📋 Verify Installation

The application will start on `http://localhost:8080`

### Check if it's running:
```bash
curl http://localhost:8080/actuator/health
```

Expected response:
```json
{
  "status": "UP"
}
```

## 🧪 Test the API

### 1. Create a Product
```bash
curl -X POST http://localhost:8080/api/v1/products \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Wireless Mouse",
    "description": "Ergonomic wireless mouse",
    "price": 29.99,
    "stockQuantity": 100,
    "category": "Electronics",
    "sku": "MOUSE001",
    "imageUrl": "https://example.com/mouse.jpg"
  }'
```

### 2. Get All Products
```bash
curl http://localhost:8080/api/v1/products
```

### 3. Get Product by ID
```bash
curl http://localhost:8080/api/v1/products/{productId}
```

### 4. Get Product Prices
```bash
curl http://localhost:8080/api/v1/products/prices/all
```

### 5. Update a Product
```bash
curl -X PUT http://localhost:8080/api/v1/products/{productId} \
  -H "Content-Type: application/json" \
  -d '{
    "price": 39.99,
    "stockQuantity": 150
  }'
```

### 6. Delete a Product
```bash
curl -X DELETE http://localhost:8080/api/v1/products/{productId}
```

## 📁 Project Files Location

```
ecommerce-product-service/
├── src/main/java/com/ecommerce/product/
│   ├── controller/           # REST endpoints
│   ├── service/             # Business logic
│   ├── repository/          # Database layer
│   ├── entity/              # JPA entities
│   ├── dto/                 # Data transfer objects
│   ├── exception/           # Exception handling
│   └── config/              # Spring configuration
├── pom.xml                  # Maven configuration
├── docker-compose.yml       # Docker services
└── README.md                # Full documentation
```

## ⚙️ Configuration Files

- **application.properties** - Main configuration (properties format)
- **application.yml** - Alternative configuration (YAML format)
- **logback.xml** - Logging configuration

## 🔧 Troubleshooting

### MongoDB Connection Error
```
Error: Unable to connect to MongoDB
Solution: 
  - Check if MongoDB is running: ps aux | grep mongod
  - Verify connection string in application.properties
  - Default URI: mongodb://localhost:27017/ecommerce_db
```

### Port Already in Use Error
```
Error: Address already in use :8080
Solution:
  - Change port in application.properties: server.port=8081
  - Or kill the process using the port:
    - Linux/Mac: lsof -i :8080 | kill -9 $(lsof -t -i :8080)
    - Windows: netstat -ano | findstr :8080
```

### Kafka Connection Issues
```
Error: Failed to connect to Kafka broker at localhost:9092
Solution:
  - Check if Kafka is running (if using optional Kafka feature)
  - Verify Kafka bootstrap servers in application.properties
  - Delete events won't work but product operations will continue
```

## 📊 Monitoring

Access health and metrics:
```bash
# Health check
curl http://localhost:8080/actuator/health

# Application info
curl http://localhost:8080/actuator/info

# Metrics
curl http://localhost:8080/actuator/metrics
```

## 🌐 MongoDB UI

If using docker-compose, access MongoDB Express at:
```
http://localhost:8081
```

Credentials:
- Username: admin
- Password: admin123

## 📦 Building for Production

### Create Docker Image
```bash
# Build the application
mvn clean package

# Build Docker image
docker build -t ecommerce-product-service:1.0.0 .

# Run Docker image
docker run -p 8080:8080 ecommerce-product-service:1.0.0
```

## 🧪 Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=ProductServiceTest

# Run with coverage
mvn clean test jacoco:report
```

## 📝 Adding New Features

### 1. Create a new endpoint
- Add method in `ProductController`
- Implement logic in `ProductService`
- Create corresponding repository method if needed

### 2. Add database field
- Update `Product` entity
- Update `ProductDTO`
- Update MongoDB queries if needed

### 3. Add validation
- Use `@Valid` annotation
- Add constraint annotations to DTO (`@NotNull`, `@NotBlank`, etc.)

## 🔗 Useful Links

- Spring Boot Documentation: https://spring.io/projects/spring-boot
- Spring Data MongoDB: https://spring.io/projects/spring-data-mongodb
- Apache Kafka: https://kafka.apache.org/
- MongoDB: https://www.mongodb.com/

## 💡 Next Steps

1. Explore the API endpoints
2. Review the code structure in the project
3. Check the main README.md for detailed documentation
4. Run unit tests to understand the testing patterns
5. Modify configurations based on your requirements

---

**Happy Coding!** 🎉
