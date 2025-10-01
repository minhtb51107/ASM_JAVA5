package poly.edu.vn.asmjava5.service;

import java.util.List;
import poly.edu.vn.asmjava5.entity.Product;

public interface ProductService {
    List<Product> findAll();
    Product findById(Integer id);
    List<Product> findByCategoryId(Integer cid);
    Product create(Product product);
    Product update(Product product);
    void delete(Integer id);
    List<Product> findByNameContaining(String name); // Thêm dòng này
}