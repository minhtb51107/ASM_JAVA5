package poly.edu.vn.asmjava5.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import poly.edu.vn.asmjava5.entity.Product;
import poly.edu.vn.asmjava5.repository.ProductRepository;
import poly.edu.vn.asmjava5.service.ProductService;



@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepository pdao;

    @Override
    public List<Product> findAll() {
        return pdao.findAll();
    }

    @Override
    public Product findById(Integer id) {
        return pdao.findById(id).get();
    }

    @Override
    public List<Product> findByCategoryId(Integer cid) {
        return pdao.findByCategoryId(cid);
    }

    @Override
    public Product create(Product product) {
        return pdao.save(product);
    }

    @Override
    public Product update(Product product) {
        return pdao.save(product);
    }

    @Override
    public void delete(Integer id) {
        pdao.deleteById(id);
    }
    
    @Override
    public List<Product> findByNameContaining(String name) {
        return pdao.findByNameContainingIgnoreCase(name);
    }
    
    @Override
    public List<Product> findTop10NewProducts() {
        return pdao.findTop10ByOrderByCreateDateDesc();
    }

    @Override
    public List<Product> findTop10BestSellers() {
        // Lấy danh sách ID của 10 sản phẩm bán chạy nhất
        List<Integer> topIds = pdao.findTop10BestSellerProductIds(PageRequest.of(0, 10));
        // Lấy thông tin chi tiết của các sản phẩm đó
        return pdao.findAllById(topIds);
    }

    @Override
    public List<Product> findPurchasedProductsByUsername(String username) {
        return pdao.findPurchasedProductsByUsername(username);
    }
	
	@Override
    public Page<Product> findByPriceBetween(double minPrice, double maxPrice, Pageable pageable) {
        return pdao.findByPriceBetween(minPrice, maxPrice, pageable);
    }
	
	@Override
    public Page<Product> findAll(Pageable pageable) {
        return pdao.findAll(pageable);
    }

    @Override
    public Page<Product> findByNamePage(String name, Pageable pageable) {
        return pdao.findByNameContainingIgnoreCase(name, pageable);
    }
}