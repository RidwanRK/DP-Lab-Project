import java.util.Scanner;
import singleton.Player;
import factory.car.CarFactory;
import factory.car.CarFactoryProducer;
import factory.engine.EngineFactory;
import factory.turbocharger.TurbochargerFactory;
import factory.track.TrackFactory;
import model.car.Car;
import model.engine.Engine;
import model.turbocharger.Turbocharger;
import model.track.Track;
import model.race.Race;
import model.race.SprintRace;
import model.race.CircuitRace;

public class RacingInIUT {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Welcome to Racing In IUT ===\n");
        
        Player player = Player.getInstance();
        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine();
        player.setName(playerName);
        System.out.println("Welcome, " + player.getName() + "!\n");
        
        System.out.println("Choose Car Category:");
        System.out.println("1. Coupe");
        System.out.println("2. Roadster");
        System.out.print("Enter choice: ");
        int categoryChoice = scanner.nextInt();
        scanner.nextLine();
        
        CarFactory carFactory;
        if (categoryChoice == 1) {
            carFactory = CarFactoryProducer.getFactory("Coupe");
        } else {
            carFactory = CarFactoryProducer.getFactory("Roadster");
        }
        
        System.out.println("\nAvailable Cars:");
        if (categoryChoice == 1) {
            System.out.println("1. Toyota GR86");
            System.out.println("2. Subaru BRZ");
        } else {
            System.out.println("1. Porsche Boxster");
            System.out.println("2. Ferrari 812");
        }
        System.out.print("Enter choice: ");
        int carChoice = scanner.nextInt();
        scanner.nextLine();
        
        String carType = "";
        if (categoryChoice == 1) {
            carType = (carChoice == 1) ? "ToyotaGR86" : "SubaruBRZ";
        } else {
            carType = (carChoice == 1) ? "PorscheBoxster" : "Ferrari812";
        }
        
        Car car = carFactory.createCar(carType);
        
        System.out.println("\nChoose Engine:");
        System.out.println("1. V6");
        System.out.println("2. V8");
        System.out.println("3. V12");
        System.out.print("Enter choice: ");
        int engineChoice = scanner.nextInt();
        scanner.nextLine();
        
        Engine engine = EngineFactory.createEngine(engineChoice);
        car.setEngine(engine);
        
        System.out.println("\nChoose Turbocharger:");
        System.out.println("1. Alpine");
        System.out.println("2. Cummins");
        System.out.println("3. Honeywell");
        System.out.print("Enter choice: ");
        int turboChoice = scanner.nextInt();
        scanner.nextLine();
        
        Turbocharger turbo = TurbochargerFactory.createTurbocharger(turboChoice);
        car.setTurbocharger(turbo);
        
        System.out.println("\nChoose Track:");
        System.out.println("1. Blue Moon Bay Speedway (USA)");
        System.out.println("2. BB Raceway (Japan)");
        System.out.println("3. Circuit de Spa-Francorchamps (Germany)");
        System.out.print("Enter choice: ");
        int trackChoice = scanner.nextInt();
        scanner.nextLine();
        
        Track track = TrackFactory.createTrack(trackChoice);
        
        System.out.println("\nChoose Race Type:");
        System.out.println("1. Sprint");
        System.out.println("2. Circuit");
        System.out.print("Enter choice: ");
        int raceChoice = scanner.nextInt();
        scanner.nextLine();
        
        Race race;
        if (raceChoice == 1) {
            race = new SprintRace(car, track);
        } else {
            race = new CircuitRace(car, track);
        }
        
        System.out.println("\n=================================");
        System.out.println("Starting Race...");
        System.out.println("=================================\n");
        
        race.race();
        
        System.out.println("\n=================================");
        System.out.println("Race finished! Thank you for playing!");
        System.out.println("=================================");
        
        scanner.close();
    }
}
