package poly.edu.vn.asmjava5.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import poly.edu.vn.asmjava5.entity.Product;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    private Integer productId;
    private String name;
    private String image;
    private double price;
    private int quantity = 1;
}