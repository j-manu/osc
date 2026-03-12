package com.example.mockinventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@SpringBootApplication
@RestController
public class MockInventoryApplication {

    // Simulated stock levels
    private static final Map<String, Integer> STOCK = Map.of(
        "LAPTOP-001", 25,
        "MOUSE-042", 150,
        "KBD-007", 0
    );

    public static void main(String[] args) {
        SpringApplication.run(MockInventoryApplication.class, args);
    }

    @GetMapping("/api/inventory/{productCode}")
    public Map<String, Object> getStock(@PathVariable String productCode) {
        Integer qty = STOCK.get(productCode);

        if (qty == null) {
            throw new ProductNotFoundException(productCode);
        }

        return Map.of(
            "product_code", productCode,
            "quantity_available", qty,
            "warehouse_location", "US-WEST-2"
        );
    }

    @ExceptionHandler(ProductNotFoundException.class)
    @ResponseStatus(org.springframework.http.HttpStatus.NOT_FOUND)
    public Map<String, String> handleNotFound(ProductNotFoundException ex) {
        return Map.of("error", "Product not found: " + ex.getProductCode());
    }

    static class ProductNotFoundException extends RuntimeException {
        private final String productCode;
        ProductNotFoundException(String productCode) {
            super("Product not found: " + productCode);
            this.productCode = productCode;
        }
        String getProductCode() { return productCode; }
    }
}
