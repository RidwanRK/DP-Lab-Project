package decorator;

import model.car.Car;

public class SemaNOS extends CarDecorator {
    public SemaNOS(Car car) {
        super(car);
        System.out.println("Installing Sema NOS system...");
    }
    
    @Override
    public void accelerate() {
        decoratedCar.accelerate();
        applyNOS();
    }
    
    public void applyNOS() {
        System.out.println(">>> SEMA NOS ACTIVATED! <<<");
        System.out.println("Incredible acceleration boost!");
        System.out.println("Leaving competitors in the dust!");
    }
    
    @Override
    public void carInfo() {
        decoratedCar.carInfo();
        System.out.println("[UPGRADE] Sema NOS System Installed");
    }
}
