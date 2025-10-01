package poly.edu.vn.asmjava5.service;

import java.util.List;
import poly.edu.vn.asmjava5.entity.OrderDetail;

public interface OrderDetailService {
    List<OrderDetail> create(List<OrderDetail> orderDetails);
}