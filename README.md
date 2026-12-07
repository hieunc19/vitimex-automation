# Vitimex Automation — CI/CD demo

Maven project dùng Selenium WebDriver và JUnit 5. GitHub Actions tự động build và chạy test mỗi khi push lên `main` hoặc mở pull request vào `main`.

## Chạy test trên máy

Yêu cầu: JDK 17 trở lên, Maven và Google Chrome.

```bash
mvn --batch-mode test
```

Test mở trang Vitimex bằng Chrome headless khi chạy trong CI và kiểm tra trình duyệt đã điều hướng tới `https://vitimex.com.vn/`.

## Workflow CI

Workflow ở `.github/workflows/ci.yml` thực hiện:

1. Lấy mã nguồn từ repository.
2. Cài Java 17 và cache thư viện Maven.
3. Chạy `mvn --batch-mode test`.

## Kịch bản demo cho lớp

1. Mở repository GitHub, chọn tab **Actions** và mở lần chạy mới nhất.
2. Cho sinh viên xem các bước **Checkout source**, **Set up Java 17**, **Build and test** đều có dấu xanh.
3. Nói rõ workflow được kích hoạt bởi sự kiện `push` hoặc `pull_request` trên `main`.
4. Để minh họa kiểm thử phát hiện lỗi, tạm sửa assertion trong test thành điều kiện sai, chạy `mvn test` để thấy test đỏ. Hoàn tác thay đổi, chạy lại để thấy xanh.
5. Khi push một commit mới, quay lại **Actions** để quan sát GitHub tự chạy workflow lần nữa.
# vitimex-automation
