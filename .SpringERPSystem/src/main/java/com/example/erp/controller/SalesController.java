package com.example.erp.controller;
import com.example.erp.model.Sale;
import com.example.erp.service.SalesService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sales")
public class SalesController {
    private final SalesService salesService;
    public SalesController(SalesService salesService) { this.salesService = salesService; }
    @PostMapping("/create")
    public Sale createSale(@RequestParam Long productId, @RequestParam int quantity) {
        return salesService.createSale(productId, quantity);
    }
}
