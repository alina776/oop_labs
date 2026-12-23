package factory;

import model.IceCream;
import model.Package;

public interface IceCreamFactory{
    IceCream createIceCream();
    Package createPackage();
}
