package factory.car;

import model.car.Car;

public interface CarFactory {
    Car createCar(String carType);
}
