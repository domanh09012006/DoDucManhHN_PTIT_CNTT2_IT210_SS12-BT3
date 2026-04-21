Việc đưa các thông số cấu hình ra file riêng mang lại 3 lợi ích cốt lõi:

Dễ dàng bảo trì (Maintainability): Khi bệnh viện thay đổi Hotline hoặc tên thương hiệu, bạn chỉ cần sửa duy nhất 1 dòng
trong file cấu hình thay vì phải lục tìm trong hàng trăm file Java.

Tách biệt môi trường (Environment Separation): Bạn có thể dễ dàng thay đổi địa chỉ Database Server cho môi trường Phát
triển (Dev), Kiểm thử (Test) và Triển khai (Prod) mà không cần phải biên dịch (compile) lại mã nguồn.

Bảo mật: Các thông tin nhạy cảm như mật khẩu database hay API Key sẽ không xuất hiện trực tiếp trong code, giúp tránh rò
rỉ khi chia sẻ mã nguồn.