package org.example.inventory;

import java.util.HashMap;
import java.util.Map;

// pure business logic, no cross-cutting code
public class InventoryServiceImpl implements InventoryService {

    private final Map<String, Integer> stock = new HashMap<>(Map.of(
            "SKU-1", 42,
            "SKU-2", 250
    ));

    @Override
    public int checkStock(String sku) {
        System.out.println("    [target] checking stock for " + sku);
        return stock.getOrDefault(sku, 0);
    }

    @Override
    public void reserveStock(String sku, int qty) {
        System.out.println("    [target] reserving " + qty + " of " + sku);
        if (qty > 100) {
            // throws on purpose so we can test the ThrowsAdvice
            throw new IllegalStateException("Cannot reserve more than 100 at once");
        }
        stock.put(sku, Math.max(0, stock.getOrDefault(sku, 0) - qty));
    }
}
