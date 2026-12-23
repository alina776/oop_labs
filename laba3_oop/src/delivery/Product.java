package delivery;

public class Product{
    private final int id;
    private final String name;

    public Product(int id, String name){


        if (id <= 0){
            throw new IllegalArgumentException("ID товара должен быть больше нуля.");
        }

        if (name == null){
            throw new IllegalArgumentException("Название товара не может быть пустым.");

        }

        this.id = id;
        this.name = name.trim();
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }
}

