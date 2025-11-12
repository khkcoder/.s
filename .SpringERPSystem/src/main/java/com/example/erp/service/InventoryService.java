package com.example.erp.service;
import com.example.erp.model.Product;
import com.example.erp.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InventoryService {
    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product addProduct(Product p) { return productRepository.save(p); }
    public List<Product> listProducts() { return productRepository.findAll(); }
    public Product getProduct(Long id) { return productRepository.findById(id).orElse(null); }
    public void updateStock(Long productId, int delta) {
        Product p = getProduct(productId);
        if (p != null) {
            p.setQuantity(p.getQuantity() + delta);
            productRepository.save(p);
        }
    }
}
