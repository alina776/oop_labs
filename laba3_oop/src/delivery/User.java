package delivery;

import java.util.Map;

public class User {
    private final int id;
    private final String name;
    private Coordinates address;
    private boolean takePart;

    public User(int id, String name, Coordinates address) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID клиента не может быть меньше нуля.");
        }
        if (name == null) {
            throw new IllegalArgumentException("Имя клиента не может быть пустым.");
        }
        if (address == null) {
            throw new IllegalArgumentException("Адрес не может быть пустым.");
        }
        this.id = id;
        this.name = name;
        this.address = address;
        this.takePart = false;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Coordinates getAddress() {
        return address;
    }

    public void setAddress(Coordinates address) {
        if (address == null) {
            throw new IllegalArgumentException("Адрес пользователя не может быть пустым.");
        }
        this.address = address;
    }

    public boolean isTakePart() {
        return takePart;
    }

    public void setTakePart(boolean takePart) {
        this.takePart = takePart;
    }

    public boolean askPartial() {
        return takePart;
    }

    public Order makeOrder(int orderId, Map<Integer, Integer> items) {
        if (orderId <= 0) {
            throw new IllegalArgumentException("ID заказа должен быть больше нуля.");
        }
        if (items == null) {
            throw new IllegalArgumentException("Список товаров заказа не может быть пустым.");
        }
        return new Order(orderId, this, items);
    }
}
