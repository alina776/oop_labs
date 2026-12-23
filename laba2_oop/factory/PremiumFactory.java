package factory;

import model.IceCream;
import model.Bahroma;
import model.GlassJar;
import model.Package;

public class PremiumFactory implements IceCreamFactory{

    @Override
    public IceCream createIceCream(){
        return new Bahroma();
    }

    @Override 
    public Package createPackage(){
        return new GlassJar();
    }
}