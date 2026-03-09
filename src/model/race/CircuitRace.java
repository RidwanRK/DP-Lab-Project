package model.race;

import model.car.Car;
import model.track.Track;

public class CircuitRace extends Race {
    public CircuitRace(Car car, Track track) {
        super(car, track);
        System.out.println("Preparing for CIRCUIT RACE");
        System.out.println("Type: Circular track - Return to start");
    }
    
    @Override
    protected String getRaceType() {
        return "Circuit";
    }
    
    @Override
    protected void finishLine(Track track) {
        System.out.println("Completing the circuit lap...");
        System.out.println("Returning to the starting point...");
        track.finishLine();
        System.out.println("Circuit race completed!");
    }
}
