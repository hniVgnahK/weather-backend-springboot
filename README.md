# Weather Forecast RESTful API (Spring Boot)

Đây là hệ thống Backend cung cấp các RESTful API cho ứng dụng Bảng điều khiển Thời tiết (Weather Dashboard). Dự án được xây dựng theo kiến trúc Decoupled, đóng vai trò xử lý logic nghiệp vụ, giao tiếp với OpenWeatherMap API, và bảo mật hệ thống bằng JWT (JSON Web Token).

## Công nghệ sử dụng
* **Ngôn ngữ:** Java 17+
* **Framework:** Spring Boot 3, Spring Data JPA, Spring Security
* **Database:** MySQL
* **Bảo mật:** JWT (JSON Web Token), BCrypt Password Encoder
* **Third-party API:** OpenWeatherMap API

## Tính năng nổi bật
* **Xác thực & Phân quyền (Auth):** Đăng ký, Đăng nhập và tạo JWT token cho người dùng (Stateless Authentication).
* **Quản lý Thời tiết:** Gọi và chuẩn hóa dữ liệu từ OpenWeather API (Thời tiết hiện tại & Dự báo 5 ngày).
* **Lịch sử tìm kiếm:** Tự động lưu lại lịch sử truy vấn thời tiết của từng user.
* **Thành phố yêu thích:** Thêm, xem và xóa các thành phố yêu thích theo từng tài khoản.
* **CORS Configuration:** Được cấu hình sẵn để giao tiếp an toàn với Frontend độc lập (cổng 5173).

## Hướng dẫn cài đặt và chạy dự án (Local Setup)

1. Clone dự án về máy**
git clone [https://github.com/](https://github.com/)<tên-github-của-bạn>/weather-backend-springboot.git

2. Cấu hình Database (MySQL)
    Tạo một database mới trong MySQL có tên là weather_db.
    Mở file src/main/resources/application.properties và cấu hình lại thông tin (Username, Password, JWT Secret).

3. Cấu hình OpenWeatherMap API
    Đăng ký tài khoản tại OpenWeatherMap để lấy API Key.
    Thêm biến sau vào application.properties: weather.api.key=YOUR_OPENWEATHER_API_KEY

4. Khởi chạy ứng dụng
    Chạy ứng dụng bằng IntelliJ IDEA hoặc dùng lệnh Maven.
    Server sẽ mặc định khởi chạy tại cổng: http://localhost:8080
