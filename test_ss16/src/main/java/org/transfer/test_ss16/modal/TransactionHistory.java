package org.transfer.test_ss16.modal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class TransactionHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double transferMoney;
    @ManyToOne
    @JoinColumn(name = "wallet_id")
    private Wallet wallet;
}
