Một API robust cần trả về đúng HTTP Status Code để:
Client dễ xử lý logic
Tăng khả năng tích hợp giữa nhiều hệ thống
Giảm lỗi parsing dữ liệu
Tuân thủ chuẩn RESTful API

Nếu Item không tồn tại:
Server có thể trả về: 200 OK + null hoặc 200 OK + {}

ResponseEntity cho phép:
Kiểm soát HTTP Status
Header
Body response

Spring Boot mặc định hỗ trợ JSON thông qua Jackson