package decorator;

import model.car.Car;

public class ResonacNOS extends CarDecorator {
    public ResonacNOS(Car car) {
        super(car);
        System.out.println("Installing Resonac NOS system...");
    }
    
    @Override
    public void accelerate() {
        decoratedCar.accelerate();
        applyNOS();
    }
    
    public void applyNOS() {
        System.out.println(">>> RESONAC NOS ACTIVATED! <<<");
        System.out.println("Massive speed boost engaged!");
        System.out.println("Car is flying down the track!");
    }
    
    @Override
    public void carInfo() {
        decoratedCar.carInfo();
        System.out.println("[UPGRADE] Resonac NOS System Installed");
    }
}
