Phân tích bài toán
Input
- amount
- toUser
- otp

Output
- Thông báo thành công nếu OTP hợp lệ
- Thông báo lỗi nếu OTP sai, null hoặc rỗng

Tại sao dùng Custom Annotation tốt hơn Pointcut theo tên hàm?
Nếu dùng Pointcut theo tên hàm:

Ví dụ:
execution(* *withdraw*(..))
execution(* *transfer*(..))

thì có nhược điểm:
- Phụ thuộc vào tên method
- Đổi tên hàm sẽ dễ làm mất bảo mật
- Khó mở rộng
- Khó bảo trì
- Dễ quên khi thêm chức năng mới

Custom Annotation giúp:
- Đánh dấu rõ ràng method nào cần OTP
- Không phụ thuộc tên hàm
- Dễ đọc code
- Dễ mở rộng
- Tách biệt logic bảo mật và nghiệp vụ

Ví dụ:
@RequiresOTP

=> Nhìn vào method là biết cần xác thực OTP.