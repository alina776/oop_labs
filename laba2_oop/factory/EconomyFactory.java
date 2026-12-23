package factory;

import model.IceCream;
import model.FruitPopsicle;
import model.PlasticPackage;
import model.Package;


public class EconomyFactory implements IceCreamFactory{


    @Override 
    public IceCream createIceCream(){
        return new FruitPopsicle();
    }

    @Override
    public Package createPackage(){
        return new PlasticPackage();
    }
}


