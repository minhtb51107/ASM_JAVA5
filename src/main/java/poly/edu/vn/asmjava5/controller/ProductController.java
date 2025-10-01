package poly.edu.vn.asmjava5.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import poly.edu.vn.asmjava5.entity.Category;
import poly.edu.vn.asmjava5.entity.Product;
import poly.edu.vn.asmjava5.service.CategoryService;
import poly.edu.vn.asmjava5.service.ProductService;

import org.springframework.data.domain.PageImpl;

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

    // PHƯƠNG THỨC MỚI: XỬ LÝ TẤT CẢ CÁC TRƯỜNG HỢP LỌC SẢN PHẨM
    @RequestMapping("/product/shop")
    public String shop(Model model, 
                       @RequestParam("cid") Optional<Integer> cid,
                       @RequestParam("keywords") Optional<String> keywords,
                       @RequestParam("min_price") Optional<Double> minPrice,
                       @RequestParam("max_price") Optional<Double> maxPrice,
                       @RequestParam("p") Optional<Integer> p) {

        Pageable pageable = PageRequest.of(p.orElse(0), 9); // Hiển thị 9 sản phẩm/trang
        Page<Product> page;

        // Logic lọc phức tạp
        if (cid.isPresent()) {
            // Lọc theo danh mục
            List<Product> list = productService.findByCategoryId(cid.get());
            // Chuyển List thành Page để đồng nhất dữ liệu
            Page<Product> pageFromList = new PageImpl<>(list, pageable, list.size());
            model.addAttribute("page", pageFromList);

            Category category = categoryService.findById(cid.get());
            model.addAttribute("pageTitle", "Danh mục: " + category.getName());
        } else if (keywords.isPresent()) {
            // Lọc theo từ khóa
             page = productService.findByNamePage(keywords.get(), pageable);
             model.addAttribute("page", page);
             model.addAttribute("pageTitle", "Kết quả tìm kiếm cho: '" + keywords.get() + "'");
        } else if (minPrice.isPresent() && maxPrice.isPresent()) {
            // Lọc theo khoảng giá
            page = productService.findByPriceBetween(minPrice.get(), maxPrice.get(), pageable);
             model.addAttribute("page", page);
             model.addAttribute("pageTitle", "Sản phẩm có giá từ " + minPrice.get() + " đến " + maxPrice.get());
        } else {
            // Mặc định, hiển thị tất cả sản phẩm
            page = productService.findAll(pageable);
            model.addAttribute("page", page);
            model.addAttribute("pageTitle", "Tất cả sản phẩm");
        }
        
        model.addAttribute("content", "product/_shop.html");
        return "layout/main";
    }

    // Các phương thức cũ sẽ được chuyển hướng về /product/shop
    @RequestMapping("/product/list-by-category/{cid}")
    public String listByCategory(@PathVariable("cid") Integer categoryId) {
        return "redirect:/product/shop?cid=" + categoryId;
    }

    @GetMapping("/product/search")
    public String searchProducts(@RequestParam("keywords") String keywords) {
        return "redirect:/product/shop?keywords=" + keywords;
    }

    // Phương thức detail giữ nguyên
    @RequestMapping("/product/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id) {
        Product product = productService.findById(id);
        model.addAttribute("product", product);
        
        List<Product> relatedProducts = productService.findByCategoryId(product.getCategory().getId());
        model.addAttribute("relatedProducts", relatedProducts);
        
        model.addAttribute("content", "product/_detail.html");
        return "layout/main";
    }
}