package poly.edu.vn.asmjava5.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/home")
public class AdminHomeController {

    @GetMapping("/index")
    public String index(Model model) {
        // Có thể thêm các logic để lấy dữ liệu thống kê nhanh ở đây sau
        
        model.addAttribute("content", "admin/home/_index.html");
        return "admin/layout/_main";
    }
}