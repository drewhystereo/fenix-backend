# Order Fulfillment Platform

A Spring Boot application for managing orders, fulfillments, and tracking with multi-tenant support.

## 🚀 Quick Start

### Prerequisites
- Docker and Docker Compose installed
- Java 17 or later
- Maven 3.6 or later

### 1. Setup Database with Docker Compose

Create a `docker-compose.yml` file in the project root:

```yaml
version: '3.8'
services:
  mysql:
    image: mysql:8.0
    container_name: order-fulfillment-db
    environment:
      MYSQL_ROOT_PASSWORD: rootpassword
      MYSQL_DATABASE: order_fulfillment
      MYSQL_USER: app_user
      MYSQL_PASSWORD: app_password
    ports:
      - "3306:3306"
    volumes:
      - mysql_data:/var/lib/mysql
    restart: unless-stopped

volumes:
  mysql_data:
```

Start the database:
```bash
docker-compose up -d
```

### 2. Run the Application

```bash
# Clone the repository
git clone <repository-url>
cd order-fulfillment-platform

# Build the application
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 3. Verify Setup

Once the application starts, it will automatically:
- Create the default tenant: `550e8400-e29b-41d4-a716-446655440001`
- Create the default store: `550e8400-e29b-41d4-a716-446655440000`

## 📋 API Documentation

All APIs require the `X-ORG-ID` header for multi-tenant isolation:
```
X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001
```

### 🏢 Tenant Management

#### Create Tenant
```bash
curl -X POST "http://localhost:8080/api/tenants" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001" \
  -d '{
    "tenantName": "New Test Tenant",
    "status": "ACTIVE"
  }'
```
**Description**: Creates a new tenant with the specified name and status.

#### List All Tenants
```bash
curl -X GET "http://localhost:8080/api/tenants" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001"
```
**Description**: Returns a list of all tenants in the system.

#### Get Tenant by ID
```bash
curl -X GET "http://localhost:8080/api/tenants/550e8400-e29b-41d4-a716-446655440001" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001"
```
**Description**: Retrieves a specific tenant by its unique ID.

---

### 📦 Order Management

#### Create Order
```bash
curl -X POST "http://localhost:8080/api/orders" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001" \
  -d '{
    "storeId": "550e8400-e29b-41d4-a716-446655440000",
    "externalOrderId": "EXT-ORD-007",
    "externalOrderNumber": "ORD-2024-007",
    "customerEmail": "customer@example.com",
    "currency": "INR",
    "items": [
      {
        "externalLineItemId": "LINE-007",
        "sku": "PROD-007",
        "title": "Test Product",
        "quantityOrdered": 1,
        "unitPrice": 99.99
      }
    ]
  }'
```
**Description**: Creates a new order with the specified details and items. Supports multiple currencies including INR.

#### Get Order by ID
```bash
curl -X GET "http://localhost:8080/api/orders/{orderId}" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001"
```
**Description**: Retrieves a specific order by its unique ID.

#### Update Order
```bash
curl -X PUT "http://localhost:8080/api/orders/{orderId}" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001" \
  -d '{
    "orderStatus": "CONFIRMED"
  }'
```
**Description**: Updates an existing order's status, financial status, fulfillment status, or customer email.

#### Delete Order
```bash
curl -X DELETE "http://localhost:8080/api/orders/{orderId}" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001"
```
**Description**: Deletes an order by its unique ID.

#### List All Orders
```bash
curl -X GET "http://localhost:8080/api/orders" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001"
```
**Description**: Returns a list of all orders for the current tenant.

---

### 📦 Fulfillment Management

#### Create Fulfillment
```bash
curl -X POST "http://localhost:8080/api/fulfillments" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001" \
  -d '{
    "orderId": "{orderId}",
    "externalFulfillmentId": "EXT-FUL-007",
    "carrier": "FedEx",
    "serviceLevel": "Standard",
    "shipFromLocation": "Warehouse A"
  }'
```
**Description**: Creates a new fulfillment record for an existing order.

#### Get Fulfillment by ID
```bash
curl -X GET "http://localhost:8080/api/fulfillments/{fulfillmentId}" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001"
```
**Description**: Retrieves a specific fulfillment by its unique ID.

#### Update Fulfillment Status
```bash
curl -X PUT "http://localhost:8080/api/fulfillments/{fulfillmentId}" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001" \
  -d '?status=SHIPPED'
```
**Description**: Updates the status of an existing fulfillment.

#### Delete Fulfillment
```bash
curl -X DELETE "http://localhost:8080/api/fulfillments/{fulfillmentId}" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001"
```
**Description**: Deletes a fulfillment by its unique ID.

---

### 📮 Tracking Management

#### Create Tracking
```bash
curl -X POST "http://localhost:8080/api/tracking" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001" \
  -d '{
    "fulfillmentId": "{fulfillmentId}",
    "trackingNumber": "TRK123456789",
    "trackingUrl": "https://www.fedex.com/tracking/TRK123456789",
    "carrier": "FedEx",
    "primary": true
  }'
```
**Description**: Creates a new tracking record for a fulfillment.

#### Add Tracking Event
```bash
curl -X POST "http://localhost:8080/api/tracking/{trackingId}/events" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001" \
  -d '{
    "eventTime": "2024-01-21T14:08:00",
    "eventCode": "IN_TRANSIT",
    "eventDescription": "Package is in transit",
    "eventCity": "Mumbai",
    "eventState": "MH",
    "eventCountry": "India",
    "eventZip": "400001",
    "source": "CARRIER",
    "eventHash": "abc123def456"
  }'
```
**Description**: Adds a tracking event to an existing tracking record.

#### Get Tracking by ID
```bash
curl -X GET "http://localhost:8080/api/tracking/{trackingId}" \
  -H "Content-Type: application/json" \
  -H "X-ORG-ID: 550e8400-e29b-41d4-a716-446655440001"
```
**Description**: Retrieves a specific tracking record by its unique ID.

---

## 🏗️ Architecture

### Multi-Tenancy
The application supports multi-tenant architecture using the `X-ORG-ID` header. Each tenant's data is isolated and can only be accessed with the correct tenant ID.

### Database Schema
- **Tenants**: Store tenant information and status
- **Stores**: Store information linked to tenants
- **Orders**: Order details with items and status tracking
- **Fulfillments**: Shipping and fulfillment information
- **Tracking**: Package tracking with events

### Supported Currencies
- INR (Indian Rupee)
- USD (US Dollar)
- EUR (Euro)
- And other major currencies

## 🔧 Configuration

### Database Configuration
The application uses MySQL 8.0 with the following default configuration:
- Host: localhost:3306
- Database: order_fulfillment
- Username: app_user
- Password: app_password

### Application Properties
Key configuration options in `application.yaml`:
- Database connection settings
- Hibernate DDL auto mode
- database user and password is in application.yaml
- Server port (default: 8080)

## 📝 Testing Workflow

1. **Create Tenant**: Start by creating a new tenant or use the default one
2. **Create Order**: Test order creation with items
3. **Create Fulfillment**: Add fulfillment records for orders
4. **Add Tracking**: Create tracking and add events
5. **Update Status**: Test status updates across all entities
6. **Delete Operations**: Test cleanup operations

---

## 🔒 Security Note

**Important**: This project was developed as an assignment and the security layer has been intentionally skipped to focus on core functionality. 

However, if you specifically need security features implemented, I can add:
- JWT-based authentication
- Role-based access control (RBAC)
- API key management
- OAuth 2.0 integration
- Input validation and sanitization
- Rate limiting

Please let me know if you'd like me to implement any of these security features for production use.

---

## 📞 Support

For any questions or issues, please contact the dev 
Name : Dhruv Khajotia
phone: +91 8860860837.


---

**Thank you for reading 🚀**
