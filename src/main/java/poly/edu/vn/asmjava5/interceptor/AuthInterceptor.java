package poly.edu.vn.asmjava5.interceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import poly.edu.vn.asmjava5.entity.Account;
import poly.edu.vn.asmjava5.service.SessionService;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    @Autowired
    SessionService session;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        Account user = session.get("user"); // Lấy user từ session

        String error = "";
        if (user == null) { // Chưa đăng nhập
            error = "Please login!";
        } else if (!user.isAdmin() && uri.startsWith("/admin/")) { // Không phải admin mà vào trang admin
            error = "Access denied!";
        }

        if (error.length() > 0) { // Có lỗi
            session.set("redirect-uri", uri); // Lưu lại trang đang truy cập
            response.sendRedirect("/auth/login/form?error=" + error);
            return false;
        }
        return true;
    }
}