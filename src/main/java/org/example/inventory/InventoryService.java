package org.example.inventory;

public interface InventoryService {
    int checkStock(String sku);

    void reserveStock(String sku, int qty);
}
