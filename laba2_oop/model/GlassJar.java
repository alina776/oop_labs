package model;

public class GlassJar implements Package{
    private double volumeMl;
    private boolean isSealed;
    private String colourCover;


    public GlassJar(){
    }

    public GlassJar(double volumeMl, boolean isSealed, String colourCover){
        this.volumeMl = volumeMl;
        this.isSealed = isSealed;
        this.colourCover = colourCover;
    }

    public double getVolumeMl() {
            return volumeMl;
        }

        public void setVolumeMl(double volumeMl) {
            this.volumeMl = volumeMl;
        }

        public String getColour() {
            return colourCover;
        }

        public void setColour(String colourCover) {
            this.colourCover = colourCover;
        }

        public boolean isSealed() {
            return isSealed;
        }

        public void setSealed(boolean sealed) {
            isSealed = sealed;
        }

    @Override
    public void pack() {
        System.out.println("Упаковываем мороженое в стеклянную баночку.");
    }

    public void checkSeal() {
        if (isSealed) {
            System.out.println("Банка полностью герметична, продукт защищен.");
        } else {
            System.out.println("Внимание! Банка не запечатана.");
        }
    }

    public void printPackageInfo() {
        System.out.println("Банка: объем = " + volumeMl + " мл, цвет крышки: " + colourCover + ", запечатана: " + isSealed);
    }

    public void checkFitting(Bahroma iceCream){
            if (iceCream.getWeightGrams() > volumeMl) {
            System.out.println("Ошибка! Мороженое весом " + iceCream.getWeightGrams() + "г не поместится в баночку объемом " + volumeMl + "мл!");
        } else {
            System.out.println("Отлично! Мороженое \"" + iceCream.getFlavor() + "\" весом " + iceCream.getWeightGrams() + "г идеально помещается.");
        }
    }
}
