package poly.edu.vn.asmjava5.service;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import poly.edu.vn.asmjava5.entity.Order;

//Trong file service/OrderService.java
public interface OrderService {
 // Thay thế phương thức cũ bằng phương thức này
 Order create(Order order); 
 Order findById(Long id);
 List<Order> findByUsername(String username);
}