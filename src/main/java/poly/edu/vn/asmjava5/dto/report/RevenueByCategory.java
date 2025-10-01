package poly.edu.vn.asmjava5.dto.report;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import poly.edu.vn.asmjava5.entity.Category;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RevenueByCategory implements Serializable {
    private Category category;
    private Double totalRevenue;
    private Long totalCount;
    private Double maxPrice;
    private Double minPrice;
    private Double avgPrice;
}