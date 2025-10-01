package poly.edu.vn.asmjava5.repository;

import org.springframework.data.jpa.repository.JpaRepository; // Thay đổi import
import poly.edu.vn.asmjava5.entity.Category;

// Kế thừa từ JpaRepository sẽ có đầy đủ tất cả các chức năng bạn cần
public interface CategoryRepository extends JpaRepository<Category, Integer> {
}