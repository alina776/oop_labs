package factory;

import model.IceCream;
import model.Plombir;
import model.Waffle;
import model.Package;

public class StandardFactory implements IceCreamFactory{

    @Override
    public IceCream createIceCream(){
        return new Plombir();
    }

    @Override 
    public Package createPackage(){
        return new Waffle();
    }
}