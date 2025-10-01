package poly.edu.vn.asmjava5.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import poly.edu.vn.asmjava5.interceptor.AuthInterceptor;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {
    @Autowired
    AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
            .addPathPatterns("/order/**", "/admin/**", "/account/edit-profile", "/account/change-password") // Các đường dẫn cần bảo vệ
            .excludePathPatterns("/auth/**", "/assets/**", "/home/index"); // Các đường dẫn công khai
    }
}