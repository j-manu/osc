package com.example.orderservice.model;

/**
 * Response from the external Inventory Service API.
 *
 * Example response from inventory service:
 * {
 *   "product_code": "LAPTOP-001",
 *   "quantity_available": 25,
 *   "warehouse_location": "US-WEST-2"
 * }
 */
public class InventoryResponse {

    private String productCode;
    private int quantityAvailable;
    private String warehouseLocation;

    public InventoryResponse() {}

    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }

    public int getQuantityAvailable() { return quantityAvailable; }
    public void setQuantityAvailable(int quantityAvailable) { this.quantityAvailable = quantityAvailable; }

    public String getWarehouseLocation() { return warehouseLocation; }
    public void setWarehouseLocation(String warehouseLocation) { this.warehouseLocation = warehouseLocation; }
}
