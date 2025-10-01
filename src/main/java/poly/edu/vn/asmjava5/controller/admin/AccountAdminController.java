package poly.edu.vn.asmjava5.controller.admin;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import poly.edu.vn.asmjava5.entity.Account;
import poly.edu.vn.asmjava5.repository.AccountRepository;

@Controller
@RequestMapping("/admin/accounts")
public class AccountAdminController {

    @Autowired
    AccountRepository accountRepository;

    @GetMapping("")
    public String list(Model model, 
                       @RequestParam("p") Optional<Integer> p,
                       @RequestParam("keywords") Optional<String> keywords) {
        Pageable pageable = PageRequest.of(p.orElse(0), 5);
        String kwords = keywords.orElse("");
        Page<Account> page;

        if (kwords.isEmpty()) {
            page = accountRepository.findAll(pageable);
        } else {
            page = accountRepository.findByUsernameContainingIgnoreCase(kwords, pageable);
        }
        
        model.addAttribute("accountForm", new Account());
        model.addAttribute("accountPage", page);
        model.addAttribute("keywords", kwords);
        model.addAttribute("content", "admin/account/_index.html");
        return "admin/layout/_main";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("accountForm") Account account) {
        accountRepository.save(account);
        return "redirect:/admin/accounts";
    }
    
    @GetMapping("/edit/{username}")
    public String edit(Model model, @PathVariable("username") String username,
                       @RequestParam("p") Optional<Integer> p,
                       @RequestParam("keywords") Optional<String> keywords) {
        Pageable pageable = PageRequest.of(p.orElse(0), 5);
        String kwords = keywords.orElse("");
        Page<Account> page;

        if (kwords.isEmpty()) {
            page = accountRepository.findAll(pageable);
        } else {
            page = accountRepository.findByUsernameContainingIgnoreCase(kwords, pageable);
        }

        Optional<Account> accountToEdit = accountRepository.findById(username);
        if (accountToEdit.isPresent()) {
            model.addAttribute("accountForm", accountToEdit.get());
        } else {
            model.addAttribute("accountForm", new Account());
        }
        
        model.addAttribute("accountPage", page);
        model.addAttribute("keywords", kwords);
        model.addAttribute("content", "admin/account/_index.html");
        return "admin/layout/_main";
    }

    @GetMapping("/delete/{username}")
    public String delete(@PathVariable("username") String username) {
        // Lưu ý: Cần xử lý trường hợp người dùng đã có đơn hàng
        accountRepository.deleteById(username);
        return "redirect:/admin/accounts";
    }
}