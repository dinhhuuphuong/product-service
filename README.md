# 🚀 Hướng dẫn chạy project bằng Docker

## 📦 Yêu cầu

* Đã cài đặt Docker & Docker Compose

---

## 🛠️ Bước 1: Build và start project

Chạy lệnh sau để build và khởi động toàn bộ hệ thống:

```bash
docker compose up --build
```

> Lệnh này sẽ:
>
> * Build image cho service `web`
> * Khởi động các container: `web`, `mariadb`, `redis`, `adminer`

---

## 🌐 Bước 2: Kiểm tra API

Sau khi container chạy thành công, kiểm tra API:

```
http://localhost:8084/health
```

👉 Nếu trả về `200 OK` → project đã start thành công

---

## 🗄️ Bước 3: Truy cập database UI

Mở trình duyệt và truy cập:

```
http://localhost:9999
```

### Thông tin đăng nhập:

* **System**: MySQL
* **Server**: mariadb
* **Username**: root (hoặc admin nếu bạn config)
* **Password**: root@123
* **Database**: cosmetics_db

---

## 📥 Bước 4: Import dữ liệu (lần đầu)

* Sau khi đăng nhập Adminer
* Chọn database `cosmetics_db`
* Import file `.sql` để khởi tạo dữ liệu ban đầu

---

## ✅ Hoàn tất

Sau khi import dữ liệu:

* API đã sẵn sàng sử dụng
* Có thể test các endpoint khác

---

## ⚠️ Lưu ý

* Nếu API không connect được DB:

  * Kiểm tra container `mariadb` đã chạy chưa:

    ```bash
    docker ps
    ```
  * Xem log:

    ```bash
    docker logs mariadb
    ```

* Nếu port bị conflict:

  * Đảm bảo các port `8084`, `3306`, `9999`, `6379` chưa bị dùng

---

## 🧹 Dừng project

```bash
docker compose down
```

---

## 🔥 Tip

Nếu muốn reset database:

```bash
docker compose down -v
```

→ Xóa toàn bộ volume và dữ liệu cũ
