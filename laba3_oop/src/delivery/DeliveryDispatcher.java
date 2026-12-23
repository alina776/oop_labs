package delivery;

import java.util.ArrayList;
import java.util.List;

public class DeliveryDispatcher {
    private final List<Warehouse> shops;

    public DeliveryDispatcher() {
        this.shops = new ArrayList<>();
    }

    public void addWarehouse(Warehouse shop) {
        if (shop == null) {
            throw new IllegalArgumentException("Склад не может быть null.");
        }
        shops.add(shop);
    }

    public Warehouse selectBestWarehouse(Order order, Clock clock) {
        if (order == null) {
            throw new IllegalArgumentException("Заказ не может быть пустым.");
        }
        if (clock == null) {
            throw new IllegalArgumentException("Часы не могут быть пустыми.");
        }

        double now = clock.getNow();
        Warehouse best = null;
        double bestTime = Double.MAX_VALUE;

        for (Warehouse shop : shops) {
            double total = shop.totalTime(order, now);
            if (total >= 0 && total < bestTime) {
                bestTime = total;
                best = shop;
            }
        }

        return best;
    }

    public double estimateDeliveryTime(Warehouse shop, Order order, Clock clock) {
        if (shop == null || order == null || clock == null) {
            throw new IllegalArgumentException("Аргументы не могут быть пустыми.");
        }
        return shop.totalTime(order, clock.getNow());
    }
}
