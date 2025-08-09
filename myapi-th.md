# เอกสารโปรเจกต์ MyAPI

## ภาพรวม
โปรเจกต์นี้เป็น Spring Boot RESTful API สำหรับจัดการสินค้ามือถือ โดยใช้ฐานข้อมูล SQLite รองรับการทำ CRUD และมี Swagger UI สำหรับเอกสารและทดสอบ API

## เทคโนโลยีที่ใช้
- Spring Boot 3.x
- SQLite (ผ่าน JDBC)
- Spring Web
- Spring JDBC
- Swagger UI (springdoc-openapi)

## ขั้นตอนการสร้าง
1. **สร้างโปรเจกต์ Spring Boot**
   - ใช้ Spring Initializr หรือ IDE เพื่อสร้างโปรเจกต์
   - เพิ่ม dependencies: spring-boot-starter-web, spring-boot-starter-jdbc, sqlite-jdbc, springdoc-openapi-starter-webmvc-ui

2. **ตั้งค่า SQLite**
   - ในไฟล์ `application.properties`:
     ```
     spring.datasource.url=jdbc:sqlite:products.db
     spring.datasource.driver-class-name=org.sqlite.JDBC
     ```

3. **สร้าง Product Model**
   - สร้างคลาส POJO ชื่อ `Product` มีฟิลด์: id, name, brand, price

4. **สร้าง ProductRepository**
   - ใช้ Spring JdbcTemplate สำหรับ CRUD (findAll, findById, save, update, delete)

5. **สร้าง ProductController**
   - สร้าง REST endpoints: GET, POST, PUT, DELETE ที่ `/api/products`

6. **สร้างตารางและข้อมูลตัวอย่าง**
   - ใช้ SQLite client หรือคำสั่ง:
     ```sql
     CREATE TABLE IF NOT EXISTS product (
         id INTEGER PRIMARY KEY AUTOINCREMENT,
         name TEXT NOT NULL,
         brand TEXT NOT NULL,
         price REAL NOT NULL
     );
     INSERT INTO product (name, brand, price) VALUES
         ('iPhone 15 Pro', 'Apple', 42900.0),
         ('Galaxy S24 Ultra', 'Samsung', 39900.0),
         ('Xiaomi 14', 'Xiaomi', 24990.0),
         ('Pixel 8 Pro', 'Google', 34900.0);
     ```

7. **เปิดใช้งาน Swagger UI**
   - เพิ่ม dependency springdoc-openapi
   - เข้าใช้งาน Swagger ที่ `http://localhost:8080/swagger-ui/index.html` หลังรันแอป

## วิธีการรัน
1. สร้างโปรเจกต์:
   ```
   ./mvnw clean package
   ```
2. รันแอปพลิเคชัน:
   ```
   ./mvnw spring-boot:run
   ```
3. ทดสอบ API ผ่าน Swagger UI หรือ curl/Postman

## API Endpoints
- `GET /api/products` : ดูสินค้าทั้งหมด
- `GET /api/products/{id}` : ดูสินค้าตาม id
- `POST /api/products` : เพิ่มสินค้าใหม่
- `PUT /api/products/{id}` : แก้ไขสินค้า
- `DELETE /api/products/{id}` : ลบสินค้า

## หมายเหตุ
- โปรเจกต์นี้ใช้ JDBC ในการเชื่อมต่อฐานข้อมูล (ไม่ใช้ JPA)
- SQLite เหมาะสำหรับการพัฒนาและทดสอบ
- Swagger UI ใช้สำหรับดูเอกสารและทดสอบ API แบบ interactive

