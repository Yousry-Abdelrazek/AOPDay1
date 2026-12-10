package org.example.inventory;

// pure business logic, no cross-cutting code
public class InventoryServiceImpl implements InventoryService {

    private int stock = 42;

    @Override
    public int checkStock(String sku) {
        System.out.println("[target] checking stock for " + sku);
        return stock;
    }

    @Override
    public void reserveStock(String sku, int qty) {
        System.out.println("[target] reserving " + qty + " of " + sku);
        if (qty > 100) {
            // throws on purpose so we can test the ThrowsAdvice
            throw new IllegalStateException("Cannot reserve more than 100 at once");
        }
        stock -= qty;
    }
}
