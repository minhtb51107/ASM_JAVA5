package poly.edu.vn.asmjava5.dto.report;

import java.io.Serializable;
import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import poly.edu.vn.asmjava5.entity.Account;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VipCustomer implements Serializable {
    private Account customer;
    private Double totalAmount;
    private Date firstPurchaseDate;
    private Date lastPurchaseDate;
}