# Bài tập 4: Kết hợp AOP + Logging + Exception Handler cho StudentController

## Chạy project

```bash
mvn spring-boot:run
```

Base URL:

```text
http://localhost:8080/api/students
```

## API

| Method | Endpoint | Mô tả |
|---|---|---|
| GET | `/api/students` | Lấy danh sách sinh viên |
| GET | `/api/students/{id}` | Lấy sinh viên theo ID |
| POST | `/api/students` | Thêm sinh viên mới |
| PUT | `/api/students/{id}` | Cập nhật sinh viên |
| DELETE | `/api/students/{id}` | Xóa sinh viên |

## AOP Logging

- `@Before`: log method controller + args.
- `@AfterThrowing`: log exception message khi service ném exception.
- `@Around`: đo thời gian thực thi controller.

## Exception Handler

`StudentNotFoundException` trả về HTTP 404:

```json
{
  "error": "Student not found with id = 99",
  "status": 404
}
```

## Test nhanh lỗi 404

```http
GET http://localhost:8080/api/students/999
```

Console sẽ có log dạng:

```text
INFO  - StudentController - Request received: GET /api/students/999
INFO  - LoggingAspect - [AOP BEFORE] Controller method called: getStudentById, args=[999]
WARN  - LoggingAspect - [AOP AFTER THROWING] Service method: getStudentById, exceptionMessage=Student not found with id = 999
WARN  - GlobalExceptionHandler - StudentNotFoundException handled: Student not found with id = 999
INFO  - LoggingAspect - [AOP AROUND] Controller method getStudentById executed in 8 ms
```
