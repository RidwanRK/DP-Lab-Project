package factory.car;

import model.car.Car;
import model.car.PorscheBoxster;
import model.car.Ferrari812;

public class RoadsterFactory implements CarFactory {
    @Override
    public Car createCar(String carType) {
        if (carType.equalsIgnoreCase("PorscheBoxster")) {
            System.out.println("Creating Porsche Boxster Roadster...");
            return new PorscheBoxster();
        } else if (carType.equalsIgnoreCase("Ferrari812")) {
            System.out.println("Creating Ferrari 812 Roadster...");
            return new Ferrari812();
        }
        return null;
    }
}
