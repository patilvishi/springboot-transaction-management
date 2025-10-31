package com.example.tx.service;

import com.example.tx.entity.Account;
import com.example.tx.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

@Service
@RequiredArgsConstructor
public class TransactionalAccountService {

    private final AccountRepository accountRepository;
    private final PlatformTransactionManager txManager;

    public void programmaticTransfer(Long fromId, Long toId, double amount) {
        TransactionStatus status = txManager.getTransaction(new DefaultTransactionDefinition());

        try {
            Account from = accountRepository.findById(fromId).orElseThrow();
            Account to = accountRepository.findById(toId).orElseThrow();

            from.setBalance(from.getBalance() - amount);
            to.setBalance(to.getBalance() + amount);

            accountRepository.save(from);
            if (amount > 5000) throw new RuntimeException("Programmatic rollback!");
            accountRepository.save(to);

            txManager.commit(status);
        } catch (Exception e) {
            txManager.rollback(status);
            throw e;
        }
    }
}
