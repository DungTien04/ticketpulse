# Feature Mini-Spec: Create Event with Ticket Types (`POST /api/v1/events`)

## 1. Mục Tiêu Nghiệp Vụ
- Cho phép `ORGANIZER` (hoặc `ADMIN`) tạo mới một sự kiện kèm danh sách các hạng vé (`ticketTypes`) trong **cùng một thao tác nguyên tử** (nếu 1 hạng vé sai dữ liệu -> toàn bộ sự kiện không được tạo).

## 2. API Contract
- **Endpoint:** `POST /api/v1/events`
- **Auth / Permission:** Authenticated — chỉ cho phép role `ORGANIZER` hoặc `ADMIN` (`USER` thường bị chặn `403`).
- **Headers bắt buộc:**
  - `Authorization: Bearer <access_token>`
  - `Content-Type: application/json`
- **Request Body (JSON):**
  ```json
  {
    "title": "Spring Boot Summit Vietnam 2026",
    "startsAt": "2026-12-20T12:00:00Z",
    "ticketTypes": [
      {
        "name": "VIP",
        "price": 1500000.00,
        "totalQuota": 100
      },
      {
        "name": "STANDARD",
        "price": 500000.00,
        "totalQuota": 500
      }
    ]
  }
  ```
- **Success Response (`201 Created`):**
  - Header: `Location: /api/v1/events/{id}`
  - Body:
    ```json
    {
      "id": 1,
      "organizerId": 42,
      "title": "Spring Boot Summit Vietnam 2026",
      "startsAt": "2026-12-20T12:00:00Z",
      "status": "PUBLISHED",
      "createdAt": "2026-11-29T12:00:00Z",
      "ticketTypes": [
        {
          "id": 10,
          "name": "VIP",
          "price": 1500000.00,
          "totalQuota": 100,
          "availableQuota": 100
        }
      ]
    }
    ```
- **Error Responses (RFC 7807 `ProblemDetail`):**
  - `400 Bad Request`: Validation lỗi (`title` trống, `startsAt` ở quá khứ, `ticketTypes` rỗng, `price < 0`, `totalQuota <= 0`, hoặc trùng `name` hạng vé trong cùng 1 request).
  - `401 Unauthorized`: Thiếu hoặc sai Access Token.
  - `403 Forbidden`: Đã đăng nhập nhưng role là `USER`.

## 3. Edge Cases & Failure Modes (Tối thiểu 5 case)
1. [ ] `startsAt` nằm ở quá khứ (hoặc nhỏ hơn `Instant.now()`) -> trả `400 Bad Request`.
2. [ ] `ticketTypes` rỗng (`[]`) hoặc vượt quá giới hạn hợp lý (ví dụ > 20 hạng vé/sự kiện) -> trả `400 Bad Request`.
3. [ ] Có 2 hạng vé trùng `name` trong cùng 1 sự kiện (ví dụ gửi 2 mục đều tên `"VIP"`, kể cả khác hoa/thường `"vip"`) -> trả `400 Bad Request` và bảo vệ thêm bằng DB `UNIQUE (event_id, LOWER(name))`.
4. [ ] `price` âm hoặc có > 2 chữ số thập phân; `totalQuota <= 0` -> trả `400 Bad Request` và bảo vệ thêm bằng DB `CHECK` constraint.
5. [ ] Client cố tình truyền `organizerId` hoặc `availableQuota` giả trong JSON -> hệ thống **bỏ qua hoàn toàn**; `organizerId` luôn lấy từ `SecurityContext`, `availableQuota` luôn khởi tạo bằng `totalQuota`.
6. [ ] Lỗi xảy ra khi lưu hạng vé thứ 2 -> transaction phải rollback toàn bộ, không để lại `event` mồ côi không có vé trong DB.

## 4. Non-Functional Requirements
- **Số lượng SQL query tối đa cho phép:** `1 INSERT events` + batch/N `INSERT ticket_types` trong cùng 1 `@Transactional`.
- **Toàn vẹn dữ liệu:** Mọi ràng buộc quan trọng (`NOT NULL`, `CHECK`, `UNIQUE`) phải được enforce ở cả tầng Bean Validation (Java) lẫn tầng Database (Flyway).

## 5. Acceptance Criteria (Tiêu Chí Nghiệm Thu)
- [ ] Happy path pass bằng Testcontainers Integration Test (trả `201`, header `Location`, `availableQuota == totalQuota`).
- [ ] Tất cả 6 Edge Cases ở mục 3 có test tự động chứng minh.
- [ ] Không vi phạm bất kỳ quy tắc nào trong `AGENTS.md` (không trả Entity, không `FetchType.EAGER`, không `@Data` trên Entity).

## 6. Out of Scope (KHÔNG Làm Trong Lát Cắt Này)
- Chưa làm Update/Delete Event (sẽ làm ở Ngày 13 để gắn Ownership/IDOR).
- Chưa làm Pagination/Caching danh sách Event (làm ở Tuần 3 & Tuần 5).
- Chưa cài Spring Security JWT thật cho đến Tuần 2 (ở Tuần 1 có thể mock `organizerId` tạm thời hoặc hoàn thiện ở Ngày 7 rồi nối Security ở Tuần 2).
