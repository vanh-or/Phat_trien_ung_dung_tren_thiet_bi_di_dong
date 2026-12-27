# StudyPlanner — Ứng dụng Quản lý Lịch học & Bài tập Sinh viên

Ứng dụng Android được phát triển theo phương pháp **Vibe Coding** cùng AI (Google AI Studio) và biên dịch bằng **Android Studio** (Kotlin + Jetpack Compose + Material 3).

## Thông tin tác giả
- **Họ và tên:** Phạm Thị Vân Anh
- **Mã sinh viên:** K235480106003
- **Lớp:** K59KTP.K01
- **Học phần:** Phát triển ứng dụng trên thiết bị di động (Android) — Mã TEE0419

## Ý tưởng ứng dụng
Sinh viên thường có nhiều bài tập, đồ án và lịch kiểm tra từ các môn học khác nhau. **StudyPlanner** giúp ghi nhanh danh sách bài tập theo từng môn học, phân loại mức độ ưu tiên, theo dõi tiến độ hoàn thành và lưu trữ cục bộ ngay trên điện thoại Android mà không cần kết nối mạng.

## Chức năng chính
- **Thêm, chỉnh sửa và xóa bài tập:** Nhập môn học, nội dung bài tập, hạn nộp (kèm gợi ý nhanh) và mức độ ưu tiên (**Cao / Trung bình / Thấp**).
- **Đánh dấu hoàn thành:** Tick checkbox trực tiếp trên từng thẻ bài tập.
- **Bộ lọc thông minh:** Lọc nhanh danh sách theo **Tất cả**, **Chưa xong**, **Đã xong** kèm số lượng từng nhóm.
- **Thanh tiến độ học tập:** Hiển thị tỷ lệ hoàn thành (`đã xong / tổng số`) trực quan ở đầu màn hình.
- **Lưu trữ cục bộ (Offline):** Sử dụng `SharedPreferences` + JSON (`org.json`) có sẵn trong Android SDK, đảm bảo dữ liệu được giữ nguyên sau khi đóng và mở lại ứng dụng.
- **Thông tin tác giả tích hợp:** Xem thông tin sinh viên và học phần ngay trên thanh tiêu đề ứng dụng.

## Cấu trúc mã nguồn
```text
StudyPlanner/
├── app/src/main/java/com/vananh/studyplanner/
│   ├── MainActivity.kt
│   ├── model/StudyTask.kt
│   ├── data/TaskStorage.kt
│   └── ui/
│       ├── StudyPlannerScreen.kt
│       ├── components/TaskCard.kt
│       ├── components/TaskDialog.kt
│       └── theme/{Color.kt, Theme.kt, Type.kt}
├── README.md
├── nhatky.md
└── images/
```

## Hướng dẫn mở và chạy bằng Android Studio
1. Clone repository về máy hoặc chọn **Get from VCS** trong Android Studio.
2. Chờ Android Studio đồng bộ Gradle (Gradle Sync) với `compileSdk = 34`, `minSdk = 24`, JDK 17.
3. Chọn **Build > Build Bundle(s) / APK(s) > Build APK(s)** để xuất file `.apk` hoặc nhấn **Run** để chạy trên điện thoại thật / máy ảo Android Emulator.

## Tài liệu kèm theo
- Nhật ký thực hiện chi tiết quá trình làm bài: [nhatky.md](nhatky.md)
- Thư mục ảnh minh họa: `images/`
