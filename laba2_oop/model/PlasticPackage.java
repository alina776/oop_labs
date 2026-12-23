package model;

public class PlasticPackage implements Package {

    private int filmThicknessMicrons; 
    private boolean recyclable;       
    private boolean hasTearNotch;     

    public PlasticPackage() {
    }

    public PlasticPackage(int filmThicknessMicrons, boolean recyclable, boolean hasTearNotch) {
        this.filmThicknessMicrons = filmThicknessMicrons;
        this.recyclable = recyclable;
        this.hasTearNotch = hasTearNotch;
    }


    public int getFilmThicknessMicrons() {
        return filmThicknessMicrons;
    }

    public void setFilmThicknessMicrons(int filmThicknessMicrons) {
        this.filmThicknessMicrons = filmThicknessMicrons;
    }

    public boolean isRecyclable() {
        return recyclable;
    }

    public void setRecyclable(boolean recyclable) {
        this.recyclable = recyclable;
    }

    public boolean isHasTearNotch() {
        return hasTearNotch;
    }

    public void setHasTearNotch(boolean hasTearNotch) {
        this.hasTearNotch = hasTearNotch;
    }

    @Override
    public void pack() {
        System.out.println("Запаиваем фруктовый лёд в лёгкую пластиковую упаковку.");
    }

    public void checkEasyOpen() {
        if (hasTearNotch) {
            System.out.println("Упаковку легко открыть руками благодаря специальной насечке.");
        } else if (filmThicknessMicrons > 45) {
            System.out.println("Плёнка плотная (" + filmThicknessMicrons + ") и без насечки — понадобятся ножницы.");
        } else {
            System.out.println("Насечки нет, но тонкая плёнка (" + filmThicknessMicrons + ") - рвётся без особых усилий.");
        }
    }


    public void printEcoStatus() {
        if (recyclable) {
            System.out.println("Эко-маркировка: упаковку можно сдать в переработку пластика.");
        } else {
            System.out.println("Упаковка не подлежит переработке — утилизировать в общие отходы.");
        }
    }

    public boolean isDurableForTransport() {
        return filmThicknessMicrons >= 35;
    }
}