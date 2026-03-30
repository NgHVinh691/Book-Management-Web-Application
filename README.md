# 📚 Book Management System - QA & Testing Focus

## 🎯 Giới thiệu dự án (Project Overview)
Đây là một ứng dụng Web quản lý cửa hàng sách được phát triển bằng **Java Spring Boot**. 
Bên cạnh việc xây dựng các tính năng cốt lõi, Repository này đặc biệt nhấn mạnh vào **quy trình đảm bảo chất lượng (QA)** và **kỹ năng kiểm thử (Software Testing)** nhằm đảm bảo tính ổn định, bảo mật và trải nghiệm người dùng tốt nhất.

## 🛠️ Công nghệ sử dụng (Tech Stack & Testing Tools)
* **Backend:** Java 21, Spring Boot, Spring Security, Spring Data JPA.
* **Frontend:** Thymeleaf, HTML/CSS, Bootstrap.
* **Database:** MySQL.
* **Testing Frameworks/Tools:** JUnit 5, Mockito, Postman, MySQL Workbench.

---

## 🧪 Phạm vi & Chiến lược Kiểm thử (Testing Scope & Strategies)

Trong dự án này, mình đóng vai trò là Developer kiêm QA Tester, thực hiện kiểm thử toàn diện từ giao diện (UI) đến cơ sở dữ liệu (Database). Dưới đây là các phương pháp kiểm thử đã áp dụng:

### 1. Manual & Functional Testing (Kiểm thử chức năng thủ công)
Thực hiện kiểm thử hộp đen (Black-box testing) trên các luồng nghiệp vụ cốt lõi:
* **User Authentication:** Kiểm tra kỹ các trường hợp đăng nhập đúng/sai, quên mật khẩu, mã hóa mật khẩu (Bcrypt).
* **Role-based Access Control (RBAC):** Phân quyền nghiêm ngặt giữa `ADMIN` (thêm/sửa/xóa sách, quản lý danh mục) và `USER` (xem sách, thêm vào giỏ hàng). Kiểm tra các trường hợp cố tình truy cập URL trái phép (Unauthorized Access - 403).
* **Shopping Cart Flow:** Kiểm thử luồng thêm sản phẩm vào giỏ, cập nhật số lượng, và thanh toán (Checkout).

### 2. Database & Data Integrity Testing (Kiểm thử Cơ sở dữ liệu)
Không chỉ test trên giao diện, mình sử dụng **MySQL Workbench** để viết các câu lệnh SQL nhằm:
* Kiểm tra tính nhất quán của dữ liệu (Data Consistency) sau khi thực hiện thao tác CRUD (Create, Read, Update, Delete) trên giao diện.
* Xác minh các ràng buộc khóa ngoại (Foreign Keys) giữa bảng `Users`, `Roles`, `Books`, và `Categories`.
* Đảm bảo dữ liệu đơn hàng và số lượng tồn kho được cập nhật chính xác (ACID properties).

### 3. Unit & Integration Testing (Kiểm thử Đơn vị & Tích hợp)
* Sử dụng **JUnit 5** và `@SpringBootTest` để viết các test scripts kiểm tra logic nghiệp vụ ở tầng Service.
* Giả lập dữ liệu (Mocking) để đảm bảo các component hoạt động độc lập và chính xác trước khi tích hợp.

### 4. UI & Validation Testing (Kiểm thử Giao diện & Ràng buộc dữ liệu)
* Kiểm tra tính phản hồi (Responsive) của các trang Thymeleaf trên các kích thước màn hình khác nhau.
* Test các trường hợp kiểm tra tính hợp lệ của Form (Form Validation): Bỏ trống các trường bắt buộc, nhập sai định dạng email, nhập số lượng sách âm, v.v.

---

## 🚀 Hướng dẫn cài đặt (How to run)
1.  Clone repository này: `git clone https://github.com/NgHVinh691/Book-Management-Web-Application.git`
2.  Tạo database trong MySQL với tên `bookstore_db`.
3.  Cập nhật thông tin username/password của MySQL trong file `src/main/resources/application.properties`.
4.  Chạy ứng dụng thông qua class `BookstoreApplication.java` hoặc dùng lệnh `mvn spring-boot:run`.
5.  Truy cập hệ thống tại: `http://localhost:8080`
