package poly.edu.vn.asmjava5.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.MessagingException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import net.bytebuddy.utility.RandomString;
import poly.edu.vn.asmjava5.entity.Account;
import poly.edu.vn.asmjava5.repository.AccountRepository;
import poly.edu.vn.asmjava5.service.AccountService;
import poly.edu.vn.asmjava5.service.MailService;
import poly.edu.vn.asmjava5.service.SessionService;

@Controller
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    AccountService accountService;

    @Autowired
    SessionService session;
    
    @Autowired
    private PasswordEncoder passwordEncoder; // Inject PasswordEncoder
    
    @Autowired
    private AccountRepository accountRepository;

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
            if (user != null && passwordEncoder.matches(password, user.getPassword())) {
                // KIỂM TRA TÀI KHOẢN ĐÃ KÍCH HOẠT CHƯA
                if (!user.getEnabled()) {
                    model.addAttribute("message", "Tài khoản của bạn chưa được kích hoạt. Vui lòng kiểm tra email!");
                } else {
                    session.set("user", user);
                    String redirectUri = session.get("redirect-uri");
                    if (redirectUri != null && !redirectUri.isEmpty()) {
                        session.remove("redirect-uri");
                        return "redirect:" + redirectUri;
                    }
                    return "redirect:/home/index";
                }
            } else {
                model.addAttribute("message", "Tên đăng nhập hoặc mật khẩu không đúng!");
            }
        } catch (Exception e) {
            model.addAttribute("message", "Đã xảy ra lỗi, vui lòng thử lại!");
        }
        model.addAttribute("content", "auth/_login.html");
        return "layout/main";
    }
    
    @GetMapping("/signup/form")
    public String signupForm(Model model, @ModelAttribute("account") Account account) {
        model.addAttribute("content", "auth/_signup.html");
        return "layout/main";
    }
    
    @PostMapping("/signup")
    public String signup(Model model, @ModelAttribute("account") Account account, HttpServletRequest request) throws jakarta.mail.MessagingException {
        if (accountService.findById(account.getUsername()) != null) {
            model.addAttribute("message", "Tên đăng nhập đã tồn tại!");
        } else {
            try {
                String token = RandomString.make(64);
                account.setPassword(passwordEncoder.encode(account.getPassword()));
                account.setAdmin(false);
                account.setEnabled(false); // Mặc định là chưa kích hoạt
                account.setActivationToken(token);
                accountService.create(account);

                // Gửi email kích hoạt
                String siteURL = request.getRequestURL().toString().replace(request.getServletPath(), "");
                String activationLink = siteURL + "/auth/activate?token=" + token;
                
                String subject = "Vui lòng kích hoạt tài khoản của bạn";
                String body = "<h4>Chào " + account.getFullname() + ",</h4>"
                          + "<p>Cảm ơn bạn đã đăng ký. Vui lòng nhấn vào link bên dưới để kích hoạt tài khoản của bạn:</p>"
                          + "<h3><a href=\"" + activationLink + "\">KÍCH HOẠT</a></h3>"
                          + "<p>Trân trọng,</p>";
                mailService.send(account.getEmail(), subject, body);

                model.addAttribute("message", "Đăng ký thành công! Vui lòng kiểm tra email để kích hoạt tài khoản.");
            } catch (MessagingException e) {
                model.addAttribute("message", "Lỗi gửi email. Vui lòng thử lại sau.");
            }
        }
        model.addAttribute("content", "auth/_signup.html");
        return "layout/main";
    }

    // PHƯƠNG THỨC MỚI ĐỂ XỬ LÝ KÍCH HOẠT
    @GetMapping("/activate")
    public String activateAccount(Model model, @RequestParam("token") String token) {
        Optional<Account> accountOpt = accountRepository.findByActivationToken(token);
        if (accountOpt.isPresent()) {
            Account account = accountOpt.get();
            account.setEnabled(true);
            account.setActivationToken(null); // Xóa token sau khi kích hoạt
            accountService.update(account);
            model.addAttribute("message", "Tài khoản của bạn đã được kích hoạt thành công! Vui lòng đăng nhập.");
        } else {
            model.addAttribute("message", "Token kích hoạt không hợp lệ!");
        }
        model.addAttribute("content", "auth/_login.html");
        return "layout/main";
    }
    
    @Autowired
    MailService mailService;

    @GetMapping("/forgot-password/form")
    public String forgotPasswordForm(Model model) {
        model.addAttribute("content", "auth/_forgot-password.html");
        return "layout/main";
    }

    @PostMapping("/forgot-password")
    public String forgotPassword(Model model, @RequestParam("email") String email) throws jakarta.mail.MessagingException {
        Optional<Account> accountOpt = accountRepository.findByEmail(email);

        if (accountOpt.isEmpty()) {
            model.addAttribute("message", "Email không tồn tại!");
        } else {
            Account account = accountOpt.get();
            String newPassword = RandomString.make(8); // Tạo chuỗi 8 ký tự ngẫu nhiên

            try {
                // Cập nhật mật khẩu mới đã mã hóa
                account.setPassword(passwordEncoder.encode(newPassword));
                accountService.update(account);

                // Gửi email
                String subject = "Cấp lại mật khẩu của bạn";
                String body = "<h4>Chào " + account.getFullname() + ",</h4>"
                          + "<p>Mật khẩu mới của bạn là: <b>" + newPassword + "</b></p>"
                          + "<p>Vui lòng đăng nhập và đổi lại mật khẩu để đảm bảo an toàn.</p>";
                mailService.send(email, subject, body);

                model.addAttribute("message", "Mật khẩu mới đã được gửi đến email của bạn!");
            } catch (MessagingException e) {
                 model.addAttribute("message", "Lỗi gửi email. Vui lòng thử lại sau.");
            }
        }

        model.addAttribute("content", "auth/_forgot-password.html");
        return "layout/main";
    }

    @GetMapping("/logout")
    public String logout(HttpSession httpSession) { // Yêu cầu HttpSession
        session.remove("user"); // Xóa user khỏi service session của bạn (nếu cần)
        httpSession.invalidate(); // Hủy toàn bộ session
        return "redirect:/home/index";
    }
}