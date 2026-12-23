package model;

// абстрактный класс с общими атрибутами
public abstract class AbstractIceCream implements IceCream {
    protected double price;
    protected int weightGrams;
    protected String flavor;

    public AbstractIceCream(){
    }

    public AbstractIceCream(double price, int weightGrams, String flavor){
        this.price = price;
        this.weightGrams = weightGrams;
        this.flavor = flavor; 
    }

// общие геттеры и сеттеры 
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getWeightGrams() {
        return weightGrams;
    }

    public void setWeightGrams(int weightGrams) {
        this.weightGrams = weightGrams;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }


    @Override

    public abstract void prepare();

    public void printBasicInfo(){
        System.out.println("Цена = " + price + " руб., вес = " + weightGrams + "г, вкус: " + flavor);
    }

}