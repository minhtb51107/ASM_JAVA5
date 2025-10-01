package poly.edu.vn.asmjava5.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import poly.edu.vn.asmjava5.entity.Category;
import poly.edu.vn.asmjava5.entity.Product;
import poly.edu.vn.asmjava5.service.CategoryService;
import poly.edu.vn.asmjava5.service.ProductService;

@Controller
public class ProductController {

    @Autowired
    ProductService productService;

    @Autowired
    CategoryService categoryService;

    // Load danh mục lên tất cả các trang
    @ModelAttribute("categories")
    public List<Category> populateCategories() {
        return categoryService.findAll();
    }

    // 1. Hiển thị sản phẩm theo loại
    @RequestMapping("/product/list-by-category/{cid}")
    public String listByCategory(Model model, @PathVariable("cid") Integer categoryId) {
        // Lấy danh sách sản phẩm theo categoryId
        List<Product> products = productService.findByCategoryId(categoryId);
        model.addAttribute("products", products);
        
        // Lấy thông tin category để hiển thị tên
        Category category = categoryService.findById(categoryId);
        model.addAttribute("category", category);

        model.addAttribute("content", "product/_list.html");
        return "layout/main";
    }

    // 2. Hiển thị chi tiết sản phẩm
    @RequestMapping("/product/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id) {
        Product product = productService.findById(id);
        model.addAttribute("product", product);

        model.addAttribute("content", "product/_detail.html");
        return "layout/main";
    }
}