package com.example.orderservice.service;

import com.example.orderservice.model.InventoryResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class InventoryClient {

    private final RestTemplate restTemplate;
    private final String inventoryBaseUrl;

    public InventoryClient(RestTemplate restTemplate,
                           @Value("${inventory.service.url}") String inventoryBaseUrl) {
        this.restTemplate = restTemplate;
        this.inventoryBaseUrl = inventoryBaseUrl;
    }

    /**
     * Checks inventory for a given product code.
     * The inventory service endpoint is: GET /api/inventory/{productCode}
     */
    public InventoryResponse checkStock(String productCode) {
        String url = inventoryBaseUrl + "/api/inventory/{productCode}";
        return restTemplate.getForObject(url, InventoryResponse.class);
    }
}
