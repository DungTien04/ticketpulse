# Feature Mini-Spec : Book order ticket for event

## 1. Mục Tiêu Nghiệp Vụ (1–2 câu)
- Tính năng này cho phép Customer đặt vé để tham gia sự kiện . Customer chọn loại vé, nhập số lượng, hệ thống trừ kho rồi tạo đơn chờ thanh toán.

## 2. API Contract
- **Endpoint:** `POST /api/v1/orders`
- **Auth / Permission:** Customer
- **Headers bắt buộc:**
  - `Authorization: Bearer <access_token>`
  - `Idempotency-Key: <uuid>` (bắt buộc, không rỗng; nếu gửi trùng key của cùng user -> trả về đơn hàng cũ, không trừ kho lần 2)
  - `Content-Type: application/json`
- **Request Body (JSON):**
  ```json
  {
    "ticketTypeId": 1,
    "quantity": 2
  }
  ```
- **Success Response (`201 Created`, hoặc `200 OK` khi idempotent replay):**
  - Header: `Location: /api/v1/orders/{id}`
  ```json
  {
    "id": 1,
    "eventId": 1,
    "eventTitle": "Spring Boot Summit Vietnam 2026",
    "ticketTypeId": 1,
    "ticketTypeName": "VIP",
    "quantity": 2,
    "unitPrice": 1200000.00,
    "totalAmount": 2400000.00,
    "status": "PENDING_PAYMENT",
    "createdAt": "2026-11-30T14:30:00Z",
    "expiresAt": "2026-11-30T14:35:00Z"
  }
  ```
- **Error Responses (RFC 7807 `ProblemDetail`):**
  - `400 Bad Request`: thiếu `ticketTypeId`, thiếu header `Idempotency-Key`, hoặc `quantity` không phải số nguyên trong khoảng `1..5`.
  - `401 Unauthorized`: chưa đăng nhập / token sai / hết hạn.
  - `403 Forbidden`: đã đăng nhập nhưng không có quyền.
  - `404 Not Found`: `ticketTypeId` không tồn tại.
  - `409 Conflict`: hết vé (`available_quota < quantity`), sự kiện đã diễn ra (`starts_at <= now`), hoặc sự kiện không ở trạng thái `PUBLISHED`.
  - `429 Too Many Requests`: vượt giới hạn tần suất đặt vé (Rate Limit theo User).
## 3. Edge Cases & Failure Modes (BẮT BUỘC liệt kê tối thiểu 5 case)
1. [ ] Dữ liệu đầu vào `quantity` rỗng / âm / 0
2. [ ] 50 user khác nhau cùng mua 10 vé -> đúng 10 người nhận 201, 40 người nhận 409 Conflict, available_quota == 0; còn 1 user bấm đúp gửi 5 request cùng Idempotency-Key -> chỉ trừ kho 1 lần, trả về cùng 1 orderId.
3. [ ] User khi book vé và đang trong quá trình thanh toán thì hệ thống phải có quá trình giữ vé trong thời gian thanh toán để tránh người khác lại đặt dc vé đó và sau khi hết thời gian thanh toán hoặc khách hủy yêu cầu thì mới trả vé về kho để người khác đặt
4. [ ] Đặt vé đối với các sự kiện trong quá khứ
5. [ ] Một người đặt tối đa là 5 vé cho 1 sự kiên

## 4. Non-Functional Requirements
- **Số lượng SQL query tối đa cho phép (Query Budget):** Tối đa **3–4 câu SQL** cho 1 request đặt vé thành công (không N+1, không `SELECT` thừa bảng `users` chỉ để hiển thị tên nếu chưa cần):
  1. `SELECT` kiểm tra idempotency theo `(user_id, idempotency_key)` (fast-path khi retry).
  2. `SELECT` lấy thông tin `ticket_type` + `event` (`JOIN FETCH` để check tồn tại, `price`, `starts_at`, `status`).
  3. `UPDATE ticket_types SET available_quota = available_quota - :qty WHERE id = :id AND available_quota >= :qty` (trừ kho nguyên tử).
  4. `INSERT INTO orders (...)` (tạo đơn trạng thái `PENDING_PAYMENT`, `expires_at = now + 5m`).
- **Yêu cầu Index & Constraint DB:**
  - `UNIQUE (user_id, idempotency_key)` trên bảng `orders`: vừa là **Unique Index** giúp tìm nhanh `O(log N)` khi retry, vừa là **rào chắn cuối cùng** chặn race condition khi 2 request cùng `Idempotency-Key` đến cùng 1 mili-giây.
  - `CHECK (available_quota >= 0 AND available_quota <= total_quota)` trên bảng `ticket_types`: đảm bảo ở tầng DB không bao giờ tồn tại tồn kho âm.
  - `CHECK (quantity BETWEEN 1 AND 5)` trên bảng `orders`.
  - Partial Index `CREATE INDEX idx_orders_pending_expires ON orders (expires_at) WHERE status = 'PENDING_PAYMENT'`: chuẩn bị sẵn cho Worker hủy đơn hết hạn quét siêu nhanh (chỉ index các đơn đang chờ thanh toán, không tốn dung lượng cho hàng triệu đơn đã `CONFIRMED`/`EXPIRED`).
- **Caching / Locking:**
  - **Không cache tồn kho (`available_quota`) bằng Cache-Aside thường** trong luồng đặt vé (vì dữ liệu đổi từng mili-giây, đọc từ cache cũ sẽ gây sai lệch).
  - **Locking chính:** Atomic Conditional Update ở PostgreSQL (`WHERE id = :id AND available_quota >= :qty`) — Postgres tự giữ row-level lock ngắn nhất có thể trong đúng câu `UPDATE`, đảm bảo **0% oversell** mà không gây deadlock nhiều bảng. *(Sẽ benchmark so sánh thêm với Pessimistic Lock, Optimistic Lock `@Version`, và Redis Lua Script ở Tuần 4).*
  - **Transaction Boundary:** Bọc toàn bộ bước trừ kho + tạo đơn trong 1 `@Transactional` duy nhất, ngắn gọn (< 50ms), **cấm tuyệt đối** gọi HTTP ngoài hay gửi email bên trong transaction.

## 5. Acceptance Criteria (Tiêu Chí Nghiệm Thu — Có Thể Kiểm Chứng Bằng Test)
- [ ] Happy path pass bằng Testcontainers Integration Test.
- [ ] Tất cả Edge Cases mục 3 có test chứng minh.
- [ ] Không vi phạm bất kỳ quy tắc nào trong `AGENTS.md`.

## 6. Out of Scope (KHÔNG Làm Trong Lát Cắt Này)
- về phần liên kết với thanh toán thật và api tự động hoàn vé hết hạn hoặc là hoàn tiền
