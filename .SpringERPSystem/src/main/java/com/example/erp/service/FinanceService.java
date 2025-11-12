package com.example.erp.service;
import com.example.erp.model.Transaction;
import com.example.erp.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FinanceService {
    private final TransactionRepository transactionRepository;
    public FinanceService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }
    public Transaction recordTransaction(Transaction t) { return transactionRepository.save(t); }
    public List<Transaction> listTransactions() { return transactionRepository.findAll(); }
}
