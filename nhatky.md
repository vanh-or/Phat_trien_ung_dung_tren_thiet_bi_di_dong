# Nhật ký thực hiện Bài tập số 2: Vibe coding ứng dụng Android với AI Studio

- **Họ và tên:** Phạm Thị Vân Anh
- **Mã sinh viên:** K235480106003
- **Lớp:** K59KTP.K01
- **Học phần:** Phát triển ứng dụng trên thiết bị di động (Android) — Mã TEE0419
- **Tên sản phẩm:** StudyPlanner — Ứng dụng Quản lý Lịch học & Bài tập Sinh viên

---

## Bước 1. Xây dựng prompt

### 1.1. Ý tưởng ban đầu và yêu cầu đặt ra
- **Ý tưởng:** Xây dựng ứng dụng Android gọn nhẹ, thiết thực cho sinh viên mang tên **StudyPlanner** để quản lý danh sách bài tập, hạn nộp và mức độ ưu tiên theo từng môn học.
- **Yêu cầu giao diện & chức năng:**
  - Giao diện Material Design 3 hoàn toàn bằng tiếng Việt, hỗ trợ chế độ Sáng/Tối.
  - Có thẻ tổng quan tiến độ (`số bài đã hoàn thành / tổng số`), bộ lọc nhanh (**Tất cả / Chưa xong / Đã xong**).
  - Cho phép thêm mới, bấm vào thẻ để chỉnh sửa, đánh dấu hoàn thành hoặc xóa bài tập.
  - Có cửa sổ hiển thị thông tin tác giả ngay trong ứng dụng.
- **Yêu cầu kỹ thuật:** Sử dụng Kotlin + Jetpack Compose (`compileSdk = 34`, `minSdk = 24`), lưu dữ liệu cục bộ bằng `SharedPreferences` kết hợp `org.json` để dự án ít phụ thuộc thư viện ngoài và biên dịch ổn định trong Android Studio.

### 1.2. Quá trình trao đổi với công cụ AI và prompt cuối cùng
Qua quá trình trao đổi để chuẩn hóa cấu trúc dự án Gradle Kotlin DSL (`settings.gradle.kts`, `gradle/libs.versions.toml`, `app/build.gradle.kts`) và các thành phần giao diện (`TaskCard`, `TaskDialog`, `StudyPlannerScreen`), tôi chốt prompt hoàn chỉnh dùng cho Google AI Studio:

> Hãy đóng vai chuyên gia phát triển ứng dụng Android (Kotlin + Jetpack Compose + Material 3). Tạo mã nguồn đầy đủ cho ứng dụng **StudyPlanner** (Quản lý lịch học & bài tập sinh viên) với thông tin tác giả: Phạm Thị Vân Anh - MSSV: K235480106003 - Lớp: K59KTP.K01. Yêu cầu: `compileSdk = 34`, `minSdk = 24`, lưu dữ liệu cục bộ bằng SharedPreferences + JSON (`org.json`), hỗ trợ thêm/sửa/xóa bài tập, lọc theo trạng thái (Tất cả / Chưa xong / Đã xong), đánh dấu hoàn thành, thanh tiến độ học tập, giao diện tiếng Việt Material 3 và sinh kèm file `README.md`.

<img src="images/01-y-tuong-prompt.png" width="600" alt="Ý tưởng và xây dựng prompt">

---

## Bước 2. Sinh mã nguồn bằng Google AI Studio & Push lên GitHub

1. Truy cập [aistudio.google.com](https://aistudio.google.com), dán prompt đã tinh chỉnh ở Bước 1 để sinh mã nguồn ứng dụng **StudyPlanner** và file `README.md`.
2. Kiểm tra đầy đủ cấu trúc dự án Android (`MainActivity.kt`, `StudyTask.kt`, `TaskStorage.kt`, `StudyPlannerScreen.kt`, `AndroidManifest.xml`, các file Gradle) và thông tin tác giả trong `README.md`.

<img src="images/02-aistudio-sinh-code.png" width="600" alt="Google AI Studio sinh mã nguồn">

3. Tạo repository chế độ **Public** trên GitHub, đẩy toàn bộ mã nguồn, `README.md`, `nhatky.md` và thư mục `images/` lên GitHub.

<img src="images/03-push-github.png" width="600" alt="Push mã nguồn lên GitHub">

---

## Bước 3. Biên dịch bằng Android Studio

1. Mở **Android Studio**, chọn **Get from VCS** để clone repository từ GitHub về máy (hoặc mở thư mục dự án).
2. Chờ Android Studio tải và đồng bộ Gradle thành công (**Gradle Sync**).
3. Chọn menu **Build > Build Bundle(s) / APK(s) > Build APK(s)** để biên dịch ra file `.apk` và kiểm tra thông báo `BUILD SUCCESSFUL`.

<img src="images/04-android-studio-build.png" width="600" alt="Biên dịch APK trong Android Studio">

---

## Bước 4. Chạy thử ứng dụng

1. Cài đặt và chạy thử ứng dụng **StudyPlanner** trên điện thoại Android thật (qua cáp USB bật *USB debugging*) hoặc trên máy ảo Android Emulator.
2. Kiểm tra các chức năng thực tế: xem tiến độ học tập, thêm bài tập mới, chỉnh sửa bài tập, đánh dấu hoàn thành, lọc theo trạng thái, tắt ứng dụng mở lại để kiểm tra dữ liệu vẫn được lưu trữ thành công.

<img src="images/05-app-chay-tren-dien-thoai.png" width="600" alt="Ứng dụng StudyPlanner chạy trên thiết bị">
