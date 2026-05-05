package org.transfer.test_ss16.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.transfer.test_ss16.modal.TransactionHistory;

import java.math.BigDecimal;
import java.util.List;

public interface ITransferHistoryRepository extends JpaRepository<TransactionHistory,Long> {
    Page<TransactionHistory> findByWalletId(Long walletId, Pageable pageable);

    @Query("SELECT t FROM TransactionHistory t WHERE t.transferMoney > :minAmount")
    List<TransactionHistory> findLargeTransactions(@Param("minAmount") BigDecimal minAmount);
}
