package com.example.erp.controller;
import com.example.erp.model.Transaction;
import com.example.erp.service.FinanceService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {
    private final FinanceService financeService;
    public FinanceController(FinanceService financeService) { this.financeService = financeService; }
    @PostMapping("/transactions")
    public Transaction record(@RequestBody Transaction t) { return financeService.recordTransaction(t); }
    @GetMapping("/transactions")
    public List<Transaction> list() { return financeService.listTransactions(); }
}
