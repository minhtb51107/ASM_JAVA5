package poly.edu.vn.asmjava5.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import poly.edu.vn.asmjava5.dto.CartItem;
import poly.edu.vn.asmjava5.entity.Account;
import poly.edu.vn.asmjava5.entity.Order;
import poly.edu.vn.asmjava5.entity.OrderDetail;
import poly.edu.vn.asmjava5.entity.Product;
import poly.edu.vn.asmjava5.service.CartService;
import poly.edu.vn.asmjava5.service.OrderDetailService;
import poly.edu.vn.asmjava5.service.OrderService;
import poly.edu.vn.asmjava5.service.ProductService;
import poly.edu.vn.asmjava5.service.SessionService;

@Controller
@RequestMapping("/order")
public class OrderController {
    
    @Autowired
    SessionService session;
    
    @Autowired
    CartService cartService;
    
    @Autowired
    OrderService orderService;
    
    @Autowired
    OrderDetailService orderDetailService;

    @Autowired
    ProductService productService; // Cần để lấy đối tượng Product

    @GetMapping("/checkout")
    public String checkout(Model model) {
        model.addAttribute("cartItems", cartService.getItems());
        model.addAttribute("totalAmount", cartService.getAmount());
        model.addAttribute("content", "order/_checkout.html");
        return "layout/main";
    }

    @PostMapping("/purchase")
    public String purchase(Model model, @RequestParam("address") String address) {
    	
    	for (CartItem item : cartService.getItems()) {
            Product product = productService.findById(item.getProductId());
            if (product.getQuantity() < item.getQuantity()) {
                model.addAttribute("message", "Sản phẩm '" + product.getName() + "' không đủ số lượng tồn kho!");
                model.addAttribute("cartItems", cartService.getItems());
                model.addAttribute("totalAmount", cartService.getAmount());
                model.addAttribute("content", "order/_checkout.html");
                return "layout/main"; // Trả về trang checkout với thông báo lỗi
            }
        }
    	
        Account currentUser = session.get("user");
        
        // 1. Tạo đối tượng Order
        Order order = new Order();
        order.setAccount(currentUser);
        order.setAddress(address);
        order.setCreateDate(new Date());

        // 2. Tạo danh sách OrderDetail
        List<OrderDetail> details = new ArrayList<>();
        for (CartItem item : cartService.getItems()) {
            OrderDetail detail = new OrderDetail();
            Product product = productService.findById(item.getProductId());
            detail.setOrder(order);
            detail.setProduct(product);
            detail.setPrice(item.getPrice());
            detail.setQuantity(item.getQuantity());
            details.add(detail);
        }
        order.setOrderDetails(details); // Gán danh sách chi tiết vào đơn hàng

        // 3. Lưu Order và OrderDetail
        orderService.create(order); // JPA sẽ tự động lưu các OrderDetail nhờ quan hệ Cascade
        
        cartService.clear(); // Xóa giỏ hàng
        
        return "redirect:/order/list";
    }

    @GetMapping("/list")
    public String orderList(Model model) {
        Account currentUser = session.get("user");
        List<Order> orders = orderService.findByUsername(currentUser.getUsername());
        model.addAttribute("orders", orders);
        model.addAttribute("content", "order/_list.html");
        return "layout/main";
    }

    @GetMapping("/detail/{id}")
    public String orderDetail(Model model, @PathVariable("id") Long id) {
        Order order = orderService.findById(id);
        model.addAttribute("order", order);
        model.addAttribute("content", "order/_detail.html");
        return "layout/main";
    }
    
 // --- THÊM TOÀN BỘ PHƯƠNG THỨC NÀY VÀO TRONG ORDERCONTROLLER ---
    @GetMapping("/my-products")
    public String myProducts(Model model) {
        Account currentUser = session.get("user");
        List<Product> products = productService.findPurchasedProductsByUsername(currentUser.getUsername());

        model.addAttribute("products", products); // Đảm bảo biến "products" luôn được đặt vào model
        model.addAttribute("content", "order/_my-products.html");
        return "layout/main";
    }
}