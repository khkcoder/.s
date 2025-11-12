package com.example.erp.controller;
import com.example.erp.model.Product;
import com.example.erp.service.InventoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    private final InventoryService inventoryService;
    public InventoryController(InventoryService inventoryService) { this.inventoryService = inventoryService; }
    @PostMapping("/products")
    public Product addProduct(@RequestBody Product p) { return inventoryService.addProduct(p); }
    @GetMapping("/products")
    public List<Product> listProducts() { return inventoryService.listProducts(); }
    @PutMapping("/products/{id}/stock")
    public void updateStock(@PathVariable Long id, @RequestParam int delta) { inventoryService.updateStock(id, delta); }
}
