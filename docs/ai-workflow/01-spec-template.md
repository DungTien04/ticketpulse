# Feature Mini-Spec Template (Bước 1 — Trước Khi Để AI Viết Bất Kỳ Dòng Code Nào)

> **Quy tắc:** Hoàn thành file này trong 8–10 phút. Copy file này sang `/docs/specs/<ten-tinh-nang>.md` cho mỗi tính năng mới.

## 1. Mục Tiêu Nghiệp Vụ (1–2 câu)
- Tính năng này giải quyết bài toán gì cho người dùng / hệ thống?

## 2. API Contract
- **Endpoint:** `POST /api/v1/...`
- **Auth / Permission:** (Public / Authenticated / Role + Ownership rule cụ thể)
- **Headers bắt buộc:** (ví dụ: `Authorization: Bearer ...`, `Idempotency-Key: <uuid>`)
- **Request Body (JSON):**
  ```json
  {
  }
  ```
- **Success Response (`200` / `201`):**
  ```json
  {
  }
  ```
- **Error Responses (RFC 7807 `ProblemDetail`):**
  - `400 Bad Request`: Khi nào?
  - `401 Unauthorized` / `403 Forbidden`: Khi nào?
  - `409 Conflict`: Khi nào?
  - `429 Too Many Requests`: Khi nào?

## 3. Edge Cases & Failure Modes (BẮT BUỘC liệt kê tối thiểu 5 case)
1. [ ] Dữ liệu đầu vào rỗng / âm / vượt giới hạn?
2. [ ] 2 hoặc 50 request giống nhau đến cùng 1 mili-giây (Concurrency / Double-click)?
3. [ ] User hợp lệ nhưng cố truy cập/sửa tài nguyên của User khác (IDOR)?
4. [ ] DB lỗi / Transaction rollback giữa chừng -> Redis / Side-effect có bị dữ liệu bẩn không?
5. [ ] Tài nguyên không tồn tại / đã hết hạn / sai trạng thái?

## 4. Non-Functional Requirements
- **Số lượng SQL query tối đa cho phép:** (ví dụ: `<= 2` queries)
- **Yêu cầu Index DB:** (nếu có)
- **Caching / Locking:** (nếu có)

## 5. Acceptance Criteria (Tiêu Chí Nghiệm Thu — Có Thể Kiểm Chứng Bằng Test)
- [ ] Happy path pass bằng Testcontainers Integration Test.
- [ ] Tất cả Edge Cases mục 3 có test chứng minh.
- [ ] Không vi phạm bất kỳ quy tắc nào trong `AGENTS.md`.

## 6. Out of Scope (KHÔNG Làm Trong Lát Cắt Này)
- Liệt kê những thứ cố tình loại bỏ để giữ phạm vi gọn trong 45 phút.
