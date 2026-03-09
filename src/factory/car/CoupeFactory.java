package factory.car;

import model.car.Car;
import model.car.ToyotaGR86;
import model.car.SubaruBRZ;

public class CoupeFactory implements CarFactory {
    @Override
    public Car createCar(String carType) {
        if (carType.equalsIgnoreCase("ToyotaGR86")) {
            System.out.println("Creating Toyota GR86 Coupe...");
            return new ToyotaGR86();
        } else if (carType.equalsIgnoreCase("SubaruBRZ")) {
            System.out.println("Creating Subaru BRZ Coupe...");
            return new SubaruBRZ();
        }
        return null;
    }
}
