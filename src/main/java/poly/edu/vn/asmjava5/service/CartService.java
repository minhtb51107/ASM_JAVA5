package poly.edu.vn.asmjava5.service;

import java.util.Collection;
import poly.edu.vn.asmjava5.dto.CartItem;

public interface CartService {
    void add(Integer id);
    void remove(Integer id);
    CartItem update(Integer id, int qty);
    void clear();
    Collection<CartItem> getItems();
    int getCount();
    double getAmount();
}