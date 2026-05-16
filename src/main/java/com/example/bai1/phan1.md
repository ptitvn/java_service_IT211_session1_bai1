Phần 1 – Phân tích logic
Các ứng dụng client không parse được dữ liệu vì phương thức 
getHotProducts() trả về chuỗi String từ products.toString(), 
đây chỉ là mô tả danh sách đối tượng trong Java chứ không phải JSON hợp lệ.
Do đó client nhận về dữ liệu sai định dạng,
không thể phân tích thành danh sách Product.

Nguyên nhân gốc rễ: Sai kiểu trả về, không để Spring Boot 
tự động chuyển đổi danh sách đối tượng sang JSON.