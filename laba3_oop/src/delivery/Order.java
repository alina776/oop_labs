package delivery;

import java.util.HashMap;
import java.util.Map;

public class Order {
    private int id;
    private User user;
    private Map<Integer, Integer> items;

    public Order(int id, User user, Map<Integer, Integer> items) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID заказа не может быть меньше нуля.");
        }
        if (user == null) {
            throw new IllegalArgumentException("Пользователь заказа не найден.");
        }
        if (items == null) {
            throw new IllegalArgumentException("Список товаров заказа не может быть пустым.");
        }

        this.id = id;
        this.user = user;
        this.items = new HashMap<>(items);
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Map<Integer, Integer> getItems() {
        return new HashMap<>(items);
    }

    public void setItems(Map<Integer, Integer> newItems) {
        if (newItems == null) {
            throw new IllegalArgumentException("Новый список товаров не может быть пустым.");
        }

        this.items.clear();
        this.items.putAll(newItems);
    }
}
