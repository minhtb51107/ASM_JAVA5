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
        List<Product> products = productService.findAll();
        model.addAttribute("products", products);
        
        // Truyền tên fragment của trang con vào
        model.addAttribute("content", "home/_index.html"); 
        return "layout/main";
    }

    // Các hàm xử lý khác như about, contact...
    @RequestMapping("/home/about")
    public String about(Model model) {
        model.addAttribute("view", "/WEB-INF/views/home/about.jsp"); 
        return "layout/main";
    }
}