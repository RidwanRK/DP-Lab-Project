package model.car;

public class ToyotaGR86 extends Car {
    public ToyotaGR86() {
        this.model = "Toyota GR86";
        this.category = "Coupe";
    }
    
    @Override
    public void carInfo() {
        System.out.println("===== Car Information =====");
        System.out.println("Model: " + model);
        System.out.println("Category: " + category);
        System.out.println("Type: Japanese Sports Car");
        System.out.println("Description: Lightweight and agile sports coupe");
        if (engine != null) {
            System.out.println("Engine: " + engine.getType());
        }
        if (turbocharger != null) {
            System.out.println("Turbocharger: " + turbocharger.getType());
        }
        System.out.println("===========================");
    }
}
