package delivery;

public abstract class Worker {
    private final String name;
    private final int rate;
    private int hours;
    private double money;
    private boolean busy;
    private double busyTill;
    private double fine;

    public Worker(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя работника не может быть пустым.");
        }

        this.name = name.trim();
        this.rate = 300;
        this.hours = 0;
        this.money = 0.0;
        this.busy = false;
        this.busyTill = 0.0;
        this.fine = 0.0;
    }

    public String getName() {
        return name;
    }

    public int getRate() {
        return rate;
    }

    public int getHours() {
        return hours;
    }

    public double getMoney() {
        return money;
    }

    public double getBusyTill() {
        return busyTill;
    }

    public void startShift(int shiftHours) {
        if (shiftHours <= 0) {
            throw new IllegalArgumentException("Длительность смены должна быть больше нуля.");
        }
        this.hours = shiftHours;
    }

    public void endShift() {
        this.money += this.hours * this.rate;
        this.hours = 0;
    }

    public boolean isFree(double now) {
        if (now < 0) {
            throw new IllegalArgumentException("Время не может быть отрицательным.");
        }
        if (busy && now >= busyTill) {
            busy = false;
        }
        return !busy;
    }

    protected void setBusyTill(double endTime) {
        if (endTime < 0) {
            throw new IllegalArgumentException("Время занятости не может быть отрицательным.");
        }
        this.busy = true;
        this.busyTill = endTime;
    }

    public double getFine() {
        return fine;
    }

    protected void addFine(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Штраф не может быть отрицательным.");
        }
        this.fine += amount;
    }

    public abstract String getRoleName();
}
