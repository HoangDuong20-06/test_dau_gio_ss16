package org.transfer.test_ss16.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.transfer.test_ss16.modal.Wallet;

public interface IWalletRepository extends JpaRepository<Wallet,Long> {
}
