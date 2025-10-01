package poly.edu.vn.asmjava5.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poly.edu.vn.asmjava5.entity.Order;
import poly.edu.vn.asmjava5.entity.OrderDetail;
import poly.edu.vn.asmjava5.repository.OrderDetailRepository;
import poly.edu.vn.asmjava5.repository.OrderRepository;
import poly.edu.vn.asmjava5.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    OrderRepository orderRepository;

    @Override
    public Order create(Order order) {
        return orderRepository.save(order);
    }

    @Override
    public Order findById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    @Override
    public List<Order> findByUsername(String username) {
        return orderRepository.findByAccount_Username(username);
    }
}