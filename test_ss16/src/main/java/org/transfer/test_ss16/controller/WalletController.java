package org.transfer.test_ss16.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.transfer.test_ss16.repository.IWalletRepository;
import org.transfer.test_ss16.service.WalletService;

@Controller
@RequestMapping("/wallet")
public class WalletController {
    @Autowired
    private WalletService walletService;
    @Autowired
    private IWalletRepository walletRepo;
    @GetMapping("/view")
    public String showTransferPage(Model model) {
        model.addAttribute("wallets", walletRepo.findAll());
        return "transfer";
    }
    @PostMapping("/transfer")
    public String transfer(@RequestParam Long from, @RequestParam Long to, @RequestParam Double amount, Model model) {
        try {
            if (amount == null) {
                throw new RuntimeException("Vui lòng nhập số tiền!");
            }
            walletService.transferMoney(from, to, amount);
            model.addAttribute("msg", "Giao dịch thành công!");
            model.addAttribute("status", "success");
        } catch (Exception e) {
            walletService.saveSystemLog("Giao dịch từ " + from + " sang " + to + " thất bại: " + e.getMessage());
            model.addAttribute("msg", "Lỗi: " + e.getMessage());
            model.addAttribute("status", "error");
        }
        model.addAttribute("wallets", walletRepo.findAll());
        return "transfer";
    }
}