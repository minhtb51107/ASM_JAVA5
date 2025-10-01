package poly.edu.vn.asmjava5.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import poly.edu.vn.asmjava5.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductRepository extends JpaRepository<Product, Integer>{
    // Ví dụ về một phương thức truy vấn tùy chỉnh
    List<Product> findByCategoryId(Integer categoryId);
 // Thêm phương thức tìm kiếm sản phẩm theo tên (không phân biệt hoa thường)
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
    
    List<Product> findByNameContainingIgnoreCase(String name);
    
    @Query("SELECT DISTINCT d.product FROM OrderDetail d WHERE d.order.account.username = ?1")
    List<Product> findPurchasedProductsByUsername(String username);
    
 // Lấy danh sách sản phẩm mới nhất
    List<Product> findTop10ByOrderByCreateDateDesc();

    // Lấy danh sách ID sản phẩm bán chạy nhất
    @Query("SELECT d.product.id FROM OrderDetail d GROUP BY d.product.id ORDER BY SUM(d.quantity) DESC")
    List<Integer> findTop10BestSellerProductIds(Pageable pageable);
    
 // --- THÊM PHƯƠNG THỨC NÀY ---
    // Tìm sản phẩm theo khoảng giá
    Page<Product> findByPriceBetween(double minPrice, double maxPrice, Pageable pageable);
}