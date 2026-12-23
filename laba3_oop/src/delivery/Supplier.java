package delivery;

import java.util.HashMap;
import java.util.Map;

public class Supplier {
    private final String name;
    private final Map<Integer, Integer> stock;

    public Supplier(String name, Map<Integer, Integer> initialStock) {
        if (name == null) {
            throw new IllegalArgumentException("Название поставщика не может быть пустым.");
        }
        if (initialStock == null) {
            throw new IllegalArgumentException("Сток поставщика не может быть пустым.");
        }

        this.name = name;
        this.stock = new HashMap<>(initialStock);
    }

    public String getName() {
        return name;
    }

    public int getLeft(int productId) {
        return stock.getOrDefault(productId, 0);
    }

    public Map<Integer, Integer> supply(Map<Integer, Integer> requestedItems) {
        if (requestedItems == null) {
            throw new IllegalArgumentException("Запрос поставки не может быть пустым.");
        }

        Map<Integer, Integer> delivered = new HashMap<>();

        for (Map.Entry<Integer, Integer> entry : requestedItems.entrySet()) {
            int productId = entry.getKey();
            int requestedQty = entry.getValue();
            if (requestedQty <= 0) {
                continue;
            }

            int availableQty = getLeft(productId);
            int toDeliver = Math.min(requestedQty, availableQty);
            if (toDeliver > 0) {
                delivered.put(productId, toDeliver);
                stock.put(productId, availableQty - toDeliver);
            }
        }
        return delivered;
    }
}
