package model.car;

import model.engine.Engine;
import model.turbocharger.Turbocharger;

public abstract class Car {
    protected Engine engine;
    protected Turbocharger turbocharger;
    protected String model;
    protected String category;
    
    public void setEngine(Engine engine) {
        this.engine = engine;
        System.out.println("Engine changed to " + engine.getType());
    }
    
    public void setTurbocharger(Turbocharger turbocharger) {
        this.turbocharger = turbocharger;
        System.out.println("Turbocharger changed to " + turbocharger.getType());
    }
    
    public void start() {
        System.out.println("Starting " + model + "...");
        if (engine != null) {
            engine.start();
        }
    }
    
    public void stop() {
        System.out.println("Stopping " + model + "...");
        System.out.println(model + " has stopped.");
    }
    
    public void accelerate() {
        System.out.println(model + " is accelerating!");
        if (engine != null) {
            engine.accelerate();
        }
        if (turbocharger != null) {
            turbocharger.boost();
        }
    }
    
    public abstract void carInfo();
    
    public String getModel() {
        return model;
    }
    
    public String getCategory() {
        return category;
    }
    
    public Engine getEngine() {
        return engine;
    }
    
    public Turbocharger getTurbocharger() {
        return turbocharger;
    }
}
