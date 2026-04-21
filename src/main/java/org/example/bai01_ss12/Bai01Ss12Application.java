package org.example.bai01_ss12;

/*
PHẦN 1 - PHÂN TÍCH

1. Vì sao spring-boot-starter-web được gọi là "Starter"?
- Vì đây là một gói dependency tổng hợp (bundle) do Spring Boot cung cấp.
- Chỉ cần thêm 1 dependency này, hệ thống sẽ tự động kéo theo nhiều thư viện cần thiết cho Web.

2. Nó giúp chúng ta không phải khai báo những thư viện nào?
- spring-web (xử lý request/response)
- spring-webmvc (mô hình MVC)
- jackson-databind (chuyển đổi JSON <-> Java Object)
- tomcat-embed-core (server Tomcat nhúng)
- tomcat-embed-websocket
- validation-api
- và nhiều thư viện liên quan khác

3. Lợi ích:
- Không cần cấu hình XML phức tạp như dự án cũ
- Không cần cài đặt server Tomcat riêng (vì đã có Embedded Tomcat)
- Tránh lỗi xung đột phiên bản thư viện
- Tận dụng Auto-Configuration của Spring Boot

=> Kết luận:
spring-boot-starter-web giúp đơn giản hóa việc phát triển ứng dụng Web,
giảm cấu hình thủ công và cho phép chạy ứng dụng ngay lập tức.
*/

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bai01Ss12Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai01Ss12Application.class, args);
        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }
}