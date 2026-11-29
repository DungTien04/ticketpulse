# Prompt Template — Bước 2: Technical Design & Plan (Chưa Viết Code!)

> **Cách dùng:** Dán prompt này cùng nội dung file Spec (`/docs/specs/<tinh-nang>.md`) và yêu cầu AI đọc `AGENTS.md` trước.

---

```text
Hãy đọc kỹ file `AGENTS.md` và file Spec đính kèm.

QUAN TRỌNG: CHƯA viết bất kỳ dòng code Java nào ở bước này.
Hãy đề xuất bản thiết kế kỹ thuật (Technical Plan) ngắn gọn gồm đúng 6 mục sau để tôi review và phê duyệt trước:

1. **Database & Indexing:** Cần bảng/cột/constraint/index nào? (Nếu cần Flyway migration mới, chỉ rõ tên file và các constraint bảo vệ toàn vẹn dữ liệu).
2. **Transaction & Locking Boundary:** Hàm Service nào mở `@Transactional`? `readOnly` hay read-write? Có nguy cơ race condition, deadlock, hay connection pool starvation không? Chọn chiến lược khóa nào và TẠI SAO?
3. **Query & Performance:** Liệt kê chính xác các câu SQL sẽ chạy cho 1 request. Đảm bảo không có N+1, không có warning `HHH90003004`.
4. **Security & Authorization:** Ai được gọi? Chống IDOR / User Enumeration / Token abuse như thế nào?
5. **Danh sách file sẽ tạo/sửa (Small-Slice):** Liệt kê rõ từng file (tối đa 3–5 file cho lát cắt hiện tại).
6. **Trade-offs & Test Plan:** Điểm đánh đổi của thiết kế này là gì? Liệt kê các Testcontainers Integration Test (và Concurrent Test nếu cần) sẽ viết để chứng minh nó đúng.

Hãy đặt câu hỏi làm rõ nếu Spec còn điểm mơ hồ.
```
