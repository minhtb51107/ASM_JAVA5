package poly.edu.vn.asmjava5.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import poly.edu.vn.asmjava5.entity.Account;
import poly.edu.vn.asmjava5.service.AccountService;
import poly.edu.vn.asmjava5.service.SessionService;

@Controller
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    AccountService accountService;

    @Autowired
    SessionService session;

    @GetMapping("/login/form")
    public String loginForm(Model model) {
        model.addAttribute("content", "auth/_login.html");
        return "layout/main";
    }

    @PostMapping("/login")
    public String login(Model model, 
                        @RequestParam("username") String username, 
                        @RequestParam("password") String password) {
        try {
            Account user = accountService.findById(username);
            if (user != null && user.getPassword().equals(password)) {
                session.set("user", user); // Lưu user vào session
                
                // Kiểm tra xem có URI nào được lưu trước đó không
                String redirectUri = session.get("redirect-uri");
                if (redirectUri != null && !redirectUri.isEmpty()) {
                    session.remove("redirect-uri"); // Xóa URI sau khi dùng
                    return "redirect:" + redirectUri;
                }
                
                return "redirect:/home/index"; // Đăng nhập thành công, về trang chủ
            } else {
                model.addAttribute("message", "Tên đăng nhập hoặc mật khẩu không đúng!");
            }
        } catch (Exception e) {
            model.addAttribute("message", "Đã xảy ra lỗi, vui lòng thử lại!");
        }
        
        model.addAttribute("content", "auth/_login.html");
        return "layout/main"; // Đăng nhập thất bại, ở lại trang login
    }
    
    @GetMapping("/signup/form")
    public String signupForm(Model model, @ModelAttribute("account") Account account) {
        model.addAttribute("content", "auth/_signup.html");
        return "layout/main";
    }

    @PostMapping("/signup")
    public String signup(Model model, @ModelAttribute("account") Account account) {
        if (accountService.findById(account.getUsername()) != null) {
            model.addAttribute("message", "Tên đăng nhập đã tồn tại!");
        } else {
            account.setAdmin(false); // Mặc định là user thường
            accountService.create(account);
            model.addAttribute("message", "Đăng ký thành công! Vui lòng đăng nhập.");
        }
        model.addAttribute("content", "auth/_signup.html");
        return "layout/main";
    }

    @GetMapping("/logout")
    public String logout() {
        session.remove("user");
        return "redirect:/home/index";
    }
}