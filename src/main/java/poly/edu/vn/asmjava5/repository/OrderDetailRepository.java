package poly.edu.vn.asmjava5.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import poly.edu.vn.asmjava5.dto.report.RevenueByCategory;
import poly.edu.vn.asmjava5.entity.OrderDetail;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {

    @Query("SELECT new poly.edu.vn.asmjava5.dto.report.RevenueByCategory(" +
           "   d.product.category, " +
           "   SUM(d.price * d.quantity), " +
           "   COUNT(d), " +
           "   MAX(d.price), " +
           "   MIN(d.price), " +
           "   AVG(d.price)" +
           ") " +
           "FROM OrderDetail d " +
           "GROUP BY d.product.category")
    List<RevenueByCategory> getRevenueByCategory();
}