# SS17-BT03: Phân quyền nâng cao - Hệ thống Quản lý Dự án

## Phần 1 - Phân tích logic

**Chọn @PreAuthorize** vì yêu cầu "chỉ người tạo task mới được xóa task" cần kiểm tra dữ liệu động (taskId, username người đăng nhập so với người tạo task).

| | @Secured | @PreAuthorize |
|---|---|---|
| Cú pháp | Chỉ kiểm tra role: `@Secured("ROLE_ADMIN")` | Dùng SpEL: `@PreAuthorize("hasRole('ADMIN') or #username == authentication.name")` |
| Kiểm tra động | Không hỗ trợ | Hỗ trợ truy cập tham số phương thức, gọi bean method |
| Phù hợp | Phân quyền tĩnh theo role | Phân quyền dựa trên dữ liệu đầu vào, owner, điều kiện phức tạp |

`@Secured` không thể kiểm tra `taskId` thuộc về ai → phải dùng `@PreAuthorize` với SpEL gọi `taskService.isTaskOwner(taskId, authentication.name)`.

## Phần 2 - Mã nguồn

```java
@PostMapping("/projects")
@PreAuthorize("hasRole('PO')")

@PutMapping("/sprints/{id}")
@PreAuthorize("hasRole('SM')")

@PutMapping("/tasks/{taskId}/status")
@PreAuthorize("(hasRole('DEV') or hasRole('QA')) and @taskService.isTaskOwner(#taskId, authentication.name)")

@DeleteMapping("/tasks/{taskId}")
@PreAuthorize("hasRole('PO') or @taskService.isTaskOwner(#taskId, authentication.name)")
```
