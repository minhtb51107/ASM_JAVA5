package poly.edu.vn.asmjava5.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import poly.edu.vn.asmjava5.entity.Account;

public interface AccountRepository extends JpaRepository<Account, String> {
    // Thêm phương thức tìm kiếm theo username
    Page<Account> findByUsernameContainingIgnoreCase(String username, Pageable pageable);
    
    Optional<Account> findByEmail(String email); // Thêm hàm này
    
    Optional<Account> findByActivationToken(String token);
}