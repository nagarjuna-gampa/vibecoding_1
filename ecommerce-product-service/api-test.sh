#!/bin/bash
# API Test Collection - E-Commerce Product Service
# Usage: bash api-test.sh

BASE_URL="http://localhost:8080/api/v1/products"

echo "================================"
echo "E-Commerce Product Service APIs"
echo "================================"
echo ""

# 1. Create Product 1
echo "1. Creating Product 1: Laptop..."
PRODUCT_1=$(curl -s -X POST $BASE_URL \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Laptop",
    "description": "High-performance laptop for professionals",
    "price": 1299.99,
    "stockQuantity": 50,
    "category": "Electronics",
    "sku": "LAPTOP001",
    "imageUrl": "https://example.com/laptop.jpg"
  }')
echo "$PRODUCT_1" | jq '.'
PRODUCT_1_ID=$(echo "$PRODUCT_1" | jq -r '.id')
echo ""

# 2. Create Product 2
echo "2. Creating Product 2: Mouse..."
PRODUCT_2=$(curl -s -X POST $BASE_URL \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Wireless Mouse",
    "description": "Ergonomic wireless mouse",
    "price": 29.99,
    "stockQuantity": 200,
    "category": "Electronics",
    "sku": "MOUSE001",
    "imageUrl": "https://example.com/mouse.jpg"
  }')
echo "$PRODUCT_2" | jq '.'
PRODUCT_2_ID=$(echo "$PRODUCT_2" | jq -r '.id')
echo ""

# 3. Create Product 3 (Electronics)
echo "3. Creating Product 3: Keyboard..."
PRODUCT_3=$(curl -s -X POST $BASE_URL \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Mechanical Keyboard",
    "description": "RGB Mechanical Gaming Keyboard",
    "price": 149.99,
    "stockQuantity": 75,
    "category": "Electronics",
    "sku": "KEYBOARD001",
    "imageUrl": "https://example.com/keyboard.jpg"
  }')
echo "$PRODUCT_3" | jq '.'
PRODUCT_3_ID=$(echo "$PRODUCT_3" | jq -r '.id')
echo ""

# 4. Create Product 4 (Different Category)
echo "4. Creating Product 4: Book..."
PRODUCT_4=$(curl -s -X POST $BASE_URL \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Java Programming Book",
    "description": "Complete guide to Java programming",
    "price": 49.99,
    "stockQuantity": 100,
    "category": "Books",
    "sku": "BOOK001",
    "imageUrl": "https://example.com/book.jpg"
  }')
echo "$PRODUCT_4" | jq '.'
PRODUCT_4_ID=$(echo "$PRODUCT_4" | jq -r '.id')
echo ""

# 5. Get All Products
echo "5. Getting all products..."
curl -s -X GET $BASE_URL | jq '.'
echo ""

# 6. Get Product by ID
echo "6. Getting product by ID: $PRODUCT_1_ID..."
curl -s -X GET "$BASE_URL/$PRODUCT_1_ID" | jq '.'
echo ""

# 7. Get All Active Products
echo "7. Getting all active products..."
curl -s -X GET "$BASE_URL/active/all" | jq '.'
echo ""

# 8. Get Products by Category
echo "8. Getting products in Electronics category..."
curl -s -X GET "$BASE_URL/category/Electronics" | jq '.'
echo ""

# 9. Get All Product Prices
echo "9. Getting all product prices..."
curl -s -X GET "$BASE_URL/prices/all" | jq '.'
echo ""

# 10. Get Product Price by ID
echo "10. Getting price for product: $PRODUCT_2_ID..."
curl -s -X GET "$BASE_URL/$PRODUCT_2_ID/price" | jq '.'
echo ""

# 11. Update Product
echo "11. Updating product: $PRODUCT_1_ID (price: 1199.99, stock: 45)..."
curl -s -X PUT "$BASE_URL/$PRODUCT_1_ID" \
  -H "Content-Type: application/json" \
  -d '{
    "price": 1199.99,
    "stockQuantity": 45
  }' | jq '.'
echo ""

# 12. Update Product - Mark as Inactive
echo "12. Updating product: $PRODUCT_4_ID (marking as inactive)..."
curl -s -X PUT "$BASE_URL/$PRODUCT_4_ID" \
  -H "Content-Type: application/json" \
  -d '{
    "active": false
  }' | jq '.'
echo ""

# 13. Get Active Products (should exclude Product 4)
echo "13. Getting all active products (should exclude Book)..."
curl -s -X GET "$BASE_URL/active/all" | jq '.[] | {id, productName, active}'
echo ""

# 14. Delete a Product
echo "14. Deleting product: $PRODUCT_4_ID..."
curl -s -X DELETE "$BASE_URL/$PRODUCT_4_ID" | jq '.'
echo ""

# 15. Try to Get Deleted Product (should fail with 404)
echo "15. Attempting to get deleted product: $PRODUCT_4_ID (expecting 404)..."
curl -s -X GET "$BASE_URL/$PRODUCT_4_ID" | jq '.'
echo ""

# 16. Final Products Count
echo "16. Final products count..."
curl -s -X GET $BASE_URL | jq 'length'
echo ""

# 17. Health Check
echo "17. Application Health Check..."
curl -s -X GET "http://localhost:8080/actuator/health" | jq '.'
echo ""

echo "================================"
echo "API Testing Complete!"
echo "================================"
