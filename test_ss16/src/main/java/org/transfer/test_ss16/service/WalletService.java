package org.transfer.test_ss16.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.transfer.test_ss16.modal.Wallet;
import org.transfer.test_ss16.repository.IWalletRepository;

@Service
public class WalletService {
    @Autowired
    private IWalletRepository walletRepo;
    @Transactional
    public void transferMoney(Long fromId, Long toId, double amount) {
        if (fromId.equals(toId)) {
            throw new RuntimeException("ID ví gửi và nhận phải khác nhau!");
        }
        if (amount <= 0) {
            throw new RuntimeException("Số tiền chuyển phải lớn hơn 0!");
        }
        Wallet a = walletRepo.findById(fromId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví gửi (ID: " + fromId + ")"));
        Wallet b = walletRepo.findById(toId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví nhận (ID: " + toId + ")"));
        if (a.getBalance() < amount) {
            throw new RuntimeException("Tài khoản không đủ số dư! (Hiện có: " + a.getBalance() + ")");
        }
        a.setBalance(a.getBalance() - amount);
        b.setBalance(b.getBalance() + amount);
        walletRepo.save(a);
        walletRepo.save(b);
    }
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("[LOG]: " + message);
    }
}