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
@RequestMapping("/account")
public class AccountController {

    @Autowired
    AccountService accountService;

    @Autowired
    SessionService session;

    // --- EDIT PROFILE ---
    @GetMapping("/edit-profile")
    public String editProfileForm(Model model) {
        Account currentUser = session.get("user");
        model.addAttribute("account", currentUser);
        model.addAttribute("content", "account/_edit-profile.html");
        return "layout/main";
    }

    @PostMapping("/edit-profile")
    public String editProfile(Model model, @ModelAttribute("account") Account account) {
        accountService.update(account);
        session.set("user", account); // Cập nhật lại session
        model.addAttribute("message", "Cập nhật thành công!");
        model.addAttribute("content", "account/_edit-profile.html");
        return "layout/main";
    }

    // --- CHANGE PASSWORD ---
    @GetMapping("/change-password")
    public String changePasswordForm(Model model) {
        model.addAttribute("content", "account/_change-password.html");
        return "layout/main";
    }

    @PostMapping("/change-password")
    public String changePassword(Model model, 
                                 @RequestParam("oldPassword") String oldPass,
                                 @RequestParam("newPassword") String newPass,
                                 @RequestParam("confirmPassword") String confirmPass) {
        Account currentUser = session.get("user");
        if (!currentUser.getPassword().equals(oldPass)) {
            model.addAttribute("message", "Mật khẩu cũ không đúng!");
        } else if (!newPass.equals(confirmPass)) {
            model.addAttribute("message", "Mật khẩu xác nhận không khớp!");
        } else {
            currentUser.setPassword(newPass);
            accountService.update(currentUser);
            model.addAttribute("message", "Đổi mật khẩu thành công!");
        }
        model.addAttribute("content", "account/_change-password.html");
        return "layout/main";
    }
}