package delivery;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Warehouse {
    private final Coordinates pos;
    private final int openHour;
    private final int closeHour;
    private final Map<Integer, Integer> stock;
    private final List<Order> orders;
    private final List<Picker> pickers;
    private final List<Courier> couriers;

    public Warehouse(Coordinates pos) {
        this(pos, 0, 24);
    }

    public Warehouse(Coordinates pos, int openHour, int closeHour) {
        if (pos == null) {
            throw new IllegalArgumentException("Координаты не могут быть пустыми.");
        }
        if (openHour < 0 || openHour > 24 || closeHour < 0 || closeHour > 24 || openHour >= closeHour) {
            throw new IllegalArgumentException("Некорректные часы работы склада.");
        }

        this.pos = pos;
        this.openHour = openHour;
        this.closeHour = closeHour;
        this.stock = new HashMap<>();
        this.orders = new ArrayList<>();
        this.pickers = new ArrayList<>();
        this.couriers = new ArrayList<>();
    }

    public Coordinates getPos() {
        return pos;
    }

    public int getStockLeft(int productId) {
        return stock.getOrDefault(productId, 0);
    }

    public boolean isOpenAt(double now) {
        if (now < 0) {
            throw new IllegalArgumentException("Время не может быть отрицательным.");
        }
        int hour = ((int) (now / 3600.0)) % 24;
        if (openHour == 0 && closeHour == 24) {
            return true;
        }
        return hour >= openHour && hour < closeHour;
    }

    public void addPicker(Picker picker) {
        if (picker == null) {
            throw new IllegalArgumentException("Сборщик не может быть null.");
        }
        pickers.add(picker);
    }

    public void addCourier(Courier courier) {
        if (courier == null) {
            throw new IllegalArgumentException("Курьер не может быть null.");
        }
        couriers.add(courier);
    }

    public Picker findFreePicker(double now) {
        for (Picker picker : pickers) {
            if (picker.isFree(now)) {
                return picker;
            }
        }
        return null;
    }

    public Courier findFreeCourier(double now) {
        for (Courier courier : couriers) {
            if (courier.isFree(now)) {
                return courier;
            }
        }
        return null;
    }

    public void takeSupply(Supplier supplier, Map<Integer, Integer> needItems) {
        if (supplier == null) {
            throw new IllegalArgumentException("Поставщик не может быть пустым.");
        }
        if (needItems == null) {
            throw new IllegalArgumentException("Список запрашиваемых товаров не может быть пустым.");
        }

        Map<Integer, Integer> delivered = supplier.supply(needItems);
        for (Map.Entry<Integer, Integer> entry : delivered.entrySet()) {
            int productId = entry.getKey();
            int qty = entry.getValue();
            int currentQty = stock.getOrDefault(productId, 0);
            stock.put(productId, currentQty + qty);
        }
    }

    public Order takeOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Заказ не может быть пустым.");
        }

        Map<Integer, Integer> availableItems = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry : order.getItems().entrySet()) {
            int productId = entry.getKey();
            int requestedQty = entry.getValue();
            if (requestedQty <= 0) {
                continue;
            }
            int currentStock = stock.getOrDefault(productId, 0);
            if (currentStock > 0) {
                int takenQty = Math.min(requestedQty, currentStock);
                availableItems.put(productId, takenQty);
                stock.put(productId, currentStock - takenQty);
            }
        }

        order.setItems(availableItems);
        orders.add(order);
        return order;
    }

    public Order takeOrderWithCheck(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Заказ не может быть пустым.");
        }

        Map<Integer, Integer> requestedItems = order.getItems();
        boolean hasAll = true;
        for (Map.Entry<Integer, Integer> entry : requestedItems.entrySet()) {
            int productId = entry.getKey();
            int requestedQty = entry.getValue();
            if (requestedQty <= 0) {
                continue;
            }
            int currentStock = stock.getOrDefault(productId, 0);
            if (currentStock < requestedQty) {
                hasAll = false;
                break;
            }
        }

        if (!hasAll) {
            User client = order.getUser();
            if (!client.askPartial()) {
                return null;
            }
        }
        return takeOrder(order);
    }

    public double startPickForOrder(Order order, Clock clock) {
        if (order == null) {
            throw new IllegalArgumentException("Заказ не может быть пустым.");
        }
        if (clock == null) {
            throw new IllegalArgumentException("Часы не могут быть пустыми.");
        }
        double now = clock.getNow();
        Picker picker = findFreePicker(now);
        if (picker == null) {
            throw new IllegalStateException("Нет свободных сборщиков на складе.");
        }
        return picker.startPick(order, now);
    }

    public double startDeliveryForOrder(Order order, Clock clock) {
        if (order == null) {
            throw new IllegalArgumentException("Заказ не может быть пустым.");
        }
        if (clock == null) {
            throw new IllegalArgumentException("Часы не могут быть пустыми.");
        }
        double now = clock.getNow();
        Courier courier = findFreeCourier(now);
        if (courier == null) {
            throw new IllegalStateException("Нет свободных курьеров на складе.");
        }
        return courier.startDeliveryAndReturn(order, this.pos, now);
    }

    public double totalTime(Order order, double now) {
        if (order == null) {
            throw new IllegalArgumentException("Заказ не может быть пустым.");
        }
        if (!isOpenAt(now)) {
            return -1.0;
        }

        Picker picker = findFreePicker(now);
        Courier courier = findFreeCourier(now);
        if (picker == null || courier == null) {
            return -1.0;
        }

        double pickSec = picker.pickTime(order);
        Coordinates userPos = order.getUser().getAddress();
        double deliverySec = courier.deliveryTime(this.pos, userPos);
        return pickSec + deliverySec;
    }

    public boolean checkCourierCame(Courier courier, Random random) {
        if (courier == null) {
            throw new IllegalArgumentException("Курьер не может быть null.");
        }
        if (random == null) {
            throw new IllegalArgumentException("Генератор случайностей не может быть null.");
        }
        if (random.nextDouble() < courier.getMissChance()) {
            courier.applyNoShowFine();
            return false;
        }
        return true;
    }
}
