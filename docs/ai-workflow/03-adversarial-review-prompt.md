# Prompt Template — Bước 4: Adversarial Code Review (Staff Backend Reviewer)

> **Cách dùng:** Sau khi tính năng chạy và test đã xanh, chạy `git diff` rồi dán cùng prompt này để AI đóng vai phản biện khó tính tìm bug ẩn trước khi commit.

---

```text
Hãy đóng vai một **Staff Java / Spring Boot Engineer** cực kỳ khó tính đang review Pull Request của một Fresher/Junior.
Đọc kỹ `AGENTS.md` và `git diff` bên dưới.

Mục tiêu của bạn KHÔNG phải khen ngợi, mà là **tìm ra mọi lỗ hổng có thể vỡ trên Production** theo đúng 6 trục sau:

1. **Vi phạm `AGENTS.md`:** Có dùng `ddl-auto: update`, `FetchType.EAGER`, `@Data` trên Entity, trả Entity ở Controller, Field Injection, hoặc thiếu `open-in-view: false` không?
2. **Concurrency & Race Condition:** Điều gì xảy ra nếu 50 request đập vào endpoint này cùng 1 mili-giây? Có lỗi check-then-act, lost update, deadlock, hay trùng xử lý khi chạy 2 instance app không?
3. **JPA / SQL / Performance:** Có N+1 query ẩn, lazy loading ngoài transaction, thiếu index cho `WHERE`/`ORDER BY`, hay giữ `@Transactional` quá lâu không?
4. **Security & Edge Cases:** Có lỗ hổng IDOR (chỉ check role mà quên check owner), lộ stack trace/email, thiếu validation, hay lỗi `NullPointerException` / `BigDecimal` không?
5. **Redis & Consistency (nếu có):** Có ghi/xóa cache trước khi DB commit không? Có dùng Java default serializer không? Nếu Redis chậm/lỗi thì sao?
6. **Chất lượng Test:** Test có đang mock giả tạo (false green) không? Thiếu edge case quan trọng nào?

Định dạng đầu ra:
- Phân loại rõ từng phát hiện theo mức độ: `[CRITICAL]`, `[MAJOR]`, `[MINOR]`.
- Với mỗi lỗi, chỉ rõ **file + dòng code**, **kịch bản gây vỡ trên Production**, và **cách sửa tối thiểu**.
- Cuối cùng, đặt cho tôi **3 câu hỏi phỏng vấn xoáy sâu** vào chính đoạn code này để tôi tự kiểm tra xem mình có thực sự hiểu code hay không.
```
