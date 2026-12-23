package delivery;

public class Clock {
    private double now;

    public Clock() {
        this.now = 0.0;
    }

    public Clock(double startTime) {
        if (startTime < 0) {
            throw new IllegalArgumentException("Начальное время не может быть отрицательным.");
        }
        this.now = startTime;
    }

    public double getNow() {
        return now;
    }

    public void plusSeconds(double sec) {
        if (sec < 0) {
            throw new IllegalArgumentException("Сдвиг времени не может быть отрицательным.");
        }
        this.now += sec;
    }

    public void setTime(double targetTime) {
        if (targetTime < this.now) {
            throw new IllegalArgumentException("Нельзя вернуть время назад.");
        }
        this.now = targetTime;
    }
}
