// Trong file service/ProductService.java
package poly.edu.vn.asmjava5.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import poly.edu.vn.asmjava5.entity.Product;

public interface ProductService {
    List<Product> findAll();
    Product findById(Integer id);
    List<Product> findByCategoryId(Integer cid);
    Product create(Product product);
    Product update(Product product);
    void delete(Integer id);
    List<Product> findByNameContaining(String name);
    List<Product> findPurchasedProductsByUsername(String username);
    List<Product> findTop10NewProducts();
    List<Product> findTop10BestSellers();
    Page<Product> findByPriceBetween(double minPrice, double maxPrice, Pageable pageable);

    // --- THÊM 2 PHƯƠNG THỨC SAU ---
    Page<Product> findAll(Pageable pageable);
    Page<Product> findByNamePage(String name, Pageable pageable);
}