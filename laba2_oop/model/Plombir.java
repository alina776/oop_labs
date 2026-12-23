package model;

public class Plombir extends AbstractIceCream {

    private double fatPercent;         
    private boolean hasChocolateChips;   
    private int tendernessRating;       


    public Plombir() {
        super();
    }


    public Plombir(double price, int weightGrams, String flavor,
                          double fatPercent, boolean hasChocolateChips, int tendernessRating) {
        super(price, weightGrams, flavor);
        this.fatPercent = fatPercent;
        this.hasChocolateChips = hasChocolateChips;
        this.tendernessRating = tendernessRating;
    }


    public double getFatPercent() {
        return fatPercent;
    }

    public void setFatPercent(double fatPercent) {
        this.fatPercent = fatPercent;
    }

    public boolean isHasChocolateChips() {
        return hasChocolateChips;
    }

    public void setHasChocolateChips(boolean hasChocolateChips) {
        this.hasChocolateChips = hasChocolateChips;
    }

    public int getTendernessRating() {
        return tendernessRating;
    }

    public void setTendernessRating(int tendernessRating) {
        this.tendernessRating = tendernessRating;
    }


    @Override
    public void prepare() {
        System.out.println("Готовим пломбир («" + flavor + "»)");
    }


    public void checkFatContent() {
        if (fatPercent >= 12.0) {
            System.out.println("Жирность " + fatPercent + "% — это настоящий насыщенный пломбир.");
        } else {
            System.out.println("Жирность " + fatPercent + "% — маловато для классического пломбира (нужно от 12%).");
        }
    }


    public void addChocolateChips() {
        if (!hasChocolateChips) {
            hasChocolateChips = true;
            System.out.println("Добавили шоколадную крошку в пломбир «" + flavor + "»!");
        } else {
            System.out.println("В пломбире «" + flavor + "» уже есть шоколадная крошка.");
        }
    }


    public void whip() {
        if (tendernessRating < 10) {
            tendernessRating++;
            System.out.println("Пломбир дополнительно взбит! Оценка нежности текстуры теперь: " + tendernessRating + "/10.");
        } else {
            System.out.println("Текстура уже максимально нежная (10/10)!");
        }
    }
}