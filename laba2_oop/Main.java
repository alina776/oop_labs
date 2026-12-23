import factory.EconomyFactory;
import factory.IceCreamFactory;
import factory.PremiumFactory;
import factory.StandardFactory;
import model.Bahroma;
import model.Plombir;
import model.FruitPopsicle;
import model.GlassJar;
import model.IceCream;
import model.Package;
import model.PlasticPackage;
import model.Waffle;

public class Main {

    public static void main(String[] args) {
        System.out.println("\nПремиум - сегмент");
        IceCreamFactory premiumFactory = new PremiumFactory();
        IceCream premiumIceCream = premiumFactory.createIceCream();
        Package premiumPackage = premiumFactory.createPackage();

        Bahroma bahroma = (Bahroma) premiumIceCream;
        bahroma.setFlavor("дубайский шоколад");
        bahroma.setPrice(790.0);
        bahroma.setWeightGrams(180);

        bahroma.setNutType("фисташка");
        bahroma.setLactoseFree(false);
        bahroma.setTopping("без топпинга");

        bahroma.printBasicInfo();
        bahroma.prepare();

        bahroma.addTopping("соленая карамель");
        bahroma.checkDietaryAndAllergens();
        System.out.println(bahroma.buildMenuCard());

        GlassJar glassJar = (GlassJar) premiumPackage;
        glassJar.setVolumeMl(500);
        glassJar.setColour("золотой");
        glassJar.setSealed(true);

        glassJar.pack();
        glassJar.checkSeal();
        glassJar.printPackageInfo();
        glassJar.checkFitting(bahroma);

        System.out.println("\nCтандарт - сегмент");
        IceCreamFactory standardFactory = new StandardFactory();
        IceCream standardIceCream = standardFactory.createIceCream();
        Package standardPackage = standardFactory.createPackage();

        Plombir plombir = (Plombir) standardIceCream;
        plombir.setFlavor("Классический пломбир");
        plombir.setPrice(150.0);
        plombir.setWeightGrams(120);

        plombir.setFatPercent(15.0);
        plombir.setHasChocolateChips(false);
        plombir.setTendernessRating(7);

        plombir.printBasicInfo();
        plombir.prepare();

        plombir.checkFatContent();
        plombir.addChocolateChips();
        plombir.whip();

        Waffle waffle = (Waffle) standardPackage;
        waffle.setCrispy(true);
        waffle.setHasChocolateTip(false);
        waffle.setMaxBalls(2);

        waffle.pack();
        waffle.checkCrispiness();
        waffle.fillTipWithChocolate();
        waffle.canFitBalls(2);

        System.out.println("\nЭконом - сегмент");
        IceCreamFactory economyFactory = new EconomyFactory();
        IceCream economyIceCream = economyFactory.createIceCream();
        Package economyPackage = economyFactory.createPackage();

        FruitPopsicle popsicle = (FruitPopsicle) economyIceCream;
        popsicle.setFlavor("Клубника и мята");
        popsicle.setPrice(75.0);
        popsicle.setWeightGrams(85);

        popsicle.setJuicePercent(40);
        popsicle.setHasFilling(true);
        popsicle.setSugarGrams(7.5);

        popsicle.printBasicInfo();
        popsicle.prepare();

        popsicle.evaluateForKids();
        popsicle.revealFillingSurprise();
        System.out.println("Доля сахара от веса порции: " + popsicle.calculateSugarSharePercent() + "%");

        PlasticPackage plasticPackage = (PlasticPackage) economyPackage;
        plasticPackage.setFilmThicknessMicrons(38);
        plasticPackage.setRecyclable(true);
        plasticPackage.setHasTearNotch(true);

        plasticPackage.pack();
        plasticPackage.checkEasyOpen();
        plasticPackage.printEcoStatus();
        System.out.println("Подходит для транспортировки: " + plasticPackage.isDurableForTransport());
    }
}