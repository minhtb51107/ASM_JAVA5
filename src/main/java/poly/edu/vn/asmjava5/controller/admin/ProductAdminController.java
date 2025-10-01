package poly.edu.vn.asmjava5.controller.admin;

import java.io.File;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import poly.edu.vn.asmjava5.entity.Category;
import poly.edu.vn.asmjava5.entity.Product;
import poly.edu.vn.asmjava5.repository.CategoryRepository;
import poly.edu.vn.asmjava5.repository.ProductRepository;
import poly.edu.vn.asmjava5.service.UploadService;

@Controller
@RequestMapping("/admin/products")
public class ProductAdminController {

    @Autowired
    ProductRepository productRepository;

    @Autowired
    CategoryRepository categoryRepository;

    @Autowired
    UploadService uploadService;

    @ModelAttribute("categories") // Gửi danh sách categories cho form
    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }

    @GetMapping("")
    public String list(Model model, 
                       @RequestParam("p") Optional<Integer> p,
                       @RequestParam("keywords") Optional<String> keywords) {
        Pageable pageable = PageRequest.of(p.orElse(0), 5);
        Page<Product> page;
        String kwords = keywords.orElse("");

        if (kwords.isEmpty()) {
            page = productRepository.findAll(pageable);
        } else {
            page = productRepository.findByNameContainingIgnoreCase(kwords, pageable);
        }
        
        model.addAttribute("productForm", new Product());
        model.addAttribute("productPage", page);
        model.addAttribute("keywords", kwords); // Gửi lại keywords để hiển thị trên ô tìm kiếm
        model.addAttribute("content", "admin/product/_index.html");
        return "admin/layout/_main";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("productForm") Product product, 
                       @RequestParam("image_file") MultipartFile imageFile) {
        if (!imageFile.isEmpty()) {
            File savedFile = uploadService.save(imageFile, "images");
            product.setImage(savedFile.getName());
        }
        productRepository.save(product);
        return "redirect:/admin/products";
    }

    @GetMapping("/edit/{id}")
    public String edit(Model model, @PathVariable("id") Integer id,
                       @RequestParam("p") Optional<Integer> p,
                       @RequestParam("keywords") Optional<String> keywords) {
        Pageable pageable = PageRequest.of(p.orElse(0), 5);
        Page<Product> page;
        String kwords = keywords.orElse("");

        if (kwords.isEmpty()) {
            page = productRepository.findAll(pageable);
        } else {
            page = productRepository.findByNameContainingIgnoreCase(kwords, pageable);
        }

        Optional<Product> productToEdit = productRepository.findById(id);
        if (productToEdit.isPresent()) {
            model.addAttribute("productForm", productToEdit.get());
        } else {
            model.addAttribute("productForm", new Product());
        }
        
        model.addAttribute("productPage", page);
        model.addAttribute("keywords", kwords);
        model.addAttribute("content", "admin/product/_index.html");
        return "admin/layout/_main";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        productRepository.deleteById(id);
        return "redirect:/admin/products";
    }
}