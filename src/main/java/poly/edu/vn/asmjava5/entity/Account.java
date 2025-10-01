package poly.edu.vn.asmjava5.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@SuppressWarnings("serial")
@Data
@Entity 
@Table(name = "accounts")
public class Account implements Serializable{
	@Id
	private String username;
	private String password;
	private String fullname;
	private String email;
	private String photo;
	
	@Column(name = "is_admin")
	private boolean isAdmin = false;
	
	@OneToMany(mappedBy = "account")
	private List<Order> orders;
}