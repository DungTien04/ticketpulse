# AGENTS.md — TicketPulse Engineering Constitution & AI Guardrails

Tệp này định nghĩa các quy tắc kiến trúc và tiêu chuẩn kỹ thuật **BẮT BUỘC** cho dự án `TicketPulse` (High-Concurrency Flash-Sale & Ticket Booking Engine). Mọi AI coding agent và lập trình viên phải tuân thủ tuyệt đối.

---

## 1. Kiến Trúc & Phạm Vi Dự Án
- **Mô hình:** Modular Monolith theo feature (`auth`, `event`, `order`, `outbox`, `common`). Không tự ý tách Microservices hay thêm Frontend.
- **Tách lớp nghiêm ngặt:** `Controller -> Service -> Repository`.
  - **CẤM** Controller gọi trực tiếp `Repository`.
  - **CẤM** trả về `@Entity` trực tiếp từ Controller; bắt buộc dùng DTO (`record`) cho Request/Response.
- **Dependency Injection:** **BẮT BUỘC** dùng Constructor Injection (ưu tiên `private final` + constructor). **CẤM** dùng Field Injection (`@Autowired` trên field).

---

## 2. Database, Flyway & JPA/Hibernate Guardrails
- **Schema Migration:** **BẮT BUỘC** dùng Flyway (`src/main/resources/db/migration/V{n}__{desc}.sql`).
- **CẤM TUYỆT ĐỐI** `spring.jpa.hibernate.ddl-auto=update` hoặc `create-drop`. Luôn giữ `ddl-auto=validate`.
- **CẤM TUYỆT ĐỐI** `spring.jpa.open-in-view=true`. Luôn giữ `open-in-view: false`.
- **CẤM TUYỆT ĐỐI** `FetchType.EAGER` trên mọi quan hệ (`@ManyToOne`, `@OneToMany`, `@OneToOne`, `@ManyToMany`). Mọi quan hệ phải là `FetchType.LAZY` và fetch chủ động bằng `JOIN FETCH`, `@EntityGraph`, hoặc DTO Projection.
- **CẤM** đặt `@Data` của Lombok trên `@Entity`. Không bao gồm lazy collection trong `toString()`, `equals()`, `hashCode()`.
- **Tiền tệ & Thời gian:** Luôn dùng `BigDecimal` cho tiền (cấm `double`/`float`) và `Instant` / `OffsetDateTime` (UTC) cho thời gian.
- **Pagination:** Không dùng `JOIN FETCH` collection kết hợp `Pageable` (gây warning `HHH90003004` load toàn bộ vào RAM). Ưu tiên 2-step query hoặc Keyset (Cursor) Pagination cho bảng lớn.

---

## 3. Transaction & Concurrency Guardrails
- **CẤM Self-Invocation:** Không gọi `this.method()` với các hàm gắn `@Transactional`, `@Async`, `@Cacheable`, `@PreAuthorize` trong cùng 1 class.
- **Transaction ngắn gọn:** **CẤM** gọi HTTP bên ngoài, gửi email, hoặc `Thread.sleep` bên trong `@Transactional` (gây cạn HikariCP connection pool).
- **Read-Only:** Mọi hàm Service chỉ đọc dữ liệu phải gắn `@Transactional(readOnly = true)`.
- **Chống Overselling:** Cấm pattern `read -> check in Java -> save` không có cơ chế khóa/atomic update ở DB hoặc Redis Lua script.
- **Idempotency:** Mọi API tạo đơn hàng/thanh toán phải yêu cầu `Idempotency-Key` và bảo vệ bằng `UNIQUE` constraint ở tầng Database.
- **Worker đa instance:** Mọi câu query worker quét job/đơn hết hạn bắt buộc dùng `FOR UPDATE SKIP LOCKED`.

---

## 4. Security & Auth Guardrails
- **Spring Security 6:** Dùng `SecurityFilterChain` bean (cấm `WebSecurityConfigurerAdapter`).
- **JWT ngắn hạn:** Access Token sống tối đa 15 phút, chỉ chứa claims tối thiểu (`sub`, `jti`, `role`, `iat`, `exp`).
- **Refresh Token:** Không bao giờ lưu raw token trong DB; bắt buộc băm SHA-256, hỗ trợ Rotation và Reuse Detection theo `family_id`.
- **Chống IDOR:** Không chỉ kiểm tra Role (`hasRole`), bắt buộc kiểm tra quyền sở hữu tài nguyên (`user_id` / `organizer_id`) với mọi tài nguyên cá nhân.
- **Error Response:** Mọi lỗi (kể cả 401/403/429/400/409/500) phải trả về chuẩn **RFC 7807 (`ProblemDetail`)** kèm `traceId`, tuyệt đối không lộ stack trace ở 500.

---

## 5. Redis & Caching Guardrails
- **Serializer:** Dùng Jackson JSON Serializer cho DTO bất biến. **CẤM** dùng `JdkSerializationRedisSerializer` và **CẤM** cache JPA Entity.
- **Transaction-Aware Invalidation:** Chỉ xóa/cập nhật cache **SAU KHI DB commit** (`@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)` hoặc `TransactionSynchronizationManager.afterCommit`).
- **An toàn Cache:** Luôn thêm TTL Jitter chống Cache Avalanche; xử lý Cache Penetration; Rate Limiting dùng Redis Lua script nguyên tử (cấm đếm bằng `HashMap` trong RAM).

---

## 6. Testing & Verification Guardrails
- **Database thật cho Integration Test:** **BẮT BUỘC** dùng **Testcontainers** (PostgreSQL 16 + Redis 7). **CẤM** dùng H2 In-Memory DB.
- **No Fake Green:** Không mock toàn bộ Repository trong Integration Test; không dùng `-DskipTests`.
- **Bắt buộc test hành vi khó:** Mọi tính năng liên quan đến query list phải có assertion số lượng SQL; mọi tính năng trừ kho/idempotency phải có Concurrent Test (`ExecutorService` + `CountDownLatch`).

---

## 7. Quy Trình Làm Việc Với AI (Bắt Buộc Trước Khi Code)
1. **Không code trước khi có Spec & Plan:** Với mọi yêu cầu mới, luôn làm theo `/docs/ai-workflow/01-spec-template.md` -> `02-plan-prompt.md`.
2. **Small-Slice:** Chỉ sinh tối đa 1 lát cắt nhỏ (1–3 file liên quan) kèm test cho mỗi vòng lặp.
3. **Adversarial Review:** Sau khi test xanh, chạy `/docs/ai-workflow/03-adversarial-review-prompt.md` trên `git diff`.
4. **Học từ lỗi sai:** Mỗi lần AI gợi ý sai hoặc vi phạm best practice, bổ sung ngay 1 dòng luật cấm vào mục **8. Learned Guardrails** bên dưới.

---

## 8. Learned Guardrails (Cập nhật liên tục sau mỗi lỗi AI mắc phải)
- *(Ngày 1)* Khởi tạo bộ luật nền tảng. *(Bạn sẽ thêm các lỗi thực tế AI mắc phải từ Ngày 2 trở đi vào đây!)*
