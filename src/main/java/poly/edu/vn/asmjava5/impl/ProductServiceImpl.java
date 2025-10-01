package poly.edu.vn.asmjava5.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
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
}