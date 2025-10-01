package poly.edu.vn.asmjava5.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poly.edu.vn.asmjava5.entity.OrderDetail;
import poly.edu.vn.asmjava5.repository.OrderDetailRepository;
import poly.edu.vn.asmjava5.service.OrderDetailService;

@Service
public class OrderDetailServiceImpl implements OrderDetailService {
    @Autowired
    OrderDetailRepository orderDetailRepository;

    @Override
    public List<OrderDetail> create(List<OrderDetail> orderDetails) {
        return orderDetailRepository.saveAll(orderDetails);
    }
}