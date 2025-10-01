package poly.edu.vn.asmjava5.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import poly.edu.vn.asmjava5.entity.Order;
import poly.edu.vn.asmjava5.dto.report.VipCustomer; // Thêm import

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByAccount_Username(String username);

    // Thêm phương thức tìm kiếm có phân trang
    Page<Order> findByAccount_UsernameContainingIgnoreCase(String username, Pageable pageable);
    
    @Query("SELECT new poly.edu.vn.asmjava5.dto.report.VipCustomer(" +
            "   o.account, " +
            "   SUM(d.price * d.quantity), " +
            "   MIN(o.createDate), " +
            "   MAX(o.createDate)" +
            ") " +
            "FROM Order o JOIN o.orderDetails d " +
            "GROUP BY o.account " +
            "ORDER BY SUM(d.price * d.quantity) DESC")
     List<VipCustomer> findVipCustomers(Pageable pageable);
}