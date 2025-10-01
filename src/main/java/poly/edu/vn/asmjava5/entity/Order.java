package poly.edu.vn.asmjava5.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@SuppressWarnings("serial")
@Data
@Entity 
@Table(name = "orders")
public class Order implements Serializable{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String address;
	
	@Temporal(TemporalType.DATE)
	@Column(name = "create_date")
	private Date createDate = new Date();
	
	@ManyToOne
	@JoinColumn(name = "username")
	private Account account;
	
	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
	private List<OrderDetail> orderDetails;
	
	private String status = "Đang xử lý"; // Gán giá trị mặc định
	
	@Transient // Đánh dấu để JPA không tạo cột này trong CSDL
    public double getTotalAmount() {
        if (orderDetails == null) {
            return 0;
        }
        return orderDetails.stream()
            .mapToDouble(detail -> detail.getPrice() * detail.getQuantity())
            .sum();
    }
}