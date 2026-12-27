# Bước 1: Ý tưởng & Prompt hoàn chỉnh cho Google AI Studio

## 1. Ý tưởng ứng dụng gợi ý
- **Tên ứng dụng:** StudyPlanner (Quản lý lịch học & bài tập sinh viên)
- **Lý do chọn:** Giao diện hiện đại (Material Design 3), chạy offline hoàn toàn (không cần API key hay backend), rất dễ biên dịch ra file APK trên Android Studio và dễ chụp màn hình minh họa.

---

## 2. Prompt chuẩn để dán vào Google AI Studio (`aistudio.google.com`)

```text
Hãy đóng vai chuyên gia phát triển ứng dụng Android (Kotlin + Jetpack Compose + Material 3).
Hãy tạo mã nguồn đầy đủ cho một ứng dụng Android hoàn chỉnh, có thể mở trực tiếp và build thành công ra file APK bằng Android Studio (Gradle Kotlin DSL).

1. Thông tin dự án & Tác giả (đưa vào README.md):
- Tên ứng dụng: StudyPlanner
- Tác giả: Phạm Thị Vân Anh
- MSSV: K235480106003
- Lớp: K59KTP.K01
- Học phần: Phát triển ứng dụng trên thiết bị di động (Android) - Mã TEE0419

2. Yêu cầu kỹ thuật bắt buộc (để build không lỗi):
- Ngôn ngữ: Kotlin, UI bằng Jetpack Compose + Material 3.
- compileSdk = 34, targetSdk = 34, minSdk = 24.
- Không dùng thư viện ngoài phức tạp hay API cần key; lưu dữ liệu cục bộ bằng SharedPreferences hoặc DataStore/Gson hoặc Room đơn giản (ưu tiên SharedPreferences + JSON bằng org.json có sẵn trong Android SDK để giảm tối đa lỗi dependency Gradle).
- Cấu trúc chuẩn Android Studio project gồm: settings.gradle.kts, build.gradle.kts (project & app), gradle/libs.versions.toml (hoặc dependency tường minh), AndroidManifest.xml, MainActivity.kt, theme, model, viewmodel/state.

3. Yêu cầu chức năng của ứng dụng StudyPlanner:
- Màn hình chính hiển thị:
  + Thanh tiêu đề (TopAppBar) tên "StudyPlanner" và badge thống kê nhanh: Tổng số việc / Đã hoàn thành.
  + Bộ lọc nhanh dạng Chip: Tất cả | Chưa xong | Đã xong.
  + Danh sách công việc/bài tập (LazyColumn), mỗi thẻ hiển thị: Tên môn học, Nội dung bài tập, Hạn nộp (ngày/giờ), Mức ưu tiên (Cao/Trung bình/Thấp với màu phân biệt), Checkbox đánh dấu hoàn thành và nút Xóa.
- Nút FloatingActionButton (+) mở Dialog thêm bài tập mới (nhập: Môn học, Tiêu đề bài tập, Hạn nộp, Mức ưu tiên).
- Cho phép bấm vào thẻ để chỉnh sửa bài tập.
- Dữ liệu được lưu tự động xuống máy để khi tắt app mở lại không bị mất.
- Giao diện tiếng Việt hoàn toàn, sạch đẹp, hỗ trợ Light/Dark theme.

4. Yêu cầu đầu ra:
- Xuất đầy đủ nội dung từng file kèm đường dẫn rõ ràng.
- Sinh kèm file README.md giới thiệu tên ứng dụng, ý tưởng, chức năng chính và thông tin tác giả (Phạm Thị Vân Anh - K235480106003 - K59KTP.K01).
```
