package poly.edu.vn.asmjava5.controller.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import poly.edu.vn.asmjava5.dto.report.RevenueByCategory;
import poly.edu.vn.asmjava5.repository.OrderDetailRepository;

import poly.edu.vn.asmjava5.dto.report.VipCustomer;
import poly.edu.vn.asmjava5.repository.OrderRepository;
import org.springframework.data.domain.PageRequest; // Thêm import

@Controller
@RequestMapping("/admin/reports")
public class ReportAdminController {

    @Autowired
    OrderDetailRepository orderDetailRepository;
    
    @Autowired
    OrderRepository orderRepository;

    @GetMapping("")
    public String showReport(Model model) {
        // Tạm thời chuyển hướng đến báo cáo doanh thu
        return "redirect:/admin/reports/revenue-by-category";
    }

    @GetMapping("/revenue-by-category")
    public String revenueByCategory(Model model) {
        List<RevenueByCategory> reportData = orderDetailRepository.getRevenueByCategory();
        
        model.addAttribute("reportData", reportData);
        model.addAttribute("content", "admin/report/_revenue.html");
        return "admin/layout/_main";
    }
    
    @GetMapping("/vip-customers")
    public String vipCustomers(Model model) {
        // Lấy top 10
        List<VipCustomer> vipCustomers = orderRepository.findVipCustomers(PageRequest.of(0, 10));

        model.addAttribute("vipCustomers", vipCustomers);
        model.addAttribute("content", "admin/report/_vip.html");
        return "admin/layout/_main";
    }
}