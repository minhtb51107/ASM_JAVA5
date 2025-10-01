package poly.edu.vn.asmjava5.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import poly.edu.vn.asmjava5.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductRepository extends JpaRepository<Product, Integer>{
    // Ví dụ về một phương thức truy vấn tùy chỉnh
    List<Product> findByCategoryId(Integer categoryId);
 // Thêm phương thức tìm kiếm sản phẩm theo tên (không phân biệt hoa thường)
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
    
    List<Product> findByNameContainingIgnoreCase(String name);
}