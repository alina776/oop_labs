package model;

public class FruitPopsicle extends AbstractIceCream {


    private int juicePercent;      
    private boolean hasFilling;    
    private double sugarGrams;     


    public FruitPopsicle() {
        super();
    }


    public FruitPopsicle(double price, int weightGrams, String flavor,
                         int juicePercent, boolean hasFilling, double sugarGrams) {
        super(price, weightGrams, flavor);
        this.juicePercent = juicePercent;
        this.hasFilling = hasFilling;
        this.sugarGrams = sugarGrams;
    }


    public int getJuicePercent() {
        return juicePercent;
    }

    public void setJuicePercent(int juicePercent) {
        this.juicePercent = juicePercent;
    }

    public boolean isHasFilling() {
        return hasFilling;
    }

    public void setHasFilling(boolean hasFilling) {
        this.hasFilling = hasFilling;
    }

    public double getSugarGrams() {
        return sugarGrams;
    }

    public void setSugarGrams(double sugarGrams) {
        this.sugarGrams = sugarGrams;
    }

    @Override
    public void prepare() {

        System.out.println("Замораживаем фруктовый лёд («" + flavor + "»)");
    }


    public void evaluateForKids() {
        if (juicePercent >= 30 && sugarGrams <= 10.0) {
            System.out.println("Отлично подходит для детей: сока " + juicePercent + "% и умеренно сахара (" + sugarGrams + " г).");
        } else {
            System.out.println("Для детей не подходит: сока " + juicePercent + "%, сахара " + sugarGrams + " г.");
        }
    }


    public void revealFillingSurprise() {
        if (hasFilling) {
            System.out.println("Сюрприз внутри! У фруктового льда есть начинка в центре.");
        } else {
            System.out.println("Однородная текстура: начинки внутри нет.");
        }
    }

    public double calculateSugarSharePercent() {
        if (weightGrams <= 0) {
            return 0.0;
        }
        return (sugarGrams / weightGrams) * 100.0;
    }
}