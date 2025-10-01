package poly.edu.vn.asmjava5.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import poly.edu.vn.asmjava5.entity.Category;
import poly.edu.vn.asmjava5.entity.Product;
import poly.edu.vn.asmjava5.service.CategoryService;
import poly.edu.vn.asmjava5.service.ProductService;

@Controller
public class HomeController {

    @Autowired
    ProductService productService;

    @Autowired
    CategoryService categoryService;

    // Load danh mục lên tất cả các trang
    @ModelAttribute("categories")
    public List<Category> populateCategories() {
        return categoryService.findAll();
    }

    @RequestMapping("/home/index")
    public String index(Model model) {
        // Lấy danh sách sản phẩm mới
        List<Product> newProducts = productService.findTop10NewProducts();
        model.addAttribute("newProducts", newProducts);

        // Lấy danh sách sản phẩm bán chạy
        List<Product> bestSellers = productService.findTop10BestSellers();
        model.addAttribute("bestSellers", bestSellers);
        
        // (Tùy chọn) Lấy danh sách xem nhiều (chưa có logic, lấy tạm)
        // List<Product> mostViewed = productService.findAll(); // Cần logic riêng sau
        // model.addAttribute("mostViewed", mostViewed);

        model.addAttribute("content", "home/_index.html"); 
        return "layout/main";
    }
}