package poly.edu.vn.asmjava5.impl;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
import poly.edu.vn.asmjava5.dto.CartItem;
import poly.edu.vn.asmjava5.entity.Product;
import poly.edu.vn.asmjava5.service.CartService;
import poly.edu.vn.asmjava5.service.ProductService;

@SessionScope // Đánh dấu là session-scoped bean
@Service
public class CartServiceImpl implements CartService {
    
    @Autowired
    ProductService productService;

    // Sử dụng Map để lưu trữ các mặt hàng, với key là productId
    private Map<Integer, CartItem> items = new HashMap<>();

    @Override
    public void add(Integer id) {
        CartItem item = items.get(id);
        if (item == null) { // Nếu chưa có sản phẩm trong giỏ
            Product p = productService.findById(id);
            item = new CartItem(p.getId(), p.getName(), p.getImage(), p.getPrice(), 1);
            items.put(id, item);
        } else { // Nếu đã có, tăng số lượng
            item.setQuantity(item.getQuantity() + 1);
        }
    }

    @Override
    public void remove(Integer id) {
        items.remove(id);
    }

    @Override
    public CartItem update(Integer id, int qty) {
        CartItem item = items.get(id);
        if (item != null) {
            item.setQuantity(qty);
        }
        return item;
    }

    @Override
    public void clear() {
        items.clear();
    }

    @Override
    public Collection<CartItem> getItems() {
        return items.values();
    }

    @Override
    public int getCount() {
        return items.values().stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    @Override
    public double getAmount() {
        return items.values().stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
    }
}