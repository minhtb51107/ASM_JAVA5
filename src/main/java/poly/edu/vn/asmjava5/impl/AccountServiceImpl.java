package poly.edu.vn.asmjava5.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import poly.edu.vn.asmjava5.entity.Account;
import poly.edu.vn.asmjava5.repository.AccountRepository;
import poly.edu.vn.asmjava5.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    AccountRepository accountRepository;

    @Override
    public Account findById(String username) {
        return accountRepository.findById(username).orElse(null);
    }

    @Override
    public List<Account> findAll() {
        return accountRepository.findAll();
    }

    @Override
    public List<Account> getAdministrators() {
        // Trong thực tế, bạn có thể thêm một phương thức tùy chỉnh trong Repository
        // để truy vấn hiệu quả hơn.
        // Ví dụ: return accountRepository.findByIsAdmin(true);
        return accountRepository.findAll().stream()
                .filter(Account::isAdmin)
                .toList();
    }
    
 // --- Thêm triển khai cho các phương thức mới ---
    @Override
    public Account create(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public Account update(Account account) {
        return accountRepository.save(account);
    }
}