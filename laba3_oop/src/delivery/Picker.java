package delivery;

public class Picker extends Worker {
    public Picker(String name) {
        super(name);
    }

    @Override
    public String getRoleName() {
        return "Сборщик";
    }

    public double pickTime(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Заказ не может быть пустым.");
        }
        return order.getItems().size() * 45.0;
    }

    public double startPick(Order order, double now) {
        if (now < 0) {
            throw new IllegalArgumentException("Время не может быть отрицательным.");
        }
        double duration = pickTime(order);
        double endTime = now + duration;
        setBusyTill(endTime);
        return endTime;
    }
}
