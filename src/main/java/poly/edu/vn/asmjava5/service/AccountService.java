// Trong file service/AccountService.java
package poly.edu.vn.asmjava5.service;

import java.util.List;
import poly.edu.vn.asmjava5.entity.Account;

public interface AccountService {
    Account findById(String username);
    List<Account> findAll();
    List<Account> getAdministrators();

    // --- Thêm các phương thức sau ---
    Account create(Account account);
    Account update(Account account);
}