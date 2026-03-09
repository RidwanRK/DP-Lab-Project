package factory.car;

public class CarFactoryProducer {
    public static CarFactory getFactory(String category) {
        if (category.equalsIgnoreCase("Coupe")) {
            System.out.println("Selected Coupe Factory");
            return new CoupeFactory();
        } else if (category.equalsIgnoreCase("Roadster")) {
            System.out.println("Selected Roadster Factory");
            return new RoadsterFactory();
        }
        return null;
    }
}
