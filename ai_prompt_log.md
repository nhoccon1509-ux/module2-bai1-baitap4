Bảng chẩn đoán liệt kê ít nhất 2 lỗi thiết kế trong cấu trúc rẽ nhánh hiện tại.
Dưới đây là bảng chẩn đoán các lỗi thiết kế trong cấu trúc rẽ nhánh của đoạn mã:

STT	Lỗi thiết kế	Mô tả	Hậu quả
1	Arrow Anti-Pattern (Nested if-else quá sâu)	Các câu lệnh if...else được lồng nhiều tầng (kiểm tra tuổi → ngày → thứ 3 → độ tuổi → thành viên → cuối tuần...).	Khó đọc, khó bảo trì, khó tìm lỗi và làm tăng Cyclomatic Complexity.
2	Thiếu Guard Clause	Điều kiện kiểm tra dữ liệu đầu vào (age > 0, dayOfWeek != null) bao bọc toàn bộ logic thay vì trả về ngay khi dữ liệu không hợp lệ.	Logic chính bị thụt lề nhiều cấp, làm mã dài và khó theo dõi.
3	Logic xử lý phân tán	Quy tắc giảm giá ngày Tuesday được xử lý riêng biệt, trong khi các quy tắc còn lại nằm ở nhánh khác.	Khó mở rộng hoặc thay đổi chính sách giá vì logic không tập trung.
4	Vi phạm nguyên tắc Single Responsibility (SRP)	Một phương thức vừa kiểm tra dữ liệu đầu vào, vừa xác định loại khách hàng, vừa tính giá vé và áp dụng khuyến mãi.	Phương thức quá nhiều trách nhiệm, khó tái sử dụng và kiểm thử.
5	Nhiều điều kiện lặp lại	Điều kiện isMember và kiểm tra cuối tuần xuất hiện ở nhiều nhánh khác nhau.	Dễ phát sinh lỗi khi sửa đổi chính sách giảm giá và làm mã dư thừa.
Kết luận

Ít nhất 2 lỗi thiết kế nổi bật của đoạn mã là:

Arrow Anti-Pattern (Nested if-else quá sâu) làm mã khó đọc và khó bảo trì.
Thiếu Guard Clause, khiến toàn bộ logic bị bao bọc trong nhiều tầng if, làm tăng độ phức tạp của chương trình.

Hai lỗi này là nguyên nhân chính khiến mã nguồn khó mở rộng và là mục tiêu cần cải thiện khi refactor.

