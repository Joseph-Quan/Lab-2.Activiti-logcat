# Activity-Logcat: Minh họa Vòng đời Activity (Activity Lifecycle)

Dự án này giúp bạn hiểu rõ cách thức hoạt động của vòng đời Activity trong Android thông qua việc ghi Logcat và hiển thị trạng thái trực tiếp trên giao diện người dùng (UI).

## 🚀 Tính năng
- **Ghi log chi tiết:** Theo dõi các trạng thái `onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onRestart`, `onDestroy` trong cửa sổ Logcat.
- **Cập nhật UI thời gian thực:** Trạng thái hiện tại của Activity được hiển thị ngay trên màn hình ứng dụng thông qua một `TextView`.

## 📸 Hình ảnh minh họa

### 1. Giao diện ứng dụng
Chèn hình ảnh chụp màn hình ứng dụng của bạn ở đây:
![App Screenshot](img.png)
*(Lưu ý: Bạn cần tạo thư mục `screenshots` và thêm ảnh vào để hiển thị)*

### 2. Theo dõi qua Logcat
Sử dụng bộ lọc (filter) với từ khóa `MainActivityLifecycle` để xem log:
![Logcat Screenshot](screenshots/logcat_screen.png)

## 🛠 Cách sử dụng
1. **Mở Logcat:** Trong Android Studio, mở tab **Logcat** ở phía dưới.
2. **Lọc log:** Nhập `MainActivityLifecycle` vào ô tìm kiếm.
3. **Thao tác với ứng dụng:**
   - Mở ứng dụng (onCreate -> onStart -> onResume).
   - Nhấn nút Home (onPause -> onStop).
   - Mở lại ứng dụng từ đa nhiệm (onRestart -> onStart -> onResume).
   - Nhấn nút Back để đóng ứng dụng (onPause -> onStop -> onDestroy).

## 📄 Mã nguồn chính
- **UI:** `app/src/main/res/layout/activity_main.xml`
- **Logic:** `app/src/main/java/com/example/activity_logcat/MainActivity.kt`

---
*Chúc bạn học lập trình Android vui vẻ!*
