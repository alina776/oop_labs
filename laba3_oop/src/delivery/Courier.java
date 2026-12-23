package delivery;

public class Courier extends Worker {
    private Coordinates pos;
    private final Coordinates homePos;
    private boolean goingBack;
    private final double missChance;
    private final double fineSize;
    private int misses;

    public Courier(String name, Coordinates startPos) {
        this(name, startPos, 0.0, 500.0);
    }

    public Courier(String name, Coordinates startPos, double missChance, double fineSize) {
        super(name);
        if (startPos == null) {
            throw new IllegalArgumentException("Координаты курьера не могут быть пустыми.");
        }
        if (missChance < 0.0 || missChance > 1.0) {
            throw new IllegalArgumentException("Вероятность должна быть в пределах от 0 до 1.");
        }
        if (fineSize < 0.0) {
            throw new IllegalArgumentException("Штраф не может быть отрицательным.");
        }
        this.pos = startPos;
        this.goingBack = false;
        this.missChance = missChance;
        this.fineSize = fineSize;
        this.misses = 0;
        this.homePos = startPos;
    }


    public Coordinates getPos() {
        return pos;
    }

    public boolean isGoingBack() {
        return goingBack;
    }

    public double getMissChance() {
        return missChance;
    }

    public int getMisses() {
        return misses;
    }

    public void applyNoShowFine() {
        this.misses++;
        addFine(this.fineSize);
    }

    @Override
    public String getRoleName() {
        return "Курьер";
    }

    @Override
    public boolean isFree(double now) {
        boolean free = super.isFree(now);
        if (free) {
            goingBack = false;
            pos = homePos;
        }
        return free;
    }

    public double deliveryTime(Coordinates warehousePos, Coordinates userPos) {
        if (warehousePos == null || userPos == null) {
            throw new IllegalArgumentException("Координаты не могут быть пустыми.");
        }
        double dist = warehousePos.distanceTo(userPos);
        double exitSec = 60.0;
        double rideSec = dist * 30.0;
        double handSec = 60.0;
        return exitSec + rideSec + handSec;
    }

    public double returnTime(Coordinates warehousePos, Coordinates userPos) {
        if (warehousePos == null || userPos == null) {
            throw new IllegalArgumentException("Координаты не могут быть пустыми.");
        }
        double dist = warehousePos.distanceTo(userPos);
        return dist * 30.0;
    }

    public double startDeliveryAndReturn(Order order, Coordinates warehousePos, double now) {
        if (order == null) {
            throw new IllegalArgumentException("Заказ не может быть пустым.");
        }
        if (warehousePos == null) {
            throw new IllegalArgumentException("Координаты склада не могут быть пустыми.");
        }
        if (now < 0) {
            throw new IllegalArgumentException("Время не может быть отрицательным.");
        }

        Coordinates userPos = order.getUser().getAddress();
        double toClient = deliveryTime(warehousePos, userPos);
        double back = returnTime(warehousePos, userPos);

        double deliveredAt = now + toClient;
        double returnedAt = deliveredAt + back;

        this.pos = userPos;
        this.goingBack = true;
        setBusyTill(returnedAt);

        return deliveredAt;
    }
}
