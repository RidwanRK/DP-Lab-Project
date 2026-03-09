package model.car;

public class PorscheBoxster extends Car {
    public PorscheBoxster() {
        this.model = "Porsche Boxster";
        this.category = "Roadster";
    }
    
    @Override
    public void carInfo() {
        System.out.println("===== Car Information =====");
        System.out.println("Model: " + model);
        System.out.println("Category: " + category);
        System.out.println("Type: German Luxury Roadster");
        System.out.println("Description: Mid-engine convertible sports car");
        if (engine != null) {
            System.out.println("Engine: " + engine.getType());
        }
        if (turbocharger != null) {
            System.out.println("Turbocharger: " + turbocharger.getType());
        }
        System.out.println("===========================");
    }
}
