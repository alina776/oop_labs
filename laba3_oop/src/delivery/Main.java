package delivery;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Clock clock = new Clock(10.0 * 3600.0); // 10:00 в секундах
        Random rnd = new Random(42);

        Product milk = new Product(1, "Молоко");
        Product bread = new Product(2, "Хлеб");

        Map<Integer, Integer> supStock = new HashMap<>();
        supStock.put(milk.getId(), 5);
        supStock.put(bread.getId(), 2);
        Supplier sup = new Supplier("Поставщик 1", supStock);

        Warehouse dayWh = new Warehouse(new Coordinates(10, 10), 8, 22);
        Warehouse nightWh = new Warehouse(new Coordinates(50, 50), 0, 24);

        Picker pickerDay = new Picker("Аня");
        Courier courierDay = new Courier("Борис", dayWh.getPos(), 0.0, 500.0);
        dayWh.addPicker(pickerDay);
        dayWh.addCourier(courierDay);

        Picker pickerNight = new Picker("Вера");
        Courier courierNight = new Courier("Глеб", nightWh.getPos(), 1.0, 500.0);
        nightWh.addPicker(pickerNight);
        nightWh.addCourier(courierNight);

        DeliveryDispatcher dispatcher = new DeliveryDispatcher();
        dispatcher.addWarehouse(dayWh);
        dispatcher.addWarehouse(nightWh);

        // проверка поставки
        Map<Integer, Integer> needSupply = new HashMap<>();
        needSupply.put(milk.getId(), 10);
        needSupply.put(bread.getId(), 1);
        dayWh.takeSupply(sup, needSupply);

        assert dayWh.getStockLeft(milk.getId()) == 5 : "Ожидалось 5 молока на складе";
        assert dayWh.getStockLeft(bread.getId()) == 1 : "Ожидался 1 хлеб на складе";
        assert sup.getLeft(milk.getId()) == 0 : "У поставщика должен закончиться молоко";

        // проверка оплаты 
        pickerDay.startShift(4);
        pickerDay.endShift();
        assert pickerDay.getMoney() == 1200.0 : "Ожидалась оплата 1200р за 4 часа";

        // юзер не согласен на неполный заказ
        User client = new User(1, "Марина", new Coordinates(14, 10));
        client.setTakePart(false);

        Map<Integer, Integer> bigOrderItems = new HashMap<>();
        bigOrderItems.put(milk.getId(), 10);
        Order bigOrder = client.makeOrder(101, bigOrderItems);

        Order acceptedBig = dayWh.takeOrderWithCheck(bigOrder);
        assert acceptedBig == null : "Клиент должен был отказаться от неполного заказа";
        assert dayWh.getStockLeft(milk.getId()) == 5 : "Остатки не должны измениться при отказе";

        // нормальный заказ
        Map<Integer, Integer> orderItems = new HashMap<>();
        orderItems.put(milk.getId(), 2);
        orderItems.put(bread.getId(), 1);
        Order order = client.makeOrder(102, orderItems);

        Warehouse chosen = dispatcher.selectBestWarehouse(order, clock);
        assert chosen == dayWh : "Должен выбраться дневной склад";

        Order accepted = chosen.takeOrderWithCheck(order);
        assert accepted != null : "Заказ должен быть принят";
        assert chosen.getStockLeft(milk.getId()) == 3 : "Должно остаться 3 молока";

        double pickEnd = chosen.startPickForOrder(accepted, clock);
        assert !pickerDay.isFree(clock.getNow()) : "Сборщик должен быть занят во время сборки";

        clock.setTime(pickEnd);
        assert pickerDay.isFree(clock.getNow()) : "Сборщик должен освободиться после сборки";

        boolean came = chosen.checkCourierCame(courierDay, rnd);
        assert came : "Курьер с шансом неявки 0.0 должен выйти";

        double deliveredAt = chosen.startDeliveryForOrder(accepted, clock);
        assert deliveredAt > pickEnd : "Время доставки должно быть позже конца сборки";
        assert !courierDay.isFree(deliveredAt) : "Пока курьер не вернулся на склад, он занят";

        // 5. курьер не вышел на смену
        boolean nightCame = nightWh.checkCourierCame(courierNight, rnd);
        assert !nightCame : "Курьер с шансом неявки 1.0 должен не явиться";
        assert courierNight.getFine() == 500.0 : "Курьеру должен быть назначен штраф 500р";
        System.out.println("OK");

    }

}
