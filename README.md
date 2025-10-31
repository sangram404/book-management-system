#  Library Management System (Spring Boot)

A complete **Library Management System** built with **Spring Boot**, featuring book management, borrower management, fine policies, analytics, and borrowing workflows (borrow & return).  
This project demonstrates clean architecture, layered design, and production-grade best practices such as caching, transaction management, and validation.

---

##  Features

- **Book Management**
    - Add new books or increase stock
    - Update or soft-delete existing books
    - Filter and sort books by category, availability, etc.
    - View similar books by category and author
    - Check availability summaries across categories

- **Borrowing System**
    - Borrow and return books with validation on limits, availability, and overdue status
    - Track active and historical borrow records
    - Automatic fine calculation based on category policies

- **Borrower Management**
    - Register new borrowers with BASIC or PREMIUM membership
    - Membership-based borrow limits
    - View borrower activity and overdue borrowers

- **Fine Policies**
    - Define or update per-category fine policies
    - Default fallback fine if no policy found

- **Analytics**
    - Top borrowed books
    - Borrower activity summary (total borrowed, overdue count, total fines)

---

##  Tech Stack

| Layer | Technology                        |
|-------|-----------------------------------|
| **Backend Framework** | Spring Boot 3+                    |
| **Language** | Java 21                           |
| **Database** | H2  (in-memory)                   |
| **ORM** | Spring Data JPA (Hibernate)       |
| **Validation** | Jakarta Bean Validation (JSR 380) |
| **Caching** | Spring Cache (Simple)             |
| **Build Tool** | Maven                             |
| **API Documentation** | OpenAPI / Swagger (optional)      |

---

##  Project Setup

### 1. Clone the Repository

```bash
git clone https://github.com/sangram404/book-management-system.git
```

### 2. Configuration

Your project is **preconfigured** to use an **in-memory H2 database** — no external setup required.  
Data will reset each time the application restarts.

**`src/main/resources/application.properties`**
```properties
spring.application.name=book-management-system

spring.datasource.url=jdbc:h2:mem:librarydb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.username=admin
spring.datasource.password=admin
spring.datasource.driverClassName=org.h2.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

spring.cache.type=simple
logging.level.org.springframework.cache=DEBUG

springdoc.api-docs.version=OPENAPI_3_0

#app.data.seed=true
```

### 3. Build and Run

```Using Maven
mvn clean install
mvn spring-boot:run
```
---

##  Swagger Endpoints

---

### 1. **Swagger UI**
**URL:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
- Interactive web UI for exploring and testing APIs.
- Lists all endpoints, parameters, and example requests/responses.

### 2. **OpenAPI Docs**
**URL:** [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)
- Provides raw OpenAPI JSON specification for tools or integrations.


---

##  H2 Console Login Guide

---
###  URL
Access the console:
 [http://localhost:8080/h2-console/login.do](http://localhost:8080/h2-console/login.do)

###  Login Details
| Field | Value                                                            |
|--------|------------------------------------------------------------------|
| **Driver Class** | `org.h2.Driver`                                                  |
| **JDBC URL** | `jdbc:h2:mem:librarydb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE` |
| **User Name** | `admin`                                                          |
| **Password** | `admin`                                                          |

---

#  API Endpoints, Defaults & Validations Summary

This section lists all REST endpoints in the Library Management System, along with their default parameter values and request validations.

---

##  AnalyticsController (`/api/analytics`)

| HTTP Method | Endpoint | Parameters | Default Values | Validations |
|--------------|-----------|-------------|----------------|--------------|
| GET | `/top-borrowed-books` | `limit` (int) | `limit=5` | None |
| GET | `/borrower-activity` | — | — | None |

---

##  BookController (`/api/books`)

| HTTP Method | Endpoint | Parameters | Default Values | Validations |
|--------------|-----------|-------------|----------------|--------------|
| POST | `/api/books` | Request Body → `CreateBookRequest` | — |  `@Valid` — `title`: `@NotBlank`, `author`: `@NotBlank`, `copies`: `@Min(1)` |
| GET | `/api/books` | `category`, `available`, `page`, `size`, `sortBy`, `direction` | `page=0`, `size=10`, `sortBy=title`, `direction=ASC` | None |
| PUT | `/api/books/{id}` | Path: `id` (UUID), Body: `UpdateBookRequest` | — |  `@Valid` — `title`: `@NotBlank`, `author`: `@NotBlank`, `totalCopies`: `@Min(0)` |
| DELETE | `/api/books/{id}` | Path: `id` (UUID) | — | None |
| GET | `/api/books/similar/{id}` | Path: `id` (UUID) | — | None |
| GET | `/api/books/availabilitysummary` | — | — | None |

---

##  BorrowerController (`/api/borrowers`)

| HTTP Method | Endpoint | Parameters | Default Values | Validations |
|--------------|-----------|-------------|----------------|--------------|
| POST | `/api/borrowers` | Request Body → `CreateBorrowerRequest` | — |  `@Valid` — `name`: `@NotBlank`, `email`: `@NotBlank @Email`, `membershipType`: optional |
| GET | `/api/borrowers/{id}/records` | Path: `id` (UUID) | — | None |
| GET | `/api/borrowers/overdue` | — | — | None |

---

##  BorrowingController (`/api`)

| HTTP Method | Endpoint | Parameters | Default Values | Validations |
|--------------|-----------|-------------|----------------|--------------|
| POST | `/borrow` | Request Body → `BorrowAndReturnRequest` | — |  `@Valid` — `borrowerId`: `@NotNull`, `bookId`: `@NotNull` |
| POST | `/return` | Request Body → `BorrowAndReturnRequest` | — |  `@Valid` — `borrowerId`: `@NotNull`, `bookId`: `@NotNull` |
| GET | `/records/active` | — | — | None |

---

##  FinePolicyController (`/api/fine-policies`)

| HTTP Method | Endpoint | Parameters | Default Values | Validations |
|--------------|-----------|-------------|----------------|--------------|
| POST | `/api/fine-policies` | Request Body → `FinePolicyRequest` | — |  `@Valid` — `category`: `@NotBlank`, `finePerDay`: `@DecimalMin(0.1)` |

---

##  Summary of DTO Validations

| DTO | Field | Validation | Notes |
|------|--------|-------------|--------|
| `CreateBookRequest` | `title` | `@NotBlank` | Required |
|  | `author` | `@NotBlank` | Required |
|  | `copies` | `@Min(1)` | Must be ≥ 1 |
| `UpdateBookRequest` | `title` | `@NotBlank` | Required |
|  | `author` | `@NotBlank` | Required |
|  | `totalCopies` | `@Min(0)` | Can be zero |
| `CreateBorrowerRequest` | `name` | `@NotBlank` | Required |
|  | `email` | `@NotBlank`, `@Email` | Valid email required |
| `BorrowAndReturnRequest` | `borrowerId` | `@NotNull` | Required UUID |
|  | `bookId` | `@NotNull` | Required UUID |
| `FinePolicyRequest` | `category` | `@NotBlank` | Required |
|  | `finePerDay` | `@DecimalMin(0.1)` | Must be ≥ 0.1 |



 **Notes:**
- All `@Valid` DTOs ensure invalid data is rejected **before service logic executes**.
- Controllers use `ResponseEntity` for clean HTTP response handling.
- Default parameter values are applied automatically by Spring when not provided in the request.

---
# Exception Format

The Book Management System follows a **standardized exception format** to ensure consistency, clarity, and easy debugging across all API responses.  
All custom exceptions extend `BaseException` and implement the `IBaseException` interface, enforcing a uniform structure for error reporting.

---

##  Exception Structure

Each exception response includes the following fields:

| Field | Description                                                        |
|--------|--------------------------------------------------------------------|
| `type` | Type of exception.                                                 |
| `errorCode` | Unique identifier for the specific error (e.g., `BMS-001`).        |
| `errorDescription` | Human-readable message describing the problem.                     |
| `status` | HTTP status code (e.g., 400, 404, 500).                            |
| `timestamp` | Time when the error occurred (ISO-8601 format).                    |
| `instance` | (Optional) API endpoint or resource path where the error occurred. |



##  Defined Error Codes & Descriptions

| Error Code | Description |
|-------------|-------------|
| **BMS-001** | `totalCopies cannot be negative` |
| **BMS-002** | `Cannot delete: active borrow records exist for this book.` |
| **BMS-003** | `Borrow limit reached` |
| **BMS-004** | `No copies available` |
| **BMS-005** | `No active borrow record` |
| **BMS-006** | `Book not found` |
| **BMS-007** | `Borrower not found` |
| **BMS-008** | `Borrower already has this book` |



##  Exception Type

All these errors are represented through the custom class:
- **`BookManagementException`** — used for domain-specific (book or borrower related) errors in the system.



##  Benefits of This Approach

- **Consistency:** All errors follow the same structured format across services.
- **Clarity:** Each error has a clear and meaningful description mapped to a code.
- **Debuggability:** Easy for developers and clients to identify the exact cause of failure.
- **Traceability:** Timestamps and instance paths allow accurate tracking of issues.
- **Extensibility:** New error codes can be easily added without changing existing logic.
- **Standardization:** Aligns with REST API best practices and RFC 7807 (Problem Details) principles.



**Example Error Response:**

```json
{
  "type": "NOT_FOUND",
  "errorCode": "BMS-006",
  "errorDescription": "Book not found",
  "instance": "/api/books/123e4567-e89b-12d3-a456-426614174000",
  "status": 404,
  "timestamp": "2025-10-31T18:32:45Z"
}

```
---

##  GlobalExceptionHandler Overview

The `GlobalExceptionHandler` centralizes all error handling across the Book Management System.  
It ensures **consistent error responses** in a standard JSON format.

---

###  Exception Types Handled

| Exception Type | Error Type | Error Code | Description | Status |
|----------------|-------------|-------------|--------------|---------|
| `BookManagementException` | Custom (e.g., `NOT_FOUND`, `BAD_REQUEST`) | e.g., `BMS-006` | Defined in `BookManagementException` | Custom |
| `MethodArgumentNotValidException` | `INVALID` | `VALIDATION_ERROR` | Triggered when request validation (`@Valid`) fails | 400 |
| `MethodArgumentTypeMismatchException` | `INVALID` | `TYPE_MISMATCH` | Wrong data type in request parameter | 400 |
| `Exception` | `INTERNAL-SERVER-ERROR` | `INTERNAL_ERROR` | Any unhandled server error | 500 |

---


##  OverdueScheduler Overview

The `OverdueScheduler` is a background job that **runs daily at 1:00 AM** to check for overdue borrowed books.

---

###  Key Details

| Aspect | Description |
|--------|--------------|
| **Annotation** | `@Scheduled(cron = "0 0 1 * * *")` — runs every day at 1:00 AM |
| **Purpose** | Fetch all borrow records past their due date and log the count |
| **Repository Used** | `BorrowRecordRepository.findOverdue(LocalDate.now())` |
| **Logging** | Logs overdue count as `INFO` if any exist, otherwise `DEBUG` |


###  Benefits
- Automates overdue checks daily
- Keeps system logs updated for admin review
- Reduces manual intervention for overdue tracking

---

##  BookService Caching Overview

The `BookService` uses **Spring Cache** to improve performance and reduce database load.

---

###  How It Works

| Annotation | Purpose |
|-------------|----------|
| `@Cacheable("books")` | Caches book listing results for specific filter parameters. |
| `@CacheEvict(value = "books", allEntries = true)` | Clears the cache whenever a book is created, updated, or deleted. |



###  Example Flow

```java
@Cacheable(value = "books", key = "T(String).format('%s-%s-%s-%s-%s-%s', #category, #available, #page, #size, #sortBy, #direction)")
public List<BookDto> list(...) {
    return bookRepository.findAll(...);
}
```

- First call → fetches from DB and stores result in cache.
- Next calls with same parameters → served directly from cache (faster).
- When books change → cache is cleared via @CacheEvict to keep data fresh.


###  Benefits

- Reduces redundant DB queries
- Improves API response time
- Ensures data consistency after updates or deletes
---

##  DataInitializer (Test Data Seeder)

---

###  Purpose
Seeds sample **books**, **borrowers**, and **fine policies** for **testing/demo only** when the app starts.

### ️ Behavior
- Runs **only if** `app.data.seed=true` is set in `application.properties`.
- If not defined, it **won’t run** (`matchIfMissing = false`).
- Inserts test data only when related tables are empty.

###  Note
- Useful for local testing  
- Should not be enabled in production
