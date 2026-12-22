# MailServer - Hệ Thống Mail Server & Client (Java Swing)

Dự án mô phỏng hệ thống **Mail Server** hỗ trợ các giao thức **SMTP, POP3, IMAP** cùng giao diện người dùng **Mail Client** và bảng điều khiển quản trị **Server Administration Dashboard** viết bằng Java 17 (Swing) và cơ sở dữ liệu MySQL.

---

## 1. Yêu cầu cài đặt (Prerequisites)

Trước khi chạy dự án sau khi `git clone`, máy tính cần cài đặt sẵn:

1. **Java JDK 17** trở lên
   - Kiểm tra bằng lệnh: `java -version`
   - Đảm bảo đã cấu hình biến môi trường `JAVA_HOME` và thêm vào `PATH`.
2. **Apache Maven 3.6+**
   - Dùng để tự động tải thư viện (`mysql-connector-j`, `angus-mail`, `pdfbox`) và biên dịch/chạy dự án.
   - Kiểm tra bằng lệnh: `mvn -v`
   - *(Gợi ý: Nếu mở dự án bằng IntelliJ IDEA hoặc Eclipse, bạn cũng có thể dùng Maven tích hợp sẵn trong IDE).*
3. **MySQL Server 8.0+**
   - File `db.sql` sử dụng bảng mã `utf8mb4_0900_ai_ci` của **MySQL 8.0 trở lên** (khuyến nghị dùng MySQL Community Server 8.0+ hoặc Laragon/WAMP có MySQL 8+).

---

## 2. Hướng dẫn cài đặt sau khi Clone

### Bước 1: Clone mã nguồn
```bash
git clone https://github.com/anhhungbanghe/mail_server.git
cd mail_server
```

### Bước 2: Khởi tạo cơ sở dữ liệu MySQL
1. Mở MySQL Workbench, phpMyAdmin hoặc MySQL CLI và tạo database tên là **`mail_server`**:
   ```sql
   CREATE DATABASE IF NOT EXISTS mail_server
     CHARACTER SET utf8mb4
     COLLATE utf8mb4_0900_ai_ci;
   ```
2. Import dữ liệu và cấu trúc bảng từ file [`db.sql`](db.sql) vào database `mail_server`:
   ```bash
   mysql -u root -p mail_server < db.sql
   ```
3. Mở file [`src/main/java/com/mailserver/database/DatabaseConnection.java`](src/main/java/com/mailserver/database/DatabaseConnection.java) và cập nhật `USER` / `PASSWORD` đúng với MySQL trên máy của bạn:
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/mail_server";
   private static final String USER = "root";
   private static final String PASSWORD = ""; // Điền mật khẩu MySQL của bạn vào đây
   ```

### Bước 3: Cấu hình IP & Port kết nối
Mở file [`src/main/java/com/mailserver/ServerConfig.java`](src/main/java/com/mailserver/ServerConfig.java):
- **Nếu chạy cả Server và Client trên cùng 1 máy**: Đổi `serverHost` thành `"127.0.0.1"` (hoặc nhập `127.0.0.1` vào ô **Server IP Address** trên màn hình đăng nhập Client).
- **Nếu chạy qua mạng LAN giữa nhiều máy**: Đặt `serverHost` là địa chỉ IPv4 LAN của máy chạy Server (ví dụ `"192.168.1.5"`), và mở Firewall trên máy Server cho các cổng sau:

| Dịch vụ | Hằng số | Cổng mặc định |
| :--- | :--- | :---: |
| Mail Service (Custom TCP) | `MAIL_PORT` | `2525` |
| SMTP Server | `SMTP_PORT` | `2526` |
| POP3 Server | `POP3_PORT` | `1110` |
| IMAP Server | `IMAP_PORT` | `1430` |

*(Tùy chọn) Gửi thư ra Gmail thật*: Mở file [`src/main/java/com/mailserver/SMTPConfig.java`](src/main/java/com/mailserver/SMTPConfig.java) và điền Gmail `USERNAME` cùng `APP_PASSWORD` (Mật khẩu ứng dụng 16 ký tự của Google) nếu muốn gửi mail từ hệ thống tới địa chỉ `@gmail.com`. Không nên commit mật khẩu thật lên Git.

---

## 3. Cách biên dịch và chạy chương trình

### Cách 1: Chạy bằng câu lệnh Maven (Mọi hệ điều hành)

1. **Tải thư viện và biên dịch dự án** (lần đầu tiên sẽ mất ít phút để Maven tải dependencies):
   ```bash
   mvn clean package
   ```
2. **Bước 1 — Khởi động các dịch vụ Mail Server (Bắt buộc chạy trước)**:
   ```bash
   mvn exec:java -Dexec.mainClass=com.mailserver.Main
   ```
3. **Bước 2 — Mở giao diện Mail Client** (mở một cửa sổ terminal mới):
   ```bash
   mvn exec:java -Dexec.mainClass=com.mailserver.client.MailClientGUI
   ```
4. *(Tùy chọn)* **Mở bảng điều khiển Quản trị Server (Admin GUI)** để xem thống kê, quản lý tài khoản, email và xuất báo cáo PDF:
   ```bash
   mvn exec:java -Dexec.mainClass=com.mailserver.server.ServerGUI
   ```

### Cách 2: Chạy nhanh bằng file Script
- **Trên Windows**:
  1. Chạy `server.bat` để bật các cổng dịch vụ Mail Server (`Main`).
  2. Chạy `client.bat` để mở giao diện quản trị (`ServerGUI`) và ứng dụng người dùng (`MailClientGUI`).
- **Trên Linux / macOS**:
  ```bash
  chmod +x server.sh client.sh
  ./server.sh
  # Mở terminal khác:
  ./client.sh
  ```

---

## 4. Tài khoản mẫu để đăng nhập thử

Sau khi import `db.sql`, bạn có thể đăng nhập trên **Mail Client** bằng một trong các tài khoản có sẵn sau (nhập **Username** khi đăng nhập):

| Username (Đăng nhập) | Địa chỉ Email | Mật khẩu |
| :--- | :--- | :---: |
| `van_an` | `van_an@mail.local` | `123` |
| `thi_mai` | `thi_mai@mail.local` | `123` |
| `hoang_nam` | `hoang_nam@mail.local` | `123` |
| `thu_trang` | `thu_trang@mail.local` | `123` |
| `minh_duc` | `minh_duc@mail.local` | `123` |

*(Ngoài ra bạn có thể đăng ký tài khoản mới trực tiếp trên màn hình đăng ký của ứng dụng).*

---

## 5. Cấu trúc thư mục chính

```text
MailServer/
├── src/main/java/com/mailserver/
│   ├── Main.java               # Điểm khởi chạy các dịch vụ Socket (Mail, SMTP, POP3, IMAP)
│   ├── ServerConfig.java       # Cấu hình IP và các cổng giao thức
│   ├── server/                 # Xử lý giao thức phía Server & giao diện Admin (ServerGUI)
│   ├── client/                 # Giao diện người dùng Swing (MailClientGUI, MainMailGUI) & Client giao thức
│   ├── dao/                    # Tầng truy xuất dữ liệu (UserDAO, EmailDAO, AttachmentDAO)
│   ├── database/               # Cấu hình kết nối JDBC MySQL (DatabaseConnection)
│   └── model/                  # Các lớp thực thể (User, Email, Attachment)
├── db.sql                      # Script khởi tạo bảng & dữ liệu mẫu tiếng Việt
├── pom.xml                     # Cấu hình Maven & danh sách thư viện
├── server.bat / server.sh      # Script khởi động nhanh Mail Server
└── client.bat / client.sh      # Script khởi động nhanh giao diện Client
```
