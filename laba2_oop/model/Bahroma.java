package model;

public class Bahroma extends AbstractIceCream {

    private String nutType;        
    private boolean lactoseFree;   
    private String topping;        

    public Bahroma() {
        super();
        this.topping = "без топпинга";
    }


    public Bahroma(double price, int weightGrams, String flavor,
                   String nutType, boolean lactoseFree) {
        super(price, weightGrams, flavor);
        this.nutType = nutType;
        this.lactoseFree = lactoseFree;
        this.topping = "без топпинга";
    }


    public String getNutType() {
        return nutType;
    }

    public void setNutType(String nutType) {
        this.nutType = nutType;
    }

    public boolean isLactoseFree() {
        return lactoseFree;
    }

    public void setLactoseFree(boolean lactoseFree) {
        this.lactoseFree = lactoseFree;
    }

    public String getTopping() {
        return topping;
    }

    public void setTopping(String topping) {
        this.topping = topping;
    }


    @Override
    public void prepare() {
        System.out.println("Готовим элитное мороженое «Бахрома» (" + flavor + ")");
    }

 
    public void addTopping(String topping) {
        this.topping = topping;
        flavor = flavor + " с топпингом: " + topping;
        System.out.println("Топпинг добавлен! Новый вкус: " + flavor);
    }


    public void checkDietaryAndAllergens() {
        if (lactoseFree) {
            System.out.println("Подходит людям с непереносимостью лактозы.");
        } else {
            System.out.println("Внимание: содержит лактозу, людям с непереносимостью лактозы может не подойти.");
        }

        if (nutType != null && !nutType.isBlank()
                && !nutType.equalsIgnoreCase("нет")
                && !nutType.equalsIgnoreCase("без орехов")) {
            System.out.println("Аллерген: содержит орехи (" + nutType + "). Возможна аллергическая реакция!");
        } else {
            System.out.println("Орехов в составе нет!");
        }
    }

    public String buildMenuCard() {
        String nutsPart = (nutType != null && !nutType.isBlank()
                && !nutType.equalsIgnoreCase("нет")
                && !nutType.equalsIgnoreCase("без орехов"))
                ? "с орехами (" + nutType + ")"
                : "без орехов";

        return ("«Бахрома» — " + flavor + ", " + nutsPart + ", топпинг: " + topping + ".");
    }
}
