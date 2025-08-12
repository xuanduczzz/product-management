# Store Product Management API

REST API để quản lý sản phẩm cửa hàng với Spring Boot và Oracle Database.

## Công nghệ sử dụng

- **Java 21**
- **Spring Boot 3.5.4**
- **Spring Data JPA**
- **Oracle Database**
- **Swagger/OpenAPI 3** cho documentation
- **Maven** để quản lý dependencies

## Tính năng chính

- ✅ CRUD operations cho sản phẩm
- ✅ Tìm kiếm sản phẩm theo tên (không phân biệt hoa thường)
- ✅ Tìm kiếm sản phẩm theo khoảng giá
- ✅ Tìm kiếm tổng hợp (tên, giá, danh mục)
- ✅ Phân trang và sắp xếp
- ✅ Quản lý tồn kho
- ✅ Soft delete
- ✅ Global exception handling
- ✅ Validation đầu vào
- ✅ Swagger UI để test API

## Cài đặt và chạy

### 1. Yêu cầu hệ thống
- Java 21+
- Oracle Database (hoặc Oracle XE)
- Maven 3.6+

### 2. Cấu hình database
Cập nhật thông tin kết nối database trong `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:oracle:thin:@localhost:1521/FREEPDB1
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Chạy ứng dụng

```bash
# Clone repository
git clone <repository-url>
cd book_api

# Chạy ứng dụng
./mvnw spring-boot:run

# Hoặc build và chạy
./mvnw clean package
java -jar target/book_api-0.0.1-SNAPSHOT.jar
```

Ứng dụng sẽ chạy tại: `http://localhost:8080`

## API Documentation

### Swagger UI
Truy cập Swagger UI để xem và test API: `http://localhost:8080/swagger-ui.html`

### API Endpoints

#### Quản lý sản phẩm
- `POST /api/products` - Tạo sản phẩm mới
- `GET /api/products` - Lấy danh sách sản phẩm (có phân trang)
- `GET /api/products/{id}` - Lấy sản phẩm theo ID
- `PUT /api/products/{id}` - Cập nhật sản phẩm
- `DELETE /api/products/{id}` - Xóa sản phẩm (soft delete)

#### Tìm kiếm sản phẩm
- `GET /api/products/search/name?name={name}` - Tìm theo tên
- `GET /api/products/search/price?minPrice={min}&maxPrice={max}` - Tìm theo khoảng giá
- `GET /api/products/search?name={name}&minPrice={min}&maxPrice={max}&category={category}` - Tìm kiếm tổng hợp

#### Quản lý danh mục và tồn kho
- `GET /api/products/category/{category}` - Lấy sản phẩm theo danh mục
- `GET /api/products/low-stock?threshold={number}` - Lấy sản phẩm sắp hết hàng
- `PATCH /api/products/{id}/stock?stock={number}` - Cập nhật tồn kho

### Ví dụ Request/Response

#### Tạo sản phẩm mới
```bash
POST /api/products
Content-Type: application/json

{
  "name": "iPhone 15 Pro",
  "description": "Điện thoại thông minh cao cấp với camera 48MP",
  "price": 29999000,
  "stockQuantity": 100,
  "category": "Điện thoại",
  "isActive": true
}
```

#### Response
```json
{
  "id": 1,
  "name": "iPhone 15 Pro",
  "description": "Điện thoại thông minh cao cấp với camera 48MP",
  "price": 29999000,
  "stockQuantity": 100,
  "category": "Điện thoại",
  "isActive": true,
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

## Database Schema

### Bảng PRODUCTS
```sql
CREATE TABLE products (
    id NUMBER PRIMARY KEY,
    name VARCHAR2(255) NOT NULL,
    description VARCHAR2(1000),
    price NUMBER(10,2) NOT NULL,
    stock_quantity NUMBER DEFAULT 0,
    category VARCHAR2(100),
    is_active NUMBER(1) DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE SEQUENCE product_sequence START WITH 1 INCREMENT BY 1;
```

## Xử lý lỗi

API sử dụng global exception handling với các HTTP status codes chuẩn:

- `200 OK` - Thành công
- `201 Created` - Tạo mới thành công
- `204 No Content` - Xóa thành công
- `400 Bad Request` - Dữ liệu đầu vào không hợp lệ
- `404 Not Found` - Không tìm thấy resource
- `500 Internal Server Error` - Lỗi server

### Ví dụ Error Response
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Không tìm thấy sản phẩm với ID: 999",
  "path": "/api/products/999"
}
```

## Testing

### Unit Testing
```bash
./mvnw test
```

### Integration Testing
Sử dụng Swagger UI hoặc Postman để test các endpoints.

## Chạy với Docker

### 1. Khởi động Oracle Database
```bash
docker-compose up -d oracle-db
```

### 2. Chạy Spring Boot application
```bash
docker-compose up -d book-api
```

### 3. Truy cập ứng dụng
- API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`

## Contribution

1. Fork repository
2. Tạo feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Tạo Pull Request

## License

Distributed under the MIT License. See `LICENSE` for more information.