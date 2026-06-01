# Phân tích

Việc chèn `System.currentTimeMillis()` trực tiếp vào từng phương thức là một ví dụ điển hình của việc trộn lẫn nhiều mối quan tâm trong cùng một nơi. Cách làm này vi phạm nguyên tắc Tách biệt mối quan tâm (Separation of Concerns) và làm giảm tính Đơn trách nhiệm (Single Responsibility Principle), vì logic nghiệp vụ bị dính chặt với logic đo hiệu năng.

Đây cũng là một dạng `code tangling` với một `cross-cutting concern` như logging/monitoring. Dùng Aspect AOP giúp tách phần đo thời gian ra khỏi `TransactionService`, giúp code gọn, dễ bảo trì và áp dụng đồng loạt cho toàn bộ package `com.bank.digital.transaction.service`.
