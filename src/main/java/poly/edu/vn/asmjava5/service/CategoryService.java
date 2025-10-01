package poly.edu.vn.asmjava5.service;

import java.util.List;
import poly.edu.vn.asmjava5.entity.Category;

public interface CategoryService {
    List<Category> findAll();
    Category findById(Integer id);
    Category create(Category category);
    Category update(Category category);
    void delete(Integer id);
}