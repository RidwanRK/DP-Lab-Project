package model.car;

public class Ferrari812 extends Car {
    public Ferrari812() {
        this.model = "Ferrari 812";
        this.category = "Roadster";
    }
    
    @Override
    public void carInfo() {
        System.out.println("===== Car Information =====");
        System.out.println("Model: " + model);
        System.out.println("Category: " + category);
        System.out.println("Type: Italian Supercar");
        System.out.println("Description: High-performance V12 grand tourer");
        if (engine != null) {
            System.out.println("Engine: " + engine.getType());
        }
        if (turbocharger != null) {
            System.out.println("Turbocharger: " + turbocharger.getType());
        }
        System.out.println("===========================");
    }
}
