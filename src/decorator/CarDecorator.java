package decorator;

import model.car.Car;

public abstract class CarDecorator extends Car {
    protected Car decoratedCar;
    
    public CarDecorator(Car car) {
        this.decoratedCar = car;
        this.model = car.getModel();
        this.category = car.getCategory();
        this.engine = car.getEngine();
        this.turbocharger = car.getTurbocharger();
    }
    
    @Override
    public void carInfo() {
        decoratedCar.carInfo();
    }
    
    @Override
    public void start() {
        decoratedCar.start();
    }
    
    @Override
    public void stop() {
        decoratedCar.stop();
    }
    
    @Override
    public void accelerate() {
        decoratedCar.accelerate();
    }
}
