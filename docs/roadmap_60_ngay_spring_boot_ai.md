# Lộ Trình 60 Ngày Chinh Phục Vị Trí Intern / Fresher Java Spring Boot (Kết Hợp AI Engineering Workflow)

> [!IMPORTANT]
> **Nguyên tắc thiết kế lộ trình này (Quỹ thời gian 90 phút/ngày = 90 giờ tổng trong 2 tháng):**
> Với **90 phút mỗi ngày**, bạn có đủ thời gian để không chỉ "code cho chạy", mà còn **tự phá hỏng có chủ đích, đo lường thật, dùng AI phản biện lại code của mình, và tắt AI giải thích lại bản chất** ngay trong cùng một buổi học. Lộ trình tập trung vào 4 trụ cột:
> 1. **Bỏ hẳn CRUD cơ bản** — Nâng cấp thẳng 8 kỹ năng bạn đã biết lên cấp độ *Internals + Edge Cases + Production Failure Modes*.
> 2. **1 Điểm nhấn CV duy nhất nhưng "chí mạng"** — Dự án **`TicketPulse`** (Hệ thống đặt vé Flash-Sale chịu tải đồng thời cao), chỉ **6 bảng DB**, không làm Frontend, nhưng giải quyết trọn vẹn các bài toán Tech Lead thích hỏi nhất (Overselling, Idempotency, N+1, Cache Consistency, Token Theft) và **có số liệu đo thật bằng `k6` + `EXPLAIN ANALYZE`**.
> 3. **Quy trình làm việc với AI chuẩn kỹ sư (AI-Native Workflow)** — Dùng AI để tăng tốc boilerplate 3–4x nhưng kiểm soát 100% chất lượng qua `AGENTS.md`, Spec-Driven Development, Adversarial Review — kết hợp **10 phút tắt AI (No-AI Recall)** cuối mỗi buổi để đi phỏng vấn không bị lệ thuộc AI.
> 4. **Rải CV từ Ngày 45 (không chờ đến Ngày 60)** — Quy trình tuyển dụng mất 2–3 tuần, nên bạn phải chốt sản phẩm & nộp CV đợt 1 vào tuần 7 để kịp có Offer trong mốc 2 tháng.

---

## 1. Bản Đồ Chiến Lược 60 Ngày

```mermaid
flowchart LR
    P1["Giai đoạn 1 (Ngày 1-7)\nAI Workflow + Production Skeleton\n+ Spring Proxy Internals"]
    P2["Giai đoạn 2 (Ngày 8-14)\nSecurity & Auth Production\n(Rotation, Reuse, IDOR)"]
    P3["Giai đoạn 3 (Ngày 15-21)\nJPA/Hibernate Internals\nSQL Index + Transaction"]
    P4["Giai đoạn 4 (Ngày 22-35)\nĐiểm Nhấn CV: Concurrency\nIdempotency + Redis + k6"]
    P5["Giai đoạn 5 (Ngày 36-45)\nDocker + CI + README + CV\nNỘP CV ĐỢT 1 (Ngày 45)"]
    P6["Giai đoạn 6 (Ngày 46-60)\nJava/SQL Drill + Live Coding\nMock Interview & Chốt Offer"]

    P1 --> P2 --> P3 --> P4 --> P5 --> P6
```

---

## 2. Điểm Nhấn CV: Dự Án `TicketPulse` (Gọn 6 Bảng, Sâu Kiến Thức)

> [!TIP]
> Bạn có thể tạo repo mới `ticketpulse` (khuyên dùng để sạch, không mang nợ code cũ) **HOẶC** áp dụng y nguyên 60 ngày này để nâng cấp 1 module Flash-Sale/Đặt hàng trong dự án Spring Boot sẵn có của bạn.

- **Stack chuẩn thị trường:** Java 21, Spring Boot 3.4+, Spring Security 6, Spring Data JPA (Hibernate 6), PostgreSQL 16, Flyway, Redis 7, Testcontainers, `k6`, Micrometer/Actuator, Docker, GitHub Actions.
- **Đúng 6 bảng cốt lõi (Tuyệt đối không đẻ thêm bảng CRUD thừa):**
  1. `users` — Tài khoản & vai trò (`USER`, `ORGANIZER`, `ADMIN`).
  2. `refresh_tokens` — Quản lý `family_id`, `token_hash` (SHA-256), thu hồi phiên khi lộ token.
  3. `events` — Sự kiện (dùng cho Caching, Indexing, Ownership/IDOR).
  4. `ticket_types` — Hạng vé, `total_quota`, `available_quota`, `version` (dùng cho Concurrency & N+1).
  5. `orders` — Đơn đặt vé, `status`, `idempotency_key`, `expires_at` (dùng cho Lock, Idempotency, Expiration).
  6. `outbox_events` — Bảng Outbox đảm bảo gửi thông báo/side-effect bất đồng bộ không mất dữ liệu.

---

## 3. Quy Trình 5 Bước Làm Việc Với AI Khi Nhận Yêu Cầu Mới

Đây là khung làm việc bạn thiết lập trong **Ngày 1–2** và lặp lại xuyên suốt 60 ngày (áp dụng được trên mọi công cụ: Antigravity, Cursor, Claude Code, GitHub Copilot):

```mermaid
flowchart TD
    S1["Bước 1: Clarify & Mini-Spec (8-10p)\nĐầu vào, đầu ra, 5+ Edge Cases, tiêu chí pass"]
    S2["Bước 2: Design & Guardrails (5-8p)\nSchema/Index, Lock, Transaction boundary\n(Con người chốt thiết kế trước khi AI code)"]
    S3["Bước 3: Small-Slice + Test-First (15p)\nSinh từng lát cắt nhỏ + Testcontainers test\n(Cấm gen 15 file một lúc)"]
    S4["Bước 4: Adversarial AI Review & Verify (8-10p)\nChạy test + xem SQL log + nhờ AI đóng vai\nStaff Engineer tìm lỗ hổng trên diff của chính mình"]
    S5["Bước 5: Retro & Update AGENTS.md (2-3p)\nAI làm sai lỗi nào -> ghi thành luật cấm\nvào AGENTS.md để không lặp lại lần sau"]

    S1 --> S2 --> S3 --> S4 --> S5
```

> [!CAUTION]
> **Luật sắt sống còn (The No-AI Rule):** Mọi đoạn code AI sinh ra đều phải qua tay bạn đọc hiểu 100%. Nếu bạn không thể tắt AI đi và giải thích tại sao dòng code đó tồn tại, **KHÔNG ĐƯỢC COMMIT**.

---

## 4. Lộ Trình Chi Tiết Từng Ngày (Ngày 1 → Ngày 60)

Mỗi ngày được đóng khung đúng **90 phút (1 tiếng rưỡi)** theo nhịp 4 chặng: `15p Bản chất & Spec -> 50p Thực thi & Phá hỏng kiểm chứng -> 15p Adversarial Review -> 10p Tắt AI tự giải thích & Commit`.

---

### GIAI ĐOẠN 1 (Ngày 1–7): AI Engineering Workflow, Khung Production & Spring Core Internals

#### Tuần 1 — Thiết lập nền móng và quy trình làm việc chuẩn

- [ ] **Ngày 1: Khởi tạo Repo `ticketpulse` + Docker Hạ tầng + `AGENTS.md` v1**
  - **Nhiệm vụ (90p):** Tạo project Spring Boot 3.x (Java 21, Web, Security, JPA, Validation, Postgres, Redis, Flyway, Actuator). Viết `docker-compose.yml` chạy PostgreSQL 16 + Redis 7. Tạo file `AGENTS.md` ở gốc repo chứa 10 luật kiến trúc cứng (bắt buộc Constructor Injection, cấm `ddl-auto: update`, cấm `FetchType.EAGER`, cấm trả Entity ở Controller, cấm `@Data` trên Entity, bắt buộc `open-in-view: false`, chuẩn RFC 7807, v.v.).
  - **Tiêu chí đạt:** `docker compose up -d` chạy xanh cả Postgres & Redis; `./mvnw test` pass; file `AGENTS.md` đã commit có đủ tối thiểu 10 quy tắc rõ ràng.
  - **KHÔNG nên làm hôm nay:** Không code trước bất kỳ tính năng CRUD hay giao diện Frontend nào.

- [ ] **Ngày 2: Xây bộ 3 Template cho Quy Trình AI Nhận Yêu Cầu Mới**
  - **Nhiệm vụ (90p):** Tạo thư mục `/docs/ai-workflow/` gồm 3 file dùng lại suốt 60 ngày: (1) `01-spec-template.md` (Mục tiêu, API Contract, Edge Cases, Acceptance Criteria), (2) `02-plan-prompt.md` (buộc AI đề xuất DB schema, index, transaction boundary và trade-off trước khi code), (3) `03-adversarial-review-prompt.md` (đóng vai Staff Backend Reviewer soi concurrency, SQL, security trên `git diff`). Thực hành viết Spec đầu tiên cho tính năng `POST /api/v1/events`.
  - **Tiêu chí đạt:** Hoàn thành 3 template + 1 file Spec cho `Create Event` đã liệt kê tối thiểu 5 edge cases mà chưa viết dòng code Java nào.
  - **KHÔNG nên làm hôm nay:** Không gõ 1 prompt kiểu "tạo giúp tôi hệ thống bán vé hoàn chỉnh bằng Spring Boot".

- [ ] **Ngày 3: Flyway Migration & Schema Production Chuẩn**
  - **Nhiệm vụ (90p):** Cấu hình `spring.jpa.hibernate.ddl-auto=validate` và `spring.jpa.open-in-view=false`. Viết migration `V1__init_schema.sql` tạo 6 bảng cốt lõi với đầy đủ khóa ngoại, `NOT NULL`, `UNIQUE`, và `CHECK` constraints (`available_quota >= 0`, `available_quota <= total_quota`, `quantity > 0`).
  - **Tiêu chí đạt:** Start app thấy Flyway chạy `V1__init_schema.sql` thành công lên Postgres thật; thử cố tình đổi sai tên 1 cột trong 1 Entity mẫu thì app báo lỗi fail-fast ngay lúc khởi động do `ddl-auto: validate`.
  - **KHÔNG nên làm hôm nay:** Không dùng `ddl-auto: update` hoặc để Hibernate tự sinh bảng.

- [ ] **Ngày 4: Exception Handling chuẩn RFC 7807 (`ProblemDetail`) + Validation + Request `traceId` (`MDC`)**
  - **Nhiệm vụ (90p):** Viết `GlobalExceptionHandler` dùng `ProblemDetail` (RFC 7807) xử lý chuẩn các nhóm lỗi: Validation (kèm danh sách field lỗi), Business Error (409/400/404), và Unexpected Error (500 — ẩn stack trace khỏi client!). Thêm `OncePerRequestFilter` gắn `X-Request-Id` vào `MDC` (nhớ `MDC.clear()` trong `finally`!) để mọi dòng log đều in kèm `traceId`.
  - **Tiêu chí đạt:** Gọi thử 1 endpoint với payload sai -> nhận JSON chuẩn `ProblemDetail` có `traceId`, khớp 100% với `traceId` in trên log console; kiểm tra có `finally { MDC.clear(); }`.
  - **KHÔNG nên làm hôm nay:** Không viết `try-catch (Exception e)` rải rác trong Controller hoặc trả stack trace Java về cho client.

- [ ] **Ngày 5: Dựng khung Integration Test chuẩn với Testcontainers**
  - **Nhiệm vụ (90p):** Thiết lập `AbstractIntegrationTest` dùng **Testcontainers** (`PostgreSQLContainer` + `GenericContainer("redis:7-alpine")`) với `@ServiceConnection` và mô hình **Singleton Container** (dùng chung 1 container cho cả bộ test để không bị chậm). Viết 1 test smoke kiểm tra app boot, Flyway chạy và kết nối được cả Postgres lẫn Redis.
  - **Tiêu chí đạt:** Chạy `./mvnw test` hoàn toàn tự động (không phụ thuộc DB cài tay trên máy) và pass trong dưới 25 giây.
  - **KHÔNG nên làm hôm nay:** Không dùng H2 In-Memory Database để test thay Postgres (H2 khác hoàn toàn cơ chế lock, index, SQL dialect của Postgres).

- [ ] **Ngày 6: Giải Phẫu Spring Core Proxy Internals (CGLIB / JDK Dynamic Proxy)**
  - **Nhiệm vụ (90p):** Viết 1 bài test thực nghiệm trong project để **chứng minh tận mắt bẫy Self-Invocation**: tạo 1 service có hàm `outer()` gọi `this.inner()` gắn `@Transactional(propagation = REQUIRES_NEW)` (hoặc `@Async`), quan sát nó **không mở transaction mới / không tạo proxy call**. Sau đó tách bean đúng cách để test pass. Ghi chú 10 dòng tóm tắt nguyên lý Proxy vào `/docs/notes/spring-proxy.md`.
  - **Tiêu chí đạt:** Có test chứng minh được cả trạng thái lỗi lẫn trạng thái đã sửa; bạn tự vẽ được sơ đồ `Caller -> Spring Proxy -> Target Bean` trên giấy trong 2 phút.
  - **KHÔNG nên làm hôm nay:** Không đọc lan man cả cuốn sách Spring Reference; chỉ đào sâu đúng cơ chế Proxy vốn chi phối `@Transactional`, `@Cacheable`, `@Async`, `@PreAuthorize`.

- [ ] **Ngày 7 (Checkpoint Tuần 1 — No-AI Recall): Ship Slice Đầu Tiên + Tự Kiểm Định**
  - **Nhiệm vụ (90p):** Dùng trọn vẹn Quy trình AI 5 bước để hoàn thiện tính năng đầu tiên (`POST /api/v1/events` tạo Event kèm TicketTypes + Testcontainers test) trong 25 phút. 20 phút cuối: **TẮT AI HOÀN TOÀN**, tự giải thích thành tiếng luồng 1 HTTP request đi từ Tomcat -> `OncePerRequestFilter` -> `DispatcherServlet` -> Controller -> Service Proxy -> JPA -> Postgres và kiểm tra lại mọi dòng diff tuần 1.
  - **Tiêu chí đạt:** Bộ test tuần 1 xanh 100%; trả lời mạch lạc không nhìn tài liệu 3 câu: *Tại sao dùng Flyway? Tại sao bỏ H2 dùng Testcontainers? Tại sao `this.method()` bỏ qua `@Transactional`?*
  - **KHÔNG nên làm hôm nay:** Không ôm thêm tính năng mới khi chưa hiểu sạch từng dòng code đã sinh trong tuần 1.

---

### GIAI ĐOẠN 2 (Ngày 8–14): Spring Security & Authentication Chuẩn Production

#### Tuần 2 — Bảo mật thực chiến (Vượt xa mức làm JWT cho có)

- [ ] **Ngày 8: Làm chủ `SecurityFilterChain` & Chuẩn hóa lỗi 401 vs 403**
  - **Nhiệm vụ (90p):** Cấu hình `SecurityFilterChain` stateless (`SessionCreationPolicy.STATELESS`), cấu hình CORS tường minh, tắt CSRF (hiểu rõ vì sao stateless Bearer token không cần CSRF, nhưng nếu dùng Cookie thì BẮT BUỘC cần!). Tự viết `AuthenticationEntryPoint` (401) và `AccessDeniedHandler` (403) trả về JSON chuẩn RFC 7807 thay vì trang lỗi mặc định.
  - **Tiêu chí đạt:** Testcontainers chứng minh: gọi API bảo vệ không có token -> nhận 401 `ProblemDetail`; có token nhưng sai role -> nhận 403 `ProblemDetail`.
  - **KHÔNG nên làm hôm nay:** Không copy code cũ dùng `WebSecurityConfigurerAdapter` hay `.antMatchers()` đã bị loại bỏ ở Spring Security 6.

- [ ] **Ngày 9: Register / Login & Access Token JWT Gọn Nhẹ**
  - **Nhiệm vụ (90p):** Theo Quy trình AI 5 bước: triển khai `POST /api/v1/auth/register` và `POST /api/v1/auth/login`. Dùng `BCryptPasswordEncoder`, tạo Access Token sống ngắn (**15 phút**) ký bằng secret ≥ 256-bit, chỉ chứa claims cần thiết (`sub`, `jti`, `role`, `iat`, `exp`). Xử lý thông báo lỗi đăng nhập đồng nhất (`Invalid email or password`) để chống dò email (User Enumeration).
  - **Tiêu chí đạt:** Integration test pass các case: đăng ký trùng email (409), login đúng nhận token, login sai email hoặc sai mật khẩu trả cùng mã lỗi 401 và cùng thông điệp.
  - **KHÔNG nên làm hôm nay:** Không nhét mật khẩu, thông tin nhạy cảm vào JWT payload; không đặt Access Token sống 7–30 ngày.

- [ ] **Ngày 10: Triển khai Refresh Token Rotation (Hash lưu DB)**
  - **Nhiệm vụ (90p):** Khi Login thành công, sinh Refresh Token ngẫu nhiên độ dài lớn (opaque token), băm **SHA-256** trước khi lưu vào bảng `refresh_tokens` kèm `family_id` và `expires_at` (7 ngày). Triển khai `POST /api/v1/auth/refresh`: kiểm tra hash khớp -> đánh dấu token cũ `revoked_at = now()` -> cấp cặp Access + Refresh mới cùng `family_id`.
  - **Tiêu chí đạt:** Integration test gọi `/auth/refresh` nhận token mới; kiểm tra DB thấy giá trị trong cột `token_hash` KHÔNG phải chuỗi raw token gửi cho client; token cũ đã có `revoked_at`.
  - **KHÔNG nên làm hôm nay:** Không lưu Refresh Token dạng plain-text trong DB (lộ DB là lộ toàn bộ phiên đăng nhập!).

- [ ] **Ngày 11: Refresh Token Reuse Detection (Phát hiện đánh cắp Token)**
  - **Nhiệm vụ (90p):** Nâng cấp luồng `/auth/refresh`: Nếu client gửi lên một Refresh Token hợp lệ về mặt tồn tại nhưng **đã bị revoke trước đó** -> hệ thống kết luận token đã bị đánh cắp -> **thu hồi ngay toàn bộ mọi token thuộc `family_id` đó** trong 1 câu query, ghi log cảnh báo bảo mật và trả về 401.
  - **Tiêu chí đạt:** Viết Integration Test mô phỏng kịch bản: User đăng nhập lấy `RT1` -> User refresh thành `RT2` -> Hacker dùng `RT1` gọi refresh -> nhận 401 -> User dùng `RT2` gọi refresh sau đó cũng bị chặn 401 (toàn bộ family đã bị khóa!).
  - **KHÔNG nên làm hôm nay:** Không chỉ từ chối riêng `RT1` mà để `RT2` vẫn sống (như vậy nếu Hacker là người refresh trước thì Hacker vẫn giữ quyền truy cập!).

- [ ] **Ngày 12: Logout & Thu Hồi Access Token Tức Thì Bằng Redis Blacklist**
  - **Nhiệm vụ (90p):** Triển khai `POST /api/v1/auth/logout`: thu hồi Refresh Token family trong DB, đồng thời trích `jti` và thời gian sống còn lại (`remainingTtl = exp - now`) của Access Token lưu vào Redis với key `auth:blacklist:<jti>`. Cập nhật `JwtAuthenticationFilter` kiểm tra Redis blacklist trước khi set `SecurityContext`.
  - **Tiêu chí đạt:** Test chứng minh: trước logout gọi API được 200 -> gọi `/auth/logout` -> dùng lại chính Access Token đó ngay sau 1 giây bị chặn 401; kiểm tra TTL key trong Redis đúng bằng thời gian còn lại của token.
  - **KHÔNG nên làm hôm nay:** Không query database bảng `users` ở mọi HTTP request để kiểm tra logout (làm mất lợi thế stateless/tốc độ của JWT).

- [ ] **Ngày 13: Authorization Chuyên Sâu — RBAC + Chống Lỗ Hổng IDOR (Resource Ownership)**
  - **Nhiệm vụ (90p):** Bật `@EnableMethodSecurity`. Phân quyền RBAC (`ORGANIZER` tạo/sửa event, `USER` đặt vé) kết hợp kiểm tra quyền sở hữu tài nguyên (ví dụ: `PUT /api/v1/events/{id}` chỉ cho phép chính `organizer_id` tạo ra event đó hoặc `ADMIN`; `GET /api/v1/orders/{id}` chỉ cho chính `user_id` chủ đơn hàng). Viết helper `@securityGuard.isEventOwner(#id, authentication)` dùng trong `@PreAuthorize`.
  - **Tiêu chí đạt:** Integration test chứng minh: Organizer B (có đủ role `ORGANIZER`) gọi sửa Event của Organizer A bị từ chối `403 Forbidden`; User A đọc Order của User B bị chặn.
  - **KHÔNG nên làm hôm nay:** Không chỉ kiểm tra `hasRole('ORGANIZER')` ở lớp Security rồi mặc định tin ID truyền lên URL là hợp lệ.

- [ ] **Ngày 14 (Checkpoint Tuần 2 — Adversarial Security Audit + No-AI Drill)**
  - **Nhiệm vụ (90p):** 25p: Chạy prompt `03-adversarial-review-prompt.md` nhờ AI đóng vai Security Pentester soi toàn bộ package `security` & `auth`, sửa các lỗ hổng phát hiện được và thêm ít nhất 2 rule bảo mật mới vào `AGENTS.md`. 20p cuối: **TẮT AI**, tự trả lời 5 câu phỏng vấn Security: *Filter vs Interceptor? 401 vs 403? Cách xử lý khi JWT bị lộ? Reuse Detection hoạt động ra sao? IDOR là gì?*
  - **Tiêu chí đạt:** Toàn bộ test suite Security xanh; giải thích mạch lạc 5 câu hỏi không cần gợi ý.
  - **KHÔNG nên làm hôm nay:** Không sa đà cài thêm Keycloak, OAuth2 Google/Facebook Login (không giúp ích nhiều cho mục tiêu 2 tháng và tốn nhiều ngày).

---

### GIAI ĐOẠN 3 (Ngày 15–21): JPA/Hibernate Internals, SQL Indexing & Transaction Mastery

#### Tuần 3 — Xóa sổ 4 tử huyệt lớn nhất của Fresher khi bị hỏi sâu về DB & ORM

- [ ] **Ngày 15: Giải phẫu PersistenceContext & Dọn Sạch Bẫy Lombok/Entity**
  - **Nhiệm vụ (90p):** Rà soát toàn bộ 6 `@Entity`: gỡ bỏ hoàn toàn `@Data` (nếu có), tắt `@ToString` trên các quan hệ `@OneToMany/@ManyToOne`, cài đặt `equals()`/`hashCode()` an toàn với Hibernate Proxy (hoặc dựa trên business key bất biến / kiểm tra `HibernateProxy`). Viết 1 test chứng minh **Dirty Checking** (sửa field entity trong `@Transactional` tự sinh `UPDATE` lúc flush mà không cần gọi `repository.save()`).
  - **Tiêu chí đạt:** Không còn 1 Entity nào dùng `@Data` hay `FetchType.EAGER`; test Dirty Checking pass và bạn giải thích được 4 trạng thái Entity (*Transient, Persistent, Detached, Removed*).
  - **KHÔNG nên làm hôm nay:** Không bật lại `spring.jpa.open-in-view=true` để né lỗi `LazyInitializationException` (phải sửa bằng query fetch đúng dữ liệu!).

- [ ] **Ngày 16: Cài Bộ Đếm SQL Tự Động & Tái Hiện Lỗi N+1**
  - **Nhiệm vụ (90p):** Tích hợp `datasource-proxy` (hoặc Hibernate `SessionFactory.getStatistics()`) vào test để đếm chính xác số câu SQL thực thi trong 1 request. Tạo API `GET /api/v1/events` trả về danh sách Event kèm các `TicketTypes`. Viết test seed 20 Events (mỗi Event 3 TicketTypes) rồi gọi API -> **cố tình chứng kiến lỗi N+1 (21 câu SQL!)**.
  - **Tiêu chí đạt:** Test in rõ con số `Executed SQL count: 21` (1 query lấy events + 20 query lấy ticket_types) và fail assertion `assertThat(queryCount).isLessThanOrEqualTo(2)`.
  - **KHÔNG nên làm hôm nay:** Không chỉ bật `show-sql: true` rồi đếm bằng mắt thường (dự án chuyên nghiệp đo bằng automated test assertion!).

- [ ] **Ngày 17: Chữa Triệt Để N+1 & Bẫy Pagination + `JOIN FETCH`**
  - **Nhiệm vụ (90p):** Thử nghiệm 2 cách sửa N+1: (1) `JOIN FETCH` / `@EntityGraph` cho chi tiết 1 Event, và (2) **DTO Projection** hoặc **2-step query** (`findPageOfEventIds` -> `findEventsWithTicketsByIdIn`) cho danh sách có phân trang để tránh cảnh báo `HHH90003004: firstResult/maxResults specified with collection fetch; applying in memory`!
  - **Tiêu chí đạt:** Test ngày 16 chuyển từ **21 SQL -> 2 SQL** (không load thừa vào RAM, không có warning `HHH90003004` trong log) và pass xanh.
  - **KHÔNG nên làm hôm nay:** Không bao giờ dùng `FetchType.EAGER` để sửa N+1 (chỉ làm ẩn lỗi và kéo nổ RAM ở mọi query khác!).

- [ ] **Ngày 18: Offset Pagination vs Keyset (Cursor) Pagination Trên 50.000 Dòng**
  - **Nhiệm vụ (90p):** Viết 1 SQL script (chạy local trên Postgres Docker) seed 50.000 dòng mẫu vào bảng `orders`. Chạy `EXPLAIN ANALYZE` so sánh `OFFSET 45000 LIMIT 20` với Keyset Pagination `WHERE (created_at, id) < (?, ?) ORDER BY created_at DESC, id DESC LIMIT 20`. Triển khai API `GET /api/v1/orders` hỗ trợ `cursor` trả về `items` và `nextCursor`.
  - **Tiêu chí đạt:** Ghi lại con số thật `EXPLAIN ANALYZE` thấy Keyset nhanh hơn Offset rõ rệt ở trang sâu; integration test duyệt 3 trang liên tiếp bằng `nextCursor` không trùng, không sót bản ghi.
  - **KHÔNG nên làm hôm nay:** Không dùng `COUNT(*)` nặng nề kèm Offset cho mọi trang lịch sử nếu UI/API chỉ cần nút "Load more / Next".

- [ ] **Ngày 19: PostgreSQL Indexing & Đọc Hiểu `EXPLAIN (ANALYZE, BUFFERS)`**
  - **Nhiệm vụ (90p):** Học đọc 4 chỉ số cốt lõi trong `EXPLAIN (ANALYZE, BUFFERS)`: `Seq Scan` vs `Index Scan`, `Actual Time`, `Rows Removed by Filter`, `Shared Hit/Read`. Viết Flyway `V2__add_indexes.sql` tạo Composite Indexes theo đúng quy tắc **Leftmost Prefix** cho các query trọng yếu (ví dụ: `idx_orders_user_created ON orders(user_id, created_at DESC, id DESC)` và partial index `idx_orders_pending_expires ON orders(expires_at) WHERE status = 'PENDING_PAYMENT'`).
  - **Tiêu chí đạt:** Lưu lại output `EXPLAIN ANALYZE` Trước vs Sau vào `/docs/benchmarks/sql-indexing.md`, chứng minh chuyển từ `Seq Scan` sang `Index Scan`.
  - **KHÔNG nên làm hôm nay:** Không đánh index bừa bãi lên mọi cột đơn lẻ trong bảng (sẽ làm chậm INSERT/UPDATE và tốn dung lượng).

- [ ] **Ngày 20: Làm Chủ `@Transactional` Traps & HikariCP Connection Pool**
  - **Nhiệm vụ (90p):** Thực nghiệm và chốt chuẩn trong code: (1) Hiểu `rollbackFor = Exception.class` với Checked Exception, (2) Gắn `@Transactional(readOnly = true)` cho các hàm đọc để Hibernate bỏ qua dirty checking, (3) Cấu hình HikariCP tường minh (`maximum-pool-size`, `connection-timeout`, `leak-detection-threshold: 5000`) và viết 1 test mô phỏng **Connection Pool Starvation** (đặt pool size = 2, giữ transaction sleep 3 giây -> request thứ 3 bị timeout).
  - **Tiêu chí đạt:** Test tái hiện thành công connection starvation và sau đó pass khi tách phần việc chậm ra khỏi `@Transactional`; nắm công thức cơ bản ước lượng HikariCP pool size.
  - **KHÔNG nên làm hôm nay:** Không bao giờ gọi API bên thứ 3 (như cổng thanh toán/gửi mail) hoặc `Thread.sleep` nằm bên trong `@Transactional`!

- [ ] **Ngày 21 (Checkpoint Tuần 3 — Viết ADR-001 + No-AI Drill)**
  - **Nhiệm vụ (90p):** 25p: Viết **ADR-001** (`/docs/adr/001-jpa-indexing-and-pagination.md`) ngắn gọn 1 trang ghi nhận quyết định dùng `open-in-view=false`, 2-step query chống N+1, Keyset pagination, Composite + Partial Index kèm số liệu tự đo. 20p cuối: **TẮT AI**, tự giải thích 4 Isolation Levels trong SQL (`READ COMMITTED` mặc định của Postgres khác gì `REPEATABLE READ` của MySQL InnoDB?).
  - **Tiêu chí đạt:** ADR-001 đã commit có số liệu thực tế; phân biệt rõ Dirty Read, Non-Repeatable Read, Phantom Read, và Lost Update.
  - **KHÔNG nên làm hôm nay:** Không để AI bịa số liệu benchmark thay cho số liệu bạn tự chạy trên Postgres của mình.

---

### GIAI ĐOẠN 4 (Ngày 22–35): Xây "ĐIỂM NHẤN CHẾT NGƯỜI" Cho CV — Concurrency, Idempotency, Caching & Reliability

#### Tuần 4 — Giải quyết bài toán Flash-Sale Overselling & Idempotency (Trọng tâm CV!)

- [ ] **Ngày 22: Mini-Spec Luồng Đặt Vé (`POST /api/v1/orders`) + Bản Baseline Ngây Thơ**
  - **Nhiệm vụ (90p):** Dùng Quy trình AI 5 bước viết `/docs/specs/order-booking-spec.md`: sơ đồ trạng thái đơn hàng (`PENDING_PAYMENT -> CONFIRMED / EXPIRED / CANCELLED`), API contract, và 6 edge cases (hết vé, 100 người bấm cùng 1ms, bấm đúp nút, mua quá hạn mức 5 vé/đơn, event chưa mở bán, quá hạn thanh toán). Sau đó code bản **Naive** (đọc `available_quota` -> `if` kiểm tra -> trừ -> `save`) làm mốc đối chứng Before.
  - **Tiêu chí đạt:** Single-thread test đặt vé thành công (201 Created) và báo 409 khi hết vé; file Spec rõ ràng đã commit.
  - **KHÔNG nên làm hôm nay:** Không thêm cơ chế lock ngay hôm nay — bạn cần tự tay nhìn thấy hệ thống vỡ dưới tải đồng thời trước!

- [ ] **Ngày 23: Tái Hiện Thất Bại Race Condition (Overselling) Bằng Concurrent Test**
  - **Nhiệm vụ (90p):** Viết `OrderConcurrencyIntegrationTest` dùng `ExecutorService` (50 thread) + `CountDownLatch` để thả 50 request mua vé **cùng 1 khoảnh khắc** vào 1 loại vé chỉ có `available_quota = 10`. Quan sát kết quả trên bản Naive.
  - **Tiêu chí đạt:** Test chứng minh bản Naive bị **OVERSELL** (tạo ra > 10 đơn thành công dù chỉ có 10 vé, hoặc báo lỗi check constraint không kiểm soát). Chụp/lưu log kết quả "Before" vào `/docs/benchmarks/concurrency.md`.
  - **KHÔNG nên làm hôm nay:** Không thử bằng cách bấm Postman bằng tay 2 lần rồi nghĩ là "đã test đồng thời".

- [ ] **Ngày 24: Chiến Lược #1 — Pessimistic Lock (`SELECT FOR UPDATE`) & Atomic Conditional Update**
  - **Nhiệm vụ (90p):** Triển khai cơ chế trừ kho nguyên tử ở tầng DB: viết query `@Modifying UPDATE ticket_types SET available_quota = available_quota - :qty WHERE id = :id AND available_quota >= :qty` (và so sánh với `@Lock(LockModeType.PESSIMISTIC_WRITE)`). Chạy lại bài test 50 luồng ngày 23.
  - **Tiêu chí đạt:** Chạy test 50 luồng lặp lại 5 lần liên tiếp: **CHÍNH XÁC 10 đơn thành công, 40 đơn nhận `409 Conflict`, `available_quota == 0`, 0% oversell!** Đo thời gian hoàn thành lưu vào file benchmark.
  - **KHÔNG nên làm hôm nay:** Không quên kiểm tra giá trị `int updatedRows` trả về của câu `UPDATE` (nếu `updatedRows == 0` thì phải throw `OutOfStockException`).

- [ ] **Ngày 25: Chiến Lược #2 — Optimistic Locking (`@Version`) + Bounded Retry**
  - **Nhiệm vụ (90p):** Triển khai 1 strategy phụ dùng cột `version` (`@Version` của JPA) kết hợp retry có giới hạn (tối đa 3 lần với backoff ngắn) khi gặp `ObjectOptimisticLockingFailureException`. Chạy cùng bài test 50 luồng ngày 23 để so sánh tỷ lệ xung đột và độ trễ với Chiến lược #1.
  - **Tiêu chí đạt:** Không xảy ra oversell; ghi nhận được số liệu thực tế: dưới Flash-Sale contention cao, Optimistic Lock có tỷ lệ retry/thất bại cao hơn hẳn Atomic Update / Pessimistic Lock.
  - **KHÔNG nên làm hôm nay:** Không viết retry vô hạn (sẽ đốt CPU & làm nghẽn kết nối DB).

- [ ] **Ngày 26: Chiến Lược #3 — Redis Atomic Decrement Bằng Lua Script**
  - **Nhiệm vụ (90p):** Viết file `scripts/decrement_stock.lua` (~12 dòng): kiểm tra key tồn tại, kiểm tra `tonumber(stock) >= qty`, rồi `DECRBY` nguyên tử trong 1 lệnh Lua duy nhất trên Redis (vì Redis chạy Lua single-threaded nên đảm bảo tính nguyên tử). Viết Testcontainers Redis test 50 luồng chạy song song.
  - **Tiêu chí đạt:** 50 luồng đập vào Redis Lua script cho 10 vé -> chính xác 10 thành công, 40 từ chối trong vài ms; hiểu rõ bài toán đồng bộ ngược lại Postgres nếu app crash sau khi trừ Redis.
  - **KHÔNG nên làm hôm nay:** Không tách thành 2 lệnh riêng lẻ `redis.get()` rồi `if` rồi `redis.decrement()` (cách này vẫn bị oversell y hệt bản Naive!).

- [ ] **Ngày 27: Triển Khai `Idempotency-Key` (Chống Bấm Đúp & Network Retry)**
  - **Nhiệm vụ (90p):** Yêu cầu header `Idempotency-Key` ở `POST /api/v1/orders`. Dựa trên `UNIQUE (user_id, idempotency_key)` trong DB: nếu request lặp lại cùng key (do user bấm đúp hoặc mobile retry khi rớt mạng), bắt `DataIntegrityViolationException` hoặc tra cứu đơn hàng cũ và trả về đúng thông tin Order đã tạo mà **không trừ kho thêm lần 2**.
  - **Tiêu chí đạt:** Test gửi 5 request **đồng thời** với cùng `Idempotency-Key` -> kho chỉ giảm đúng 1 lần, chỉ có 1 bản ghi trong bảng `orders`, tất cả request hợp lệ đều trả kết quả nhất quán (không nổ 500).
  - **KHÔNG nên làm hôm nay:** Không chỉ viết `if (orderRepo.existsByIdempotencyKey(key))` ở code Java mà quên đánh `UNIQUE` constraint trong DB.

- [ ] **Ngày 28 (Checkpoint Tuần 4 — Viết ADR-002 + No-AI Defense)**
  - **Nhiệm vụ (90p):** 25p: Chốt 1 phương án chính sạch sẽ cho luồng Production (khuyên dùng: **DB Atomic Conditional Update + Idempotency-Key** cho độ tin cậy dữ liệu 100%, giữ Lua script ở dạng benchmark/optional strategy), rồi viết **ADR-002** (`/docs/adr/002-concurrency-and-idempotency.md`) có bảng so sánh 3 chiến lược kèm số liệu đo thực tế. 20p cuối: **TẮT AI**, tự giải thích sự khác nhau giữa Pessimistic, Optimistic, Atomic Update, và Redis Lua.
  - **Tiêu chí đạt:** ADR-002 đầy đủ số liệu & trade-off rõ ràng; trả lời trôi chảy câu hỏi *"Khi nào nên dùng Optimistic Lock thay vì Pessimistic Lock?"*.
  - **KHÔNG nên làm hôm nay:** Không để code luồng chính lộn xộn với 3 kiểu lock chạy chồng chéo nhau.

#### Tuần 5 — Caching Chuẩn Production, Worker An Toàn Đa Instance, Outbox & Benchmark `k6`

- [ ] **Ngày 29: Redis Cache-Aside Chuẩn + TTL Jitter + Chống Cache Penetration**
  - **Nhiệm vụ (90p):** Cấu hình `RedisTemplate` / `CacheManager` dùng **Jackson JSON Serializer** sạch (chỉ cache DTO bất biến, tuyệt đối không cache JPA Entity!). Áp dụng Cache-Aside cho `GET /api/v1/events/{id}` kèm: (1) **TTL Jitter** (`baseTtl + random(0..60s)`) chống Cache Avalanche, (2) cache sentinel/TTL ngắn (30s) cho ID không tồn tại để chống Cache Penetration.
  - **Tiêu chí đạt:** Test kết hợp `datasource-proxy`: gọi lần 1 tốn 1–2 SQL, gọi lần 2 tốn **0 SQL**; gọi ID không tồn tại 10 lần liên tiếp chỉ chạm DB đúng 1 lần; mở Redis CLI thấy dữ liệu JSON sạch sẽ.
  - **KHÔNG nên làm hôm nay:** Không dùng `JdkSerializationRedisSerializer` mặc định của Spring và không gắn `@Cacheable` thẳng lên hàm trả về Hibernate Entity có lazy field.

- [ ] **Ngày 30: Transaction-Aware Cache Invalidation & Chống Cache Stampede**
  - **Nhiệm vụ (90p):** Khi Organizer cập nhật Event (`PUT /api/v1/events/{id}`), xóa cache thông qua `@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)` (hoặc `TransactionSynchronizationManager.afterCommit`) để đảm bảo chỉ xóa cache **SAU KHI DB thực sự commit**. Thêm cơ chế chống Cache Stampede cơ bản (lock nhẹ hoặc `sync = true` / Redis `SET NX PX` lock ngắn) cho hot event.
  - **Tiêu chí đạt:** Test chứng minh: nếu transaction update Event bị **rollback** do lỗi giữa chừng -> Redis cache **KHÔNG bị ghi đè dữ liệu bẩn**; khi commit thành công -> cache được làm mới chính xác.
  - **KHÔNG nên làm hôm nay:** Không ghi/xóa Redis ở đầu hàm `@Transactional` khi chưa biết transaction cuối cùng commit hay rollback.

- [ ] **Ngày 31: Distributed Rate Limiting Với Redis Lua Script**
  - **Nhiệm vụ (90p):** Viết Filter/Interceptor Rate Limiter dùng Redis Sliding Window (hoặc Fixed Window Counter nguyên tử bằng Lua) giới hạn cho `/auth/login` (ví dụ 10 req/phút/IP) và `/api/v1/orders` (ví dụ 20 req/phút/User). Trả chuẩn HTTP `429 Too Many Requests` (RFC 7807) kèm header `Retry-After` và `X-RateLimit-Remaining`.
  - **Tiêu chí đạt:** Testcontainers bắn 11 request liên tiếp -> 10 request đầu qua, request thứ 11 nhận đúng `429` có `Retry-After`.
  - **KHÔNG nên làm hôm nay:** Không lưu bộ đếm Rate Limit trong `ConcurrentHashMap` trên RAM (khi deploy 2 server sau Load Balancer sẽ hỏng hoàn toàn!).

- [ ] **Ngày 32: Worker Hủy Đơn Quá Hạn & Hoàn Vé An Toàn (`FOR UPDATE SKIP LOCKED`)**
  - **Nhiệm vụ (90p):** Tạo job định kỳ quét các đơn `PENDING_PAYMENT` có `expires_at < NOW()` để chuyển sang `EXPIRED` và cộng trả lại `available_quota`. Dùng truy vấn Postgres chuẩn Production: `SELECT * FROM orders WHERE status = 'PENDING_PAYMENT' AND expires_at < NOW() ORDER BY expires_at LIMIT 50 FOR UPDATE SKIP LOCKED` để nhiều instance app chạy song song không bao giờ giành nhau xử lý trùng 1 đơn!
  - **Tiêu chí đạt:** Test tạo 4 đơn quá hạn, thả 2 luồng Worker chạy đồng thời -> tổng `available_quota` hoàn trả khớp 100%, không bị hoàn đúp vượt `total_quota`, mỗi đơn chỉ bị xử lý đúng 1 lần.
  - **KHÔNG nên làm hôm nay:** Không dùng `findByStatusAndExpiresAtBefore()` thường rồi update (chạy 2 replica sẽ hoàn vé 2 lần gây sinh vé ảo!).

- [ ] **Ngày 33: Reliable Side-Effects Với Transactional Outbox Pattern**
  - **Nhiệm vụ (90p):** Viết endpoint giả lập thanh toán `POST /api/v1/orders/{id}/confirm`. Trong **cùng 1 DB transaction**, cập nhật `orders.status = 'CONFIRMED'` và chèn 1 dòng vào bảng `outbox_events` (`ORDER_CONFIRMED`). Tạo 1 Outbox Relay Worker nhỏ dùng `FOR UPDATE SKIP LOCKED` đọc event, gọi `NotificationSender` giả lập và đánh dấu `PROCESSED` (có retry count tối đa nếu lỗi).
  - **Tiêu chí đạt:** Test chứng minh: (1) Nếu `confirm` thất bại/rollback -> không có bản ghi `outbox_events` mồ côi; (2) Nếu `NotificationSender` throw lỗi lần 1 -> event giữ trạng thái `PENDING` và được gửi thành công ở lần chạy tiếp theo.
  - **KHÔNG nên làm hôm nay:** Không cài thêm Kafka/RabbitMQ vào lúc này (Outbox Pattern + DB Poller chứng minh tư duy nhất quán phân tán cực tốt mà gọn trong 45 phút).

- [ ] **Ngày 34: Observability (Micrometer Metrics) & Chạy Load Test `k6` Lấy Số Liệu CV**
  - **Nhiệm vụ (90p):** Bật `/actuator/health`, `/actuator/prometheus` và đăng ký 3 custom metrics bằng `MeterRegistry` (`ticketpulse.orders.created`, `ticketpulse.orders.rejected.out_of_stock`, `ticketpulse.orders.idempotent.hit`). Viết 2 script `k6` ngắn trong `/load-tests/`: (1) Đọc Event (so sánh tắt cache vs bật Redis cache), (2) Flash-Sale 200–500 VUs tranh mua 100 vé. Chạy thật và lưu bảng kết quả!
  - **Tiêu chí đạt:** Thu được bảng số liệu thật: **RPS, p95 latency (Before vs After), Error Rate**, và truy vấn lại Postgres sau bài test Flash-Sale chứng minh **0% Oversell** (`COUNT(orders) == 100` và `available_quota == 0`).
  - **KHÔNG nên làm hôm nay:** Không tự bịa số liệu cho đẹp CV; con số thật đo trên máy cá nhân (kèm ghi rõ cấu hình máy) đáng tin gấp 10 lần số bịa!

- [ ] **Ngày 35 (Checkpoint Tuần 5 — Feature Freeze + ADR-003 + Full AI Review)**
  - **Nhiệm vụ (90p):** 20p: Viết **ADR-003** (`/docs/adr/003-caching-worker-and-outbox.md`). 15p: Chạy Adversarial Review trên toàn bộ code tuần 5 và bổ sung rule cuối vào `AGENTS.md`. 10p: **Tuyên bố Feature Freeze** (từ ngày 36 không thêm tính năng mới nữa, chuyển sang đóng gói & săn việc).
  - **Tiêu chí đạt:** Toàn bộ test suite (`./mvnw verify` / `./mvnw test`) xanh 100%; đủ 3 ADRs và đủ bảng số liệu `k6` + `EXPLAIN ANALYZE`.
  - **KHÔNG nên làm hôm nay:** Không nảy ra ý tưởng làm thêm "chat realtime", "admin dashboard" hay "microservices" làm trễ tiến độ nộp CV.

---

### GIAI ĐOẠN 5 (Ngày 36–45): Production Polish, Đóng Gói Điểm Nhấn CV & Nộp CV Đợt 1

#### Tuần 6 & Đầu Tuần 7 — Đưa dự án lên đẳng cấp "mời phỏng vấn ngay" và tung CV ra thị trường

- [ ] **Ngày 36: Multi-Stage Dockerfile Chuẩn Production & Graceful Shutdown**
  - **Nhiệm vụ (90p):** Viết `Dockerfile` 2 tầng (Build với Maven -> Runtime với `eclipse-temurin:21-jre-alpine`), tạo user `non-root`, cấu hình JVM `-XX:MaxRAMPercentage=75.0`, thêm `HEALTHCHECK` gọi `/actuator/health/readiness`, bật `server.shutdown=graceful` và `management.endpoint.health.probes.enabled=true`. Cập nhật `docker-compose.yml` chạy trọn bộ 3 service (App + Postgres + Redis).
  - **Tiêu chí đạt:** `docker build` tạo image < 250MB; `docker compose up -d` khởi động thành công toàn hệ thống bằng 1 lệnh duy nhất; lệnh `docker exec ticketpulse-app whoami` không trả về `root`.
  - **KHÔNG nên làm hôm nay:** Không copy thẳng cả JDK + thư mục `.m2` nặng gần 1GB vào production image.

- [ ] **Ngày 37: Thiết Lập CI Pipeline Trên GitHub Actions (Chạy Testcontainers Thật!)**
  - **Nhiệm vụ (90p):** Tạo `.github/workflows/ci.yml`: tự động chạy mỗi khi push/PR lên `main` -> build Maven -> chạy toàn bộ Unit + Testcontainers Integration Tests (GitHub runner Ubuntu có sẵn Docker!) -> kiểm tra build Docker image.
  - **Tiêu chí đạt:** Đẩy code lên GitHub -> tab Actions hiện xanh **Passing** toàn bộ test thật, gắn badge CI lên đầu repo.
  - **KHÔNG nên làm hôm nay:** Không truyền cờ `-DskipTests` vào CI để lấy tick xanh giả.

- [ ] **Ngày 38: Refactor Cấu Trúc Code Sạch & Hoàn Thiện OpenAPI/Swagger**
  - **Nhiệm vụ (90p):** Rà soát cấu trúc package (gọn theo feature: `auth`, `event`, `order`, `common`), kiểm tra không có Controller nào gọi thẳng Repository, không có biến/import thừa, bỏ các `System.out.println`. Cấu hình Springdoc OpenAPI có nút `Authorize (Bearer JWT)` và mô tả rõ header `Idempotency-Key`.
  - **Tiêu chí đạt:** Mở `/swagger-ui.html` đi trọn 1 lượt flow `Register -> Login -> Create Event -> Book Order -> Confirm -> Logout` mượt mà không lỗi.
  - **KHÔNG nên làm hôm nay:** Không đập đi viết lại kiến trúc thành 5 tầng quá phức tạp (over-engineering) khi dự án đã sạch sẽ.

- [ ] **Ngày 39: Đóng Gói Tài Liệu "AI-Assisted Engineering Workflow" (`/docs/ai-workflow.md`)**
  - **Nhiệm vụ (90p):** Viết 1 trang trình bày cách bạn làm việc với AI trong dự án này: sơ đồ quy trình 5 bước, vai trò của `AGENTS.md`, và **liệt kê 4–5 lỗi thật AI đã từng đề xuất sai trong quá trình bạn làm dự án** (ví dụ: dùng `FetchType.EAGER`, quên `SKIP LOCKED`, quên `afterCommit`, dùng `GET+DECR` rời rạc) cùng cách bạn dùng Test & Guardrail để chặn nó.
  - **Tiêu chí đạt:** File `/docs/ai-workflow.md` súc tích, chân thực, dẫn link thẳng tới `AGENTS.md` và các file test chứng minh.
  - **KHÔNG nên làm hôm nay:** Không viết khoe khoang chung chung kiểu "I used AI to boost productivity 10x" mà không có bằng chứng kỹ thuật.

- [ ] **Ngày 40: Viết `README.md` Đẳng Cấp Hiring Manager (Điểm Chạm Quan Trọng Nhất)**
  - **Nhiệm vụ (90p):** Viết `README.md` (tiếng Anh ngắn gọn, súc tích — hoặc song ngữ gọn) gồm đúng 6 phần: (1) Problem Statement & Architecture Diagram (Mermaid), (2) Core Engineering Challenges Solved (gạch đầu dòng đi thẳng vào kỹ thuật), (3) **Real Benchmark Table (`k6` & `EXPLAIN ANALYZE` Before/After)**, (4) Architecture Decision Records (link 3 ADRs), (5) AI-Assisted Workflow Showcase, (6) Run Locally in 1 Command (`docker compose up`).
  - **Tiêu chí đạt:** Nhờ AI đóng vai Engineering Manager chấm điểm README trong 60 giây đọc lướt -> đạt ≥ 8.5/10 về độ rõ ràng và sức thuyết phục.
  - **KHÔNG nên làm hôm nay:** Không viết đoạn văn dài lê thê 10 dòng không có bảng số liệu, sơ đồ, hay ví dụ cụ thể.

- [ ] **Ngày 41: Dọn Dẹp Repo, Kiểm Tra Secret & Test "Fresh Clone"**
  - **Nhiệm vụ (90p):** Quét toàn bộ repo đảm bảo không có mật khẩu/secret cứng trong lịch sử, cập nhật `.gitignore` sạch sẽ, ghim repo `ticketpulse` lên vị trí số 1 trên GitHub Profile. Clone repo sang 1 thư mục trống hoàn toàn mới và làm theo đúng hướng dẫn trong README để kiểm tra.
  - **Tiêu chí đạt:** Chạy `git clone` -> `docker compose up` và `./mvnw test` trên thư mục mới thành công 100% không cần chỉnh tay bất kỳ cấu hình nào.
  - **KHÔNG nên làm hôm nay:** Không bỏ qua bước test fresh clone (rất nhiều ứng viên bị mất điểm vì recruiter clone về chạy không lên!).

- [ ] **Ngày 42: Viết CV 1 Trang Chuẩn ATS & Impact-Driven**
  - **Nhiệm vụ (90p):** Soạn CV **đúng 1 trang PDF** (mẫu tối giản kiểu Jake's Resume / Harvard, 1 cột, chữ rõ). Mục Dự án `TicketPulse` viết 4–5 bullet theo công thức **Giải quyết vấn đề gì + Công nghệ nào + Con số chứng minh** (ví dụ: *"Prevented flash-sale overselling under 500 concurrent VUs (0% oversell in k6) via PostgreSQL atomic conditional updates and DB-enforced Idempotency-Key"*). Đưa mục kỹ năng đúng những gì bạn thực sự trả lời được sâu.
  - **Tiêu chí đạt:** CV gọn 1 trang, mọi link (GitHub, README, LinkedIn) bấm vào hoạt động; bạn có thể bảo vệ sâu 3 tầng câu hỏi cho MỌI từ khóa xuất hiện trên CV.
  - **KHÔNG nên làm hôm nay:** Không dùng thanh % kỹ năng (`Spring Boot 85%`), không nhồi nhét những công nghệ chỉ mới đọc qua (Kafka, K8s, AWS...) nếu chưa làm thật.

- [ ] **Ngày 43: Adversarial CV Audit & Tối Ưu Hồ Sơ Tuyển Dụng**
  - **Nhiệm vụ (90p):** Lấy 3 JD thật vị trí Intern/Fresher Java Spring Boot tại Việt Nam (ITviec, TopDev, LinkedIn). Đưa CV + 3 JD cho AI đóng vai Technical Recruiter chấm độ khớp từ khóa, soi điểm mờ nhạt và chỉnh sửa CV. Đồng bộ hóa phần tiêu đề & mô tả dự án lên LinkedIn / ITviec / TopDev.
  - **Tiêu chí đạt:** CV không còn câu mô tả kiểu CRUD chung chung ("Built CRUD APIs for user management"); hồ sơ LinkedIn và GitHub đồng bộ 100% với CV.
  - **KHÔNG nên làm hôm nay:** Không nói quá sự thật hoặc giữ lỗi chính tả tiếng Anh/Việt trên CV.

- [ ] **Ngày 44: Lập Phễu 25–30 Công Ty Mục Tiêu & Mẫu Tin Nhắn Ứng Tuyển**
  - **Nhiệm vụ (90p):** Tạo bảng theo dõi ứng tuyển (Google Sheet / Notion) lọc ra 25–30 JD đang tuyển thật, chia 3 nhóm: **Nhóm A (5–7 công ty dream/lớn)**, **Nhóm B (12–15 công ty product/outsource vừa tầm)**, **Nhóm C (8–10 công ty startup/tuyển gấp)**. Viết 1 mẫu email/cover note 4 dòng nhấn thẳng vào dự án `TicketPulse` có số liệu `k6` và quy trình AI Workflow.
  - **Tiêu chí đạt:** Có đủ 25–30 link JD đang mở trong bảng theo dõi + mẫu email ứng tuyển gọn dưới 100 chữ.
  - **KHÔNG nên làm hôm nay:** Không chờ "học cho hoàn hảo rồi mới nộp" — trì hoãn nộp CV là lỗi khiến kế hoạch 2 tháng chắc chắn bị lỡ hạn!

- [ ] **Ngày 45 (MỐC BẢN LỀ — LAUNCH DAY): Nộp CV Đợt 1 (10–15 Hồ Sơ)**
  - **Nhiệm vụ (90p):** Nộp CV ngay cho **10–15 công ty thuộc Nhóm B & Nhóm C trước** (để lấy phản hồi thị trường nhanh và cọ xát phỏng vấn thực tế trước khi đánh Nhóm A!). Chủ động nhắn tin lịch sự trên LinkedIn cho 3 Technical Recruiter đang đăng tin tuyển Java Intern/Fresher.
  - **Tiêu chí đạt:** Ít nhất 10 hồ sơ đã gửi thành công và cập nhật ngày nộp vào bảng theo dõi.
  - **KHÔNG nên làm hôm nay:** Không spam 100 CV không đọc JD, và không nộp hết Nhóm A (công ty dream) ngay hôm nay trước khi kịp tập dượt phỏng vấn.

---

### GIAI ĐOẠN 6 (Ngày 46–60): Thực Chiến Phỏng Vấn, Củng Cố Nền Tảng & Chốt Offer

#### Tuần 7–8 — Sẵn sàng vượt qua mọi vòng Technical, Live Coding & Deep-Dive

- [ ] **Ngày 46: Java Core & Collections Deep Drill (Không dùng AI)**
  - **Nhiệm vụ (90p):** Ôn và tự code thử 1 đoạn nhỏ minh họa: cơ chế bên trong `HashMap` (hash -> bucket -> LinkedList -> Red-Black Tree khi >= 8, resize/rehashing), `ConcurrentHashMap` (CAS + khóa từng bucket), hợp đồng `equals()` & `hashCode()`, `String` immutability & String Pool, `ArrayList` vs `LinkedList`.
  - **Tiêu chí đạt:** Tự giải thích rõ không cần tra cứu: *Điều gì xảy ra nếu sửa 1 field dùng trong `hashCode()` sau khi đưa object vào `HashMap`?*
  - **KHÔNG nên làm hôm nay:** Không học vẹt lý thuyết từ blog mà không tự gõ thử 15 dòng code kiểm chứng.

- [ ] **Ngày 47: JVM, Bộ Nhớ & Garbage Collection Cốt Lõi Cho Fresher**
  - **Nhiệm vụ (45p):** Nắm chắc cấu trúc bộ nhớ JVM (Stack, Heap Young/Old Gen, Metaspace), nguyên lý Mark-and-Sweep / Generational GC, Stop-The-World, sự khác nhau giữa `OutOfMemoryError` và `StackOverflowError`. Liệt kê 4 nguyên nhân gây Memory Leak thực tế trong Spring Boot (static list, `ThreadLocal`/`MDC` quên `remove()`, cache không có TTL/max size, không đóng I/O stream).
  - **Tiêu chí đạt:** Tự giải thích được câu hỏi: *Tại sao `MDC.clear()` trong khối `finally` ở Ngày 4 lại giúp ngăn Memory Leak và rò rỉ `traceId` giữa các user trên Tomcat Thread Pool?*
  - **KHÔNG nên làm hôm nay:** Không sa đà vào tuning hàng chục tham số GC nâng cao (ZGC, G1 region sizing) vượt xa yêu cầu Intern/Fresher.

- [ ] **Ngày 48: Java Concurrency & Multithreading Thực Chiến**
  - **Nhiệm vụ (45p):** Ôn tập `Thread` vs `Runnable`/`Callable`, `volatile` (visibility) vs `synchronized` (mutual exclusion + visibility) vs `AtomicInteger` (CAS), `ThreadPoolExecutor` (corePoolSize, maxPoolSize, workQueue, rejection policy), `CompletableFuture`. Tự viết 25 dòng code tạo Deadlock rồi sửa bằng thứ tự khóa cố định.
  - **Tiêu chí đạt:** Giải thích rõ cách Tomcat dùng Thread Pool xử lý hàng trăm HTTP request đồng thời và vì sao 1 Bean Singleton trong Spring có biến instance thay đổi được sẽ gây lỗi Race Condition.
  - **KHÔNG nên làm hôm nay:** Không học lan man các class hiếm hỏi (`ForkJoinPool` internals, `Phaser`, `StampedLock`).

- [ ] **Ngày 49: SQL Thực Chiến & Database Internals Drill**
  - **Nhiệm vụ (45p):** Tự viết **không dùng AI** 3 bài SQL hay ra đề test đầu vào: (1) Tìm top 3 user có tổng giá trị đơn hàng cao nhất mỗi Event (dùng `ROW_NUMBER()` / `DENSE_RANK()`), (2) Tìm các Event chưa có bất kỳ đơn hàng nào (`LEFT JOIN ... IS NULL` / `NOT EXISTS`), (3) Giải thích vì sao `WHERE YEAR(created_at) = 2026` không dùng được B-Tree Index và cách viết lại dạng range query.
  - **Tiêu chí đạt:** Chạy cả 3 câu SQL trực tiếp trên database Postgres `ticketpulse` ra kết quả chính xác và kiểm tra `EXPLAIN`.
  - **KHÔNG nên làm hôm nay:** Không chỉ quen viết Spring Data JPA method name (`findBy...`) mà quên mất cú pháp SQL thuần.

- [ ] **Ngày 50: Spring Boot & Web Architecture Internals Drill**
  - **Nhiệm vụ (45p):** Ôn nhanh bộ câu hỏi kinh điển của Spring: Bean Lifecycle, 5 Bean Scopes (Singleton vs Prototype — bẫy inject Prototype vào Singleton), Constructor Injection vs Field Injection (`@Autowired`), thứ tự chạy của `Filter -> DispatcherServlet -> Interceptor -> AOP -> Controller`, sự khác biệt `@Component` / `@Service` / `@Repository` (dịch `SQLException` sang `DataAccessException`!), và HTTP Idempotency (`PUT` vs `PATCH` vs `POST`).
  - **Tiêu chí đạt:** Tự vẽ sơ đồ vòng đời request + giải thích mạch lạc tất cả 6 chủ đề trên trong 10 phút không nhìn tài liệu.
  - **KHÔNG nên làm hôm nay:** Không bỏ qua câu *"Constructor Injection tốt hơn `@Autowired` trên field ở những điểm nào?"* (rất hay được hỏi mở màn!).

- [ ] **Ngày 51: Live Coding Thực Chiến #1 (Thuật Toán Tỷ Lệ Ra Cao — Không AI)**
  - **Nhiệm vụ (45p):** Giải 2 bài thuật toán kinh điển nhóm **HashMap & Two Pointers** (ví dụ: *Group Anagrams* và *Longest Substring Without Repeating Characters*) hoàn toàn tự code tay, nói thành tiếng hướng giải trước khi gõ, tự test edge cases (chuỗi rỗng, ký tự trùng, 1 ký tự) và phân tích Big-O Time/Space.
  - **Tiêu chí đạt:** Cả 2 bài pass toàn bộ test case và giải thích đúng độ phức tạp thời gian/bộ nhớ trong khung 45 phút.
  - **KHÔNG nên làm hôm nay:** Không cày LeetCode Hard hay Dynamic Programming khó (tỷ lệ gặp ở vị trí Intern/Fresher Spring Boot rất thấp).

- [ ] **Ngày 52: Live Coding Thực Chiến #2 (Stack/Intervals + Java Stream API)**
  - **Nhiệm vụ (45p):** Giải 1 bài nhóm **Stack hoặc Merge Intervals** (20p) + 3 bài tập xử lý dữ liệu nghiệp vụ bằng **Java Stream API & `Optional`** (25p: gom nhóm danh sách Order theo Event bằng `Collectors.groupingBy`, tính tổng doanh thu bằng `BigDecimal::add`, lọc top N không gây `NullPointerException`).
  - **Tiêu chí đạt:** Code sạch, dùng `BigDecimal` cho tiền (không bao giờ dùng `double`/`float`!), không lạm dụng `Optional.get()` thiếu kiểm tra.
  - **KHÔNG nên làm hôm nay:** Không viết chuỗi Stream lồng nhau rối rắm khó debug khi một vòng `for` đơn giản rõ nghĩa hơn.

- [ ] **Ngày 53: Diễn Tập Thực Chiến — AI-Native Feature Delivery Dưới Áp Lực 45 Phút**
  - **Nhiệm vụ (45p):** Tự đóng vai vừa nhận 1 ticket mới từ Tech Lead: *"Thêm tính năng Flash-Voucher (mã giảm giá có tổng lượt dùng toàn hệ thống giới hạn và mỗi user chỉ dùng tối đa 1 lần)"*. Tạo branch mới `feat/flash-voucher` và chạy trọn **Quy trình AI 5 bước** đúng trong 45 phút: Spec (8p) -> Plan & Migration (7p) -> Code Slice + Concurrent Test (20p) -> Adversarial Review & Commit (10p).
  - **Tiêu chí đạt:** Hoàn thành 1 nhánh code sạch có test chứng minh 20 luồng dùng cùng 1 mã voucher chỉ có đúng số lượng cho phép được áp dụng; bạn giải thích trôi chảy từng dòng code trong PR.
  - **KHÔNG nên làm hôm nay:** Không chấp nhận code AI sinh ra nếu chưa có test chứng minh voucher không bị race condition hay dùng quá số lượt.

- [ ] **Ngày 54: Mock Interview #1 — Phản Biện Dự Án `TicketPulse` (AI Đóng Vai Tech Lead Khó Tính)**
  - **Nhiệm vụ (45p):** Bắt đầu bằng 3 phút tự giới thiệu dự án `TicketPulse`. Sau đó yêu cầu AI đóng vai Tech Lead hỏi xoáy liên hoàn 10 câu ("Tại sao không dùng Optimistic Lock?", "Nếu Redis sập thì app có chết theo không?", "Làm sao biết query nào chậm trên Production?", "Nếu traffic tăng 10 lần thì điểm nào nghẽn đầu tiên?", "Bạn kiểm soát AI ra sao để nó không sinh bug bảo mật?").
  - **Tiêu chí đạt:** Trả lời thuyết phục ≥ 8/10 câu bằng tư duy trade-off và số liệu thật; ghi rõ 2 điểm trả lời còn yếu ra giấy.
  - **KHÔNG nên làm hôm nay:** Không cố chém gió khi gặp câu chưa biết — hãy tập cách nói chuyên nghiệp: *"Phần này em chưa triển khai thực tế, nhưng theo hiểu biết của em hướng tiếp cận sẽ là..., em sẽ kiểm chứng thêm."*

- [ ] **Ngày 55: Vá Lỗ Hổng Từ Mock #1 & Nộp CV Đợt 2 (Nhóm Công Ty Dream!)**
  - **Nhiệm vụ (45p):** 25p: Nghiên cứu & giải quyết dứt điểm 2 điểm yếu lộ ra ở Ngày 54 (có thể bổ sung circuit-breaker/fallback ngắn cho Redis hoặc ghi chú giải pháp rõ ràng). 20p: Tinh chỉnh nhẹ CV dựa trên phản hồi từ Đợt 1 và **nộp CV vào 5–10 công ty Nhóm A (công ty mục tiêu tốt nhất)** + cập nhật bảng theo dõi.
  - **Tiêu chí đạt:** Tổng số hồ sơ chất lượng đã nộp đạt **20–25 công ty**; 2 lỗ hổng của ngày 54 đã trả lời lại trôi chảy.
  - **KHÔNG nên làm hôm nay:** Không nản lòng nếu một vài hồ sơ Đợt 1 bị từ chối hoặc chưa phản hồi (tỷ lệ gọi phỏng vấn 15–25% là bình thường với Fresher).

- [ ] **Ngày 56: System Design Cơ Bản Cho Intern/Fresher**
  - **Nhiệm vụ (45p):** Luyện trình bày 1 bài toán thiết kế cơ bản trên giấy/Excalidraw trong 30 phút (ví dụ: *Scale hệ thống `TicketPulse` từ 500 RPS lên 10.000 RPS* hoặc *Thiết kế hệ thống URL Shortener*): Yêu cầu chức năng/phi chức năng -> Ước lượng tải cơ bản -> Kiến trúc (Load Balancer, Stateless App, Read Replica, Redis Cache, Message Queue/Outbox) -> Chỉ ra 2 Bottleneck lớn nhất và cách giải quyết.
  - **Tiêu chí đạt:** Tự vẽ được sơ đồ mạch lạc từ 1 server -> multi-server mà không bị lúng túng ở các vấn đề: Session/Auth stateless, DB Write Bottleneck, Cache Consistency.
  - **KHÔNG nên làm hôm nay:** Không vẽ 15 microservices + Kubernetes + Kafka khi chưa giải thích được vì sao 1 database Postgres bị nghẽn.

- [ ] **Ngày 57: Mock Interview #2 — Full 45 Phút Như Phỏng Vấn Thật**
  - **Nhiệm vụ (45p):** Chạy mô phỏng trọn vẹn 1 buổi phỏng vấn Backend Intern/Fresher: 5p giới thiệu bản thân -> 15p hỏi nhanh Java/SQL/Spring Core -> 15p soi sâu `TicketPulse` & AI Workflow -> 10p giải 1 bài live coding/SQL nhỏ + đặt câu hỏi ngược cho nhà tuyển dụng.
  - **Tiêu chí đạt:** Tự chấm điểm trung bình ≥ 8/10 trên 4 tiêu chí: Kiến thức nền tảng, Độ sâu dự án, Tư duy giải quyết vấn đề (think out loud), Giao tiếp rõ ràng.
  - **KHÔNG nên làm hôm nay:** Không im lặng quá 30 giây khi đang suy nghĩ bài live coding — luôn nói ra hướng tiếp cận để interviewer nắm được tư duy của bạn.

- [ ] **Ngày 58: Chuẩn Bị 4 Câu Chuyện STAR & Trình Bày "Cách Tôi Dùng AI Có Trách Nhiệm"**
  - **Nhiệm vụ (45p):** Soạn và tập nói trôi chảy 4 câu chuyện theo khung **STAR** (Situation - Task - Action - Result), mỗi chuyện đúng 90 giây: (1) Lần debug lỗi Overselling / N+1 khó nhất, (2) Lần AI gợi ý code tưởng đúng nhưng sai bản chất và cách bạn phát hiện + viết rule chặn lại, (3) Một quyết định kỹ thuật có trade-off bạn phải chọn, (4) Cách bạn tự học công nghệ mới. Chuẩn bị 3 câu hỏi thông minh hỏi ngược công ty cuối buổi.
  - **Tiêu chí đạt:** Kể lại trôi chảy cả 4 câu chuyện không nhìn giấy, mỗi câu chuyện đều có con số hoặc kết quả kiểm chứng cụ thể.
  - **KHÔNG nên làm hôm nay:** Không nói *"Em dùng AI để nó viết hết code cho nhanh"* — hãy nhấn mạnh bạn dùng AI theo quy trình **Spec -> Plan -> Test-First -> Adversarial Review** để tăng tốc mà vẫn làm chủ 100% chất lượng.

- [ ] **Ngày 59: Tạo Cheat-Sheet 1 Trang & Retro Các Buổi Phỏng Vấn Thật**
  - **Nhiệm vụ (45p):** Tổng hợp 1 trang Cheat-Sheet cá nhân gồm 15 chi tiết hay quên nhất (HTTP codes, Isolation levels, Spring Proxy, HikariCP, JWT Rotation, Locking trade-offs, Big-O). Đồng thời ghi chép và giải triệt để mọi câu hỏi từng gặp trong các bài test/phỏng vấn thật Đợt 1–2 (nếu chưa tới ngày phỏng vấn thì làm 1 đề test online Java + SQL 30 phút).
  - **Tiêu chí đạt:** Đọc lại Cheat-Sheet 1 lượt và giải thích gọn toàn bộ 15 mục không bị vấp; mọi câu hỏi bị bí ở phỏng vấn thật đều đã có lời giải chuẩn.
  - **KHÔNG nên làm hôm nay:** Không nhồi nhét thêm framework hay lý thuyết hoàn toàn mới sát ngày đi phỏng vấn thật.

- [ ] **Ngày 60 (NGÀY NGHIỆM THU MỤC TIÊU): Kiểm Định Cổng "Sẵn Sàng Nhận Offer"**
  - **Nhiệm vụ (45p):** Đánh giá trung thực toàn bộ 6 tiêu chí ở bảng Cổng Nghiệm Thu bên dưới. Nếu còn bất kỳ tiêu chí nào chưa đạt -> lập tức lặp lại đúng các ngày tương ứng cho tới khi đạt. Với các buổi phỏng vấn đang diễn ra, gửi email cảm ơn ngắn gọn sau phỏng vấn và tiếp tục duy trì nhịp nộp thêm 5 CV/tuần cho tới khi cầm **Offer chính thức** trên tay.
  - **Tiêu chí đạt:** Đạt **6/6 tiêu chí** trong Cổng Nghiệm Thu bên dưới.
  - **KHÔNG nên làm hôm nay:** Không ngừng nộp CV hay dừng luyện tập chỉ vì mới qua vòng 1 của một công ty — chỉ dừng khi đã ký Offer!

---

## 5. Cổng Nghiệm Thu Cuối Lộ Trình (Job-Readiness Gate)

Lộ trình này **chỉ được coi là hoàn thành** khi bạn tự tin đánh dấu đủ cả 6 ô sau:

- [ ] **1. Dự án Điểm Nhấn Đạt Chuẩn Production:** Repo `ticketpulse` chạy lên bằng 1 lệnh `docker compose up`, CI GitHub Actions xanh với Testcontainers thật, README có bảng số liệu `k6` (0% oversell) & `EXPLAIN ANALYZE`, kèm 3 file ADR.
- [ ] **2. Làm Chủ 8 Kỹ Năng Cốt Lõi Ở Mức Sâu:** Không còn dừng ở "biết dùng annotation", mà hiểu rõ Proxy, `SecurityFilterChain`, Reuse Detection, IDOR, PersistenceContext, N+1, Keyset Pagination, Locking, Idempotency, Transaction-aware Caching, `SKIP LOCKED`, Outbox.
- [ ] **3. Thành Thạo Quy Trình Làm Việc Với AI:** Có sẵn `AGENTS.md`, bộ 3 template Spec/Plan/Review, đã tự chứng minh khả năng nhận 1 tính năng mới và giao hàng trong 45 phút (Ngày 53) mà vẫn phát hiện & chặn được lỗi do AI sinh ra.
- [ ] **4. Vững Nền Tảng Không Lệ Thuộc AI:** Tắt AI đi vẫn tự viết được SQL Window Function, giải bài thuật toán HashMap/Two Pointers/Stream API, và trả lời mạch lạc câu hỏi về Java Core, JVM, Concurrency, Spring Core.
- [ ] **5. CV 1 Trang Sắc Bén Có Số Liệu:** Không còn dòng mô tả CRUD mờ nhạt; mọi bullet đều có kết quả định lượng và bạn giải thích sâu được 3 tầng câu hỏi.
- [ ] **6. Phễu Tuyển Dụng Đang Chạy Thực Tế:** Đã nộp ≥ 20–25 hồ sơ chọn lọc từ Ngày 45–55, đã qua ít nhất 2 vòng Mock Interview và đang xử lý các vòng test/phỏng vấn thật để chốt Offer.
