package com.example.erp.service;
import com.example.erp.model.Sale;
import com.example.erp.model.Product;
import com.example.erp.model.Transaction;
import com.example.erp.repository.SaleRepository;
import com.example.erp.repository.ProductRepository;
import com.example.erp.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SalesService {
    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;
    private final TransactionRepository transactionRepository;

    public SalesService(SaleRepository saleRepository, ProductRepository productRepository, TransactionRepository transactionRepository) {
        this.saleRepository = saleRepository;
        this.productRepository = productRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public Sale createSale(Long productId, int quantity) {
        Product p = productRepository.findById(productId).orElse(null);
        if (p == null) throw new RuntimeException("Product not found");
        if (p.getQuantity() < quantity) throw new RuntimeException("Insufficient stock");
        double total = p.getPrice() * quantity;
        p.setQuantity(p.getQuantity() - quantity);
        productRepository.save(p);
        Sale sale = new Sale(productId, quantity, total);
        saleRepository.save(sale);
        // log transaction
        Transaction tx = new Transaction("SALE", total);
        transactionRepository.save(tx);
        return sale;
    }
}
