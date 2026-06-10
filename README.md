# Flutter Health Tracker Backend API

## Overview

Dự án **Flutter Health Tracker Backend API** là hệ thống Backend được xây dựng bằng **Spring Boot** cung cấp các dịch vụ RESTful API phục vụ cho ứng dụng di động Flutter Health Tracker (theo dõi sức khỏe di động) và một giao diện Web Admin quản trị hệ thống sử dụng **Thymeleaf**. 

Hệ thống cho phép người dùng theo dõi và ghi chép các chỉ số sức khỏe hàng ngày như lượng nước uống, giấc ngủ, chế độ dinh dưỡng, hoạt động thể chất, tâm trạng và các chỉ số đo lường cơ thể. Web Admin cho phép quản trị viên xem thống kê, quản lý tài khoản người dùng và giám sát nhật ký sức khỏe của từng thành viên.

## Features

### 1. Quản lý Tài khoản & Phân quyền (Authentication & Authorization)
*   **REST API (Client di động):** Đăng nhập và xác thực không trạng thái (stateless) qua mã **JWT (JSON Web Token)** sử dụng thuật toán ký HS512.
*   **Web Admin:** Đăng nhập dựa trên phiên (session-based form login) bảo mật với phân quyền Role `ADMIN`.
*   **Đăng ký tài khoản:** Endpoint công khai dành cho người dùng mới đăng ký.

### 2. Quản lý Hồ sơ Người dùng (End-User Profile)
*   Lưu trữ thông tin chi tiết: Họ tên, tuổi, nhóm máu, cân nặng, giới tính, chiều cao, ngày sinh và ảnh đại diện (avatar).
*   Hỗ trợ đầy đủ các thao tác CRUD và cập nhật từng phần (PATCH) thông tin hồ sơ.

### 3. Theo dõi Chỉ số Sức khỏe (Health Tracking Modules)
*   **Water Log (Uống nước):** Ghi chép lượng nước uống hàng ngày (ml) và tính tổng lượng nước đã uống trong ngày hiện tại.
*   **Sleep (Giấc ngủ):** Ghi nhận thời gian bắt đầu, kết thúc giấc ngủ và tính toán thời gian ngủ thực tế.
*   **Activity (Hoạt động):** Ghi lại các bài tập thể thao, số bước chân, thời gian hoạt động và lượng calo tiêu hao.
*   **Nutrition Log (Dinh dưỡng):** Ghi chép lượng calo nạp vào từ các bữa ăn hàng ngày.
*   **Mood Entry (Tâm trạng):** Theo dõi trạng thái cảm xúc theo ngày.
*   **Body Measurement (Chỉ số cơ thể):** Theo dõi chiều cao, cân nặng và chỉ số BMI qua các mốc thời gian.
*   **Reminder (Nhắc nhở):** Đặt lịch nhắc nhở người dùng thực hiện các hoạt động bảo vệ sức khỏe (uống nước, đi ngủ, tập thể thao).

### 4. Phân tích & Báo cáo (Analytics)
*   **Weekly Analysis:** Phân tích dữ liệu sức khỏe tổng hợp theo tuần của từng người dùng, đưa ra các chỉ số trung bình và đánh giá sức khỏe sơ bộ.

### 5. Giao diện Quản trị (Admin Web Dashboard)
*   Trang tổng quan (Dashboard) hiển thị tổng số người dùng, số lượng bản ghi nhật ký của các mô-đun và danh sách người dùng đăng ký mới nhất.
*   Danh sách người dùng và chi tiết hoạt động của từng người dùng (hiển thị tất cả lịch sử uống nước, giấc ngủ, dinh dưỡng, hoạt động, tâm trạng và số đo cơ thể dưới dạng bảng).
*   Chức năng chỉnh sửa thông tin người dùng, đổi mật khẩu, cập nhật quyền hạn (Roles) và xóa tài khoản trực tiếp từ giao diện web.

## Tech Stack

*   **Ngôn ngữ lập trình:** Java 21
*   **Framework chính:** Spring Boot 4.0.5
*   **Bảo mật:** Spring Security (OAuth2 Resource Server với Nimbus JWT cho REST API, Form Login cho Web Admin)
*   **Lưu trữ dữ liệu:** Spring Data JPA
*   **Hệ quản trị cơ sở dữ liệu:** Microsoft SQL Server (MSSQL)
*   **Công cụ biên dịch:** Apache Maven
*   **Thư viện hỗ trợ:**
    *   **Lombok:** Giảm thiểu mã boilerplate (Getter, Setter, Builder...).
    *   **MapStruct:** Ánh xạ tự động giữa Entity và DTOs hiệu năng cao.
    *   **dotenv-java:** Quản lý cấu hình thông qua file `.env`.
*   **Giao diện quản trị:** Thymeleaf kết hợp HTML5, CSS3.

## Project Structure

Dưới đây là sơ đồ cấu trúc thư mục chính của dự án:

```text
flutter_be/
├── .env                              # File chứa biến môi trường (JWT secret, v.v.)
├── pom.xml                           # File cấu hình dependencies Maven
├── mvnw / mvnw.cmd                   # Maven Wrapper chạy dự án không cần cài đặt Maven
└── src/
    ├── main/
    │   ├── java/be/flutterbe/
    │   │   ├── FlutterBeApplication.java  # Lớp khởi chạy ứng dụng Spring Boot
    │   │   ├── configuration/        # Cấu hình hệ thống (Security, MVC, JPA, Init)
    │   │   ├── controller/           # Tầng xử lý Request (Endpoints)
    │   │   │   ├── admin/            # Web Controller Thymeleaf cho Admin Panel
    │   │   │   └── v1/               # REST API Controllers cho Client Mobile (v1)
    │   │   ├── dto/                  # Data Transfer Objects (Request/Response)
    │   │   ├── enums/                # Định nghĩa các Enum (Role, ErrorCode)
    │   │   ├── exception/            # Xử lý lỗi ngoại lệ (Global Exception Handler)
    │   │   ├── mapper/               # Ánh xạ Entity <-> DTO (MapStruct Interface)
    │   │   ├── model/                # Thực thể cơ sở dữ liệu (JPA Entities)
    │   │   ├── repository/           # Tầng kết nối database (Spring Data JPA)
    │   │   └── service/              # Tầng xử lý nghiệp vụ (Business Logic)
    │   └── resources/
    │       ├── application.properties # Cấu hình ứng dụng Spring Boot
    │       ├── static/               # File tĩnh (CSS, JS, Images cho Admin UI)
    │       └── templates/            # Giao diện HTML của Web Admin (Thymeleaf)
    └── test/                         # Các lớp kiểm thử (Unit test / Integration test)
```

## Prerequisites

Để chạy dự án này, máy tính của bạn cần được cài đặt các công cụ sau:

1.  **Java Development Kit (JDK) 21** trở lên.
2.  **Microsoft SQL Server** (đang chạy cổng mặc định `1433`).
3.  Công cụ dòng lệnh hoặc IDE hỗ trợ Java (như IntelliJ IDEA, Eclipse, VS Code).
4.  Git để sao chép mã nguồn (tùy chọn).

## Installation

### Bước 1: Clone dự án hoặc tải mã nguồn về máy
```bash
git clone <repository_url>
cd flutter_be
```

### Bước 2: Tạo Cơ sở dữ liệu trên SQL Server
Mở SQL Server Management Studio (SSMS) hoặc bất kỳ trình quản lý SQL nào và tạo một cơ sở dữ liệu mới tên là `health_app`:
```sql
CREATE DATABASE health_app;
```

### Bước 3: Cấu hình biến môi trường
Tạo file `.env` tại thư mục gốc của dự án (cùng cấp với `pom.xml`) và thêm thông tin khóa bảo mật JWT:
```env
JWT_SECRET_KEY=YourSuperSecretKeyMustBeAtLeast64BytesLongForHS512AlgorithmSecurityRequirement
```

*Lưu ý:* Cấu hình tài khoản kết nối SQL Server mặc định được cấu hình trong `application.properties` là username: `sa`, password: `123`. Nếu thông tin của bạn khác, hãy cập nhật lại trong file `src/main/resources/application.properties` ở các dòng:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## Running the Application

### Chạy ở môi trường phát triển (Development)
Sử dụng Maven Wrapper có sẵn trong dự án để khởi chạy ứng dụng:

*   **Trên Windows (Command Prompt hoặc PowerShell):**
    ```cmd
    mvnw.cmd clean spring-boot:run
    ```
*   **Trên Linux / macOS:**
    ```bash
    chmod +x mvnw
    ./mvnw clean spring-boot:run
    ```

Sau khi khởi động thành công:
*   API phục vụ cho ứng dụng di động sẽ hoạt động tại: `http://localhost:8080/api/v1`
*   Giao diện Web Admin sẽ hoạt động tại: `http://localhost:8080/admin/login`

### Tài khoản quản trị mặc định (Default Admin)
Hệ thống tự động khởi tạo một tài khoản Admin mẫu tại lần chạy đầu tiên:
*   **Email:** `admin@health.com`
*   **Mật khẩu:** `abc`

Mẫu dữ liệu nhật ký uống nước cũng sẽ tự động được khởi tạo cho tài khoản này để phục vụ kiểm thử giao diện quản trị.

## API Documentation

Tất cả các REST API đều bắt đầu bằng tiền tố `/api/v1`. Các endpoint yêu cầu xác thực cần truyền kèm Header: `Authorization: Bearer <JWT_TOKEN>`.

### 1. Xác thực & Tài khoản (Public)

| Phương thức | Endpoint | Mô tả | Xác thực |
| :--- | :--- | :--- | :--- |
| **POST** | `/api/v1/auth/sign-in` | Đăng nhập tài khoản User di động, trả về JWT Token | Không |
| **POST** | `/api/v1/auth/admin/sign-in` | Đăng nhập tài khoản Admin dạng API | Không |
| **POST** | `/api/v1/auth/introspec` | Kiểm tra tính hợp lệ của JWT Token hiện tại | Không |
| **POST** | `/api/v1/users` | Đăng ký tài khoản người dùng mới | Không |

### 2. Quản lý Hồ sơ & Người dùng (Authenticated)

| Phương thức | Endpoint | Mô tả | Quyền hạn yêu cầu |
| :--- | :--- | :--- | :--- |
| **GET** | `/api/v1/users` | Lấy danh sách toàn bộ người dùng | `ADMIN` |
| **GET** | `/api/v1/users/{id}` | Lấy chi tiết thông tin tài khoản theo ID | `USER` / `ADMIN` |
| **PUT** | `/api/v1/users/{id}` | Cập nhật toàn bộ thông tin tài khoản | `USER` / `ADMIN` |
| **PATCH** | `/api/v1/users/{id}` | Cập nhật một phần thông tin tài khoản | `USER` / `ADMIN` |
| **DELETE** | `/api/v1/users/{id}` | Xóa tài khoản người dùng | `ADMIN` |
| **GET** | `/api/v1/users/{userId}/weekly-analysis` | Lấy báo cáo phân tích sức khỏe hàng tuần | `USER` / `ADMIN` |

### 3. Hồ sơ Sức khỏe Chi tiết (End-Users Profile)

| Phương thức | Endpoint | Mô tả | Quyền hạn yêu cầu |
| :--- | :--- | :--- | :--- |
| **POST** | `/api/v1/end-users` | Khởi tạo hồ sơ sức khỏe (tuổi, chiều cao, cân nặng...) | `USER` / `ADMIN` |
| **PUT** | `/api/v1/end-users/{id}` | Cập nhật toàn bộ hồ sơ sức khỏe | `USER` / `ADMIN` |
| **PATCH** | `/api/v1/end-users/{id}` | Cập nhật một phần hồ sơ sức khỏe theo ID hồ sơ | `USER` / `ADMIN` |
| **PATCH** | `/api/v1/end-users/user/{userId}` | Cập nhật hồ sơ sức khỏe theo User ID | `USER` / `ADMIN` |
| **GET** | `/api/v1/end-users` | Lấy danh sách toàn bộ hồ sơ người dùng | `USER` / `ADMIN` |
| **GET** | `/api/v1/end-users/{id}` | Lấy chi tiết hồ sơ sức khỏe theo ID hồ sơ | `USER` / `ADMIN` |
| **GET** | `/api/v1/end-users/user/{userId}` | Lấy chi tiết hồ sơ sức khỏe theo User ID | `USER` / `ADMIN` |
| **DELETE** | `/api/v1/end-users/{id}` | Xóa hồ sơ sức khỏe | `USER` / `ADMIN` |

### 4. Nhật ký Sức khỏe (Health Tracking Modules)

Các mô-đun bao gồm: `/water-logs`, `/sleep-logs`, `/activities`, `/nutrition-logs`, `/mood-entries`, `/body-measurements`, `/reminders`, `/foods`.
*Hầu hết các mô-đun đều hỗ trợ các phương thức chuẩn sau:*

*   **POST** `/{module}`: Tạo mới bản ghi nhật ký.
*   **PUT** `/{module}/{id}`: Cập nhật bản ghi nhật ký theo ID.
*   **GET** `/{module}/{id}`: Lấy chi tiết bản ghi theo ID.
*   **GET** `/{module}/user/{userId}`: Lấy danh sách bản ghi nhật ký của một người dùng cụ thể.
*   **DELETE** `/{module}/{id}`: Xóa bản ghi nhật ký theo ID.

*Riêng mô-đun Nước uống có thêm endpoint:*
*   **GET** `/api/v1/water-logs/user/{userId}/today`: Lấy tổng lượng nước đã uống trong ngày hôm nay của người dùng.

*Riêng mô-đun Thực phẩm (`/foods`) hỗ trợ thêm:*
*   **GET** `/api/v1/foods/search?name=...`: Tìm kiếm thực phẩm theo tên trong hệ thống cơ sở dữ liệu.

## Usage Examples

### 1. Đăng nhập (Sign In) để lấy JWT Token
*   **Request:** `POST /api/v1/auth/sign-in`
    ```json
    {
      "email": "user@health.com",
      "password": "yourpassword"
    }
    ```
*   **Response (Thành công):**
    ```json
    {
      "code": 1000,
      "message": "Authentication successful",
      "data": {
        "token": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJ1c2VyQGhlYWx0aC5jb20iLCJleHAiOjE3MT...",
        "authenticated": true
      }
    }
    ```

### 2. Tạo nhật ký uống nước mới (Log Water)
*   **Request:** `POST /api/v1/water-logs`
    *   *Headers:* `Authorization: Bearer <your_jwt_token>`
    ```json
    {
      "userId": 2,
      "amount": 250,
      "date": "2026-06-10"
    }
    ```
*   **Response:**
    ```json
    {
      "code": 1000,
      "message": "Water logged successfully",
      "data": {
        "id": 4,
        "userId": 2,
        "amount": 250,
        "date": "2026-06-10"
      }
    }
    ```

## Testing

Để chạy toàn bộ các bài kiểm thử tự động của ứng dụng, thực hiện lệnh sau trong terminal:
```bash
./mvnw test
```

## Deployment

Ứng dụng có thể được đóng gói thành file `.jar` độc lập để triển khai trên môi trường Productive:

### Bước 1: Build file JAR
```bash
./mvnw clean package -DskipTests
```
Sau khi tiến trình build hoàn tất, file jar sẽ được tạo trong thư mục `target/`:
`target/flutter_be-0.0.1-SNAPSHOT.jar`

### Bước 2: Chạy file JAR
Khởi động ứng dụng bằng lệnh Java (đảm bảo file `.env` nằm cùng thư mục hoặc các biến môi trường tương ứng đã được thiết lập trên máy chủ):
```bash
java -jar target/flutter_be-0.0.1-SNAPSHOT.jar
```

## Contributing

Nếu bạn muốn đóng góp cho dự án, vui lòng tuân thủ quy trình sau:
1.  Fork repository này.
2.  Tạo một branch mới cho tính năng của bạn (`git checkout -b feature/AmazingFeature`).
3.  Commit các thay đổi của bạn (`git commit -m 'Add some AmazingFeature'`).
4.  Push nhánh của bạn lên remote repo (`git push origin feature/AmazingFeature`).
5.  Tạo một Pull Request mới để nhóm phát triển đánh giá.

*Yêu cầu lập trình:* Tuân thủ chuẩn định dạng mã nguồn Java tiêu chuẩn, viết tài liệu DTO rõ ràng và kiểm tra kỹ lưỡng trước khi tạo PR.

## License

Dự án này được phân phối dưới giấy phép phát triển nội bộ hoặc giấy phép mở **MIT License**. Xem chi tiết tại file LICENSE nếu có.
