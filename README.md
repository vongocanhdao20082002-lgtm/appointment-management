# APPOINTMENT MANAGEMENT SYSTEM

## 1. Project Overview
Appointment Management System là dự án quản lý lịch hẹn giữa bệnh nhân và bác sĩ, được xây dựng nhằm quản lý thông tin bệnh nhân, bác sĩ và lịch hẹn.
Dự án triển khai hai Backend độc lập bằng Python và Java, cùng kết nối đến một cơ sở dữ liệu MySQL.

## 2. Technologies Used
- **Python:** FastAPI
- **Java:** Spring Boot
- **Database:** MySQL
- **Java Database Access:** JDBC (JdbcTemplate)
- **Build Tool:** Maven
- **API Testing:** Postman

## 3. Project Structure
AppointmentManagement/
│
├── python/                     # Python FastAPI Backend
│
├── java/
│   └── appointment-management/ # Java Spring Boot Backend
│
├── .gitignore
└── README.md

## 4. Database Design
Dự án sử dụng MySQL với 3 bảng chính:
- **Patients:** Lưu trữ thông tin bệnh nhân.
- **Doctors:** Lưu trữ thông tin bác sĩ.
- **Appointments:** Quản lý lịch hẹn, bao gồm bệnh nhân, bác sĩ, thời gian, lý do và trạng thái lịch hẹn.

## 5. Features
### 5.1. Patient Management
- Thêm bệnh nhân.
- Hiển thị danh sách bệnh nhân.
- Xem thông tin bệnh nhân theo ID.
- Cập nhật thông tin bệnh nhân.
- Xóa bệnh nhân.

### 5.2. Doctor Management
- Thêm bác sĩ.
- Hiển thị danh sách bác sĩ.
- Xem thông tin bác sĩ theo ID.
- Cập nhật thông tin bác sĩ.
- Xóa bác sĩ.

### 5.3. Appointment Management
- Tạo lịch hẹn.
- Hiển thị danh sách lịch hẹn.
- Xem thông tin lịch hẹn theo ID.
- Cập nhật thông tin lịch hẹn.
- Xóa lịch hẹn.

## 6. API Endpoints

Các API được tổ chức theo cấu trúc RESTful và sử dụng tiền tố `/api/`.

| Method | Endpoint | Chức năng |
|---|---|---|
| POST | `/api/patients` | Thêm bệnh nhân |
| GET | `/api/patients` | Lấy danh sách bệnh nhân |
| GET | `/api/patients/{id}` | Lấy bệnh nhân theo ID |
| PUT | `/api/patients/{id}` | Cập nhật bệnh nhân |
| DELETE | `/api/patients/{id}` | Xóa bệnh nhân |
| POST | `/api/doctors` | Thêm bác sĩ |
| GET | `/api/doctors` | Lấy danh sách bác sĩ |
| GET | `/api/doctors/{id}` | Lấy bác sĩ theo ID |
| PUT | `/api/doctors/{id}` | Cập nhật bác sĩ |
| DELETE | `/api/doctors/{id}` | Xóa bác sĩ |
| POST | `/api/appointments` | Tạo lịch hẹn |
| GET | `/api/appointments` | Lấy danh sách lịch hẹn |
| GET | `/api/appointments/{id}` | Lấy lịch hẹn theo ID |
| PUT | `/api/appointments/{id}` | Cập nhật lịch hẹn |
| DELETE | `/api/appointments/{id}` | Xóa lịch hẹn |

## 7. Installation and Setup

### 7.1. Prerequisites
- Python
- Java JDK
- Maven
- MySQL Server

### 7.2. Database Configuration
1. Tạo database `appointment_management` trong MySQL.
2. Chạy file SQL để tạo các bảng.
3. Tạo file `.env` riêng cho từng Backend.
4. Cấu hình thông tin kết nối MySQL.

### 7.3. Run Python Backend
1. Di chuyển vào thư mục `python`.
2. Cài đặt các thư viện cần thiết.
3. Khởi chạy ứng dụng FastAPI.

### 7.4. Run Java Backend
1. Di chuyển vào thư mục `java/appointment-management`.
2. Cấu hình thông tin kết nối database.
3. Khởi chạy ứng dụng bằng Maven hoặc IDE.

## 8. Remaining Tasks
### 8.1. Python Backend
- [ ] Kiểm tra số lượng ký tự của các trường dữ liệu (Fields).
- [ ] Kiểm tra các giá trị được phép sử dụng trong các trường dữ liệu, ví dụ: `gender`.
- [ ] Kiểm tra tình trạng trùng lịch hẹn.
- [ ] Bổ sung thông báo lỗi riêng biệt cho từng trường hợp:
  - Số điện thoại không đúng định dạng.
  - Số lượng ký tự vượt quá giới hạn quy định trong database.
- [ ] Triển khai phân quyền người dùng (Authorization).
- [ ] Triển khai xác thực đăng nhập bằng Token (Authentication).

### 8.2. Java Backend
- [ ] Kiểm tra số lượng ký tự của các trường dữ liệu (Fields).
- [ ] Kiểm tra định dạng số điện thoại.
- [ ] Kiểm tra các giá trị được phép sử dụng trong các trường dữ liệu, ví dụ: `gender`.
- [ ] Kiểm tra tình trạng trùng lịch hẹn.
- [ ] Bổ sung thông báo lỗi riêng biệt cho từng trường hợp:
  - Số điện thoại không đúng định dạng.
  - Số lượng ký tự vượt quá giới hạn quy định trong database.
- [ ] Triển khai phân quyền người dùng (Authorization).
- [ ] Triển khai xác thực đăng nhập bằng Token (Authentication).

## 9. Author

Dự án cá nhân được thực hiện nhằm thực hành xây dựng REST API, kết nối cơ sở dữ liệu và phát triển Backend bằng Python và Java.