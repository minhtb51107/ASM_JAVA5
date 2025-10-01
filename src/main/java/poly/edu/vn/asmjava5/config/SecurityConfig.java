package poly.edu.vn.asmjava5.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
    // Tạo một Bean PasswordEncoder để có thể inject ở nơi khác
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) 
            .authorizeHttpRequests(auth -> auth
                // Cho phép truy cập vào các tài nguyên tĩnh mà không cần xác thực
                .requestMatchers("/css/**", "/js/**", "/images/**", "/assets/**").permitAll()
                
                // Cho phép truy cập các trang công khai
                .requestMatchers("/home/**", "/product/**", "/auth/**", "/cart/**").permitAll()
                
                // Tất cả các request khác đều yêu cầu xác thực (nhưng Interceptor của bạn sẽ xử lý việc này)
                .anyRequest().permitAll() // Tạm thời cho phép tất cả, để Interceptor hoạt động
            )
            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable());

        return http.build();
    }
}