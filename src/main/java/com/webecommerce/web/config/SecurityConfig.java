package com.webecommerce.web.config;
//cấu hình spring sercurity 
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // Bean định nghĩa cấu hình bảo mật cho các yêu cầu HTTP
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        // Cấu hình các yêu cầu HTTP và quyền truy cập vào các đường dẫn
        http
            .authorizeHttpRequests(auth -> auth
                // Cho phép truy cập tự do đến các đường dẫn /, /signup, /login và các tệp tĩnh (CSS, JS, Images)
                .requestMatchers("/","/logout","/cart","/view_product", "/signup","/loginn", "/login", "/css/**", "/js/**", "/images/**","/users").permitAll()
                // Các yêu cầu khác phải được xác thực (đăng nhập)
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                // Tùy chỉnh trang đăng nhập của ứng dụng, sử dụng trang /login nếu có
//                .loginPage("/login") // custom login page nếu có
                .permitAll() // Cho phép mọi người truy cập trang login mà không cần đăng nhập
            )
            .logout(logout -> logout
                // Cấu hình cho logout: sau khi logout, người dùng sẽ được chuyển hướng về /login?logout
                .logoutSuccessUrl("/")
                .permitAll() // Cho phép mọi người thực hiện logout
            )
            // Tắt CSRF cho dễ dàng phát triển (chỉ nên dùng trong môi trường phát triển, có thể gây rủi ro bảo mật trong môi trường sản xuất)
            .csrf(csrf -> csrf.disable());

        // Trả về cấu hình bảo mật đã được thiết lập
        return http.build();
    }

    // Bean định nghĩa PasswordEncoder để mã hóa mật khẩu người dùng
    @Bean
    public PasswordEncoder passwordEncoder() {
        // Dùng BCryptPasswordEncoder để mã hóa mật khẩu
        return new BCryptPasswordEncoder();
    }
    
   
   
    
    
}
