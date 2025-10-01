package poly.edu.vn.asmjava5.controller.admin;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import poly.edu.vn.asmjava5.entity.Order;
import poly.edu.vn.asmjava5.repository.OrderRepository;

@Controller
@RequestMapping("/admin/orders")
public class OrderAdminController {

    @Autowired
    OrderRepository orderRepository;

    @GetMapping("")
    public String list(Model model, 
                       @RequestParam("p") Optional<Integer> p,
                       @RequestParam("keywords") Optional<String> keywords) {
        Pageable pageable = PageRequest.of(p.orElse(0), 5);
        String kwords = keywords.orElse("");
        Page<Order> page;

        if (kwords.isEmpty()) {
            page = orderRepository.findAll(pageable);
        } else {
            page = orderRepository.findByAccount_UsernameContainingIgnoreCase(kwords, pageable);
        }
        
        model.addAttribute("orderPage", page);
        model.addAttribute("keywords", kwords);
        model.addAttribute("content", "admin/order/_index.html");
        return "admin/layout/_main";
    }

    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable("id") Long id) {
        Optional<Order> order = orderRepository.findById(id);
        if (order.isPresent()) {
            model.addAttribute("order", order.get());
        }
        model.addAttribute("content", "admin/order/_detail.html");
        return "admin/layout/_main";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        orderRepository.deleteById(id);
        return "redirect:/admin/orders";
    }
    
    @PostMapping("/update-status")
    public String updateStatus(@RequestParam("orderId") Long orderId,
                               @RequestParam("status") String status) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            order.setStatus(status);
            orderRepository.save(order);
        }
        return "redirect:/admin/orders";
    }
}