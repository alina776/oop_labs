package model;

public class Waffle implements Package {

    private boolean isCrispy;          
    private boolean hasChocolateTip;  
    private int maxBalls;            


    public Waffle() {
    }


    public Waffle(boolean isCrispy, boolean hasChocolateTip, int maxBalls) {
        this.isCrispy = isCrispy;
        this.hasChocolateTip = hasChocolateTip;
        this.maxBalls = maxBalls;
    }


    public boolean isCrispy() {
        return isCrispy;
    }

    public void setCrispy(boolean crispy) {
        isCrispy = crispy;
    }

    public boolean isHasChocolateTip() {
        return hasChocolateTip;
    }

    public void setHasChocolateTip(boolean hasChocolateTip) {
        this.hasChocolateTip = hasChocolateTip;
    }

    public int getMaxBalls() {
        return maxBalls;
    }

    public void setMaxBalls(int maxBalls) {
        this.maxBalls = maxBalls;
    }


    @Override
    public void pack() {
        System.out.println("Укладываем классический пломбир в вафельный рожок.");
    }


    public void checkCrispiness() {
        if (isCrispy) {
            System.out.println("Рожок свежий и хрустит!");
        } else {
            System.out.println("Рожок немного отсырел и уже не такой хрустящий.");
        }
    }


    public void fillTipWithChocolate() {
        if (!hasChocolateTip) {
            hasChocolateTip = true;
            System.out.println("Залили кончик рожка шоколадом");
        } else {
            System.out.println("В кончике рожка уже есть шоколадный кончик");
        }
    }

    public boolean canFitBalls(int requestedBalls) {
        if (requestedBalls > 0 && requestedBalls <= maxBalls) {
            System.out.println("Отлично, " + requestedBalls + " шариков легко поместятся в рожок");
            return true;
        } else {
            System.out.println("Не поместится: в рожок влезает максимум " + maxBalls + " шариков.");
            return false;
        }
    }
}