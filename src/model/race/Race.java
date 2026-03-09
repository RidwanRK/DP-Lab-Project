package model.race;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.Scanner;
import model.car.Car;
import model.track.Track;
import decorator.ResonacNOS;
import decorator.SemaNOS;

public abstract class Race {
    protected Car car;
    protected Track track;
    protected Scanner scanner = new Scanner(System.in);
    
    public Race(Car car, Track track) {
        this.car = car;
        this.track = track;
    }
    
    public final void race() {
        car.carInfo();
        System.out.println();
        
        track.trackInfo();
        System.out.println();
        
        startCar(car);
        System.out.println();
        
        startLine(track);
        System.out.println();
        
        accelerateCar(car);
        System.out.println();
        
        Car nosEnabledCar = pitStop(car);
        System.out.println();
        
        if (nosEnabledCar != car) {
            applyNos(nosEnabledCar);
            car = nosEnabledCar;
            System.out.println();
        }
        
        finishLine(track);
        System.out.println();
        
        stopCar(car);
        System.out.println();
        
        lapTime();
    }
    
    protected void startCar(Car car) {
        car.start();
    }
    
    protected void startLine(Track track) {
        track.startLine();
        System.out.println("3... 2... 1... GO!");
    }
    
    protected void accelerateCar(Car car) {
        car.accelerate();
    }
    
    protected Car pitStop(Car car) {
        System.out.println("--- PIT STOP AVAILABLE ---");
        System.out.println("Do you want to install NOS? (1: Resonac, 2: Sema, 0: Skip)");
        System.out.print("Enter choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        if (choice == 1) {
            return new ResonacNOS(car);
        } else if (choice == 2) {
            return new SemaNOS(car);
        } else {
            System.out.println("Skipping NOS installation. Continuing with standard setup.");
            return car;
        }
    }
    
    protected void applyNos(Car car) {
        System.out.println("Applying NOS boost...");
        car.accelerate();
    }
    
    protected void finishLine(Track track) {
        track.finishLine();
    }
    
    protected void stopCar(Car car) {
        car.stop();
    }
    
    protected void lapTime() {
        Random random = new Random();
        int totalSeconds = 60 + random.nextInt(120);
        
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        String timeString = String.format("%02d:%02d:%02d", hours, minutes, seconds);
        
        System.out.println("===== RACE COMPLETE =====");
        System.out.println("Final Lap Time: " + timeString);
        System.out.println("=========================");
    }
    

    protected abstract String getRaceType();
}
