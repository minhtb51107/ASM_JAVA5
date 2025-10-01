package poly.edu.vn.asmjava5.controller.admin;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import poly.edu.vn.asmjava5.entity.Category;
import poly.edu.vn.asmjava5.repository.CategoryRepository;

@Controller
@RequestMapping("/admin/categories")
public class CategoryAdminController {

    @Autowired
    CategoryRepository categoryRepository;

    @GetMapping("")
    public String list(Model model, @RequestParam("p") Optional<Integer> p) {
        Pageable pageable = PageRequest.of(p.orElse(0), 5); // 5 items per page
        Page<Category> page = categoryRepository.findAll(pageable);

        Category categoryForm = new Category(); // Dùng cho form

        model.addAttribute("categoryForm", categoryForm);
        model.addAttribute("categoryPage", page);
        model.addAttribute("content", "admin/category/_index.html");
        return "admin/layout/_main";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("categoryForm") Category category) {
        categoryRepository.save(category);
        return "redirect:/admin/categories";
    }

    @GetMapping("/edit/{id}")
    public String edit(Model model, @PathVariable("id") Integer id, @RequestParam("p") Optional<Integer> p) {
        Pageable pageable = PageRequest.of(p.orElse(0), 5);
        Page<Category> page = categoryRepository.findAll(pageable);

        Optional<Category> categoryToEdit = categoryRepository.findById(id);
        if (categoryToEdit.isPresent()) {
            model.addAttribute("categoryForm", categoryToEdit.get());
        } else {
             model.addAttribute("categoryForm", new Category()); // Không tìm thấy thì trả về form rỗng
        }

        model.addAttribute("categoryPage", page);
        model.addAttribute("content", "admin/category/_index.html");
        return "admin/layout/_main";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        categoryRepository.deleteById(id);
        return "redirect:/admin/categories";
    }
}