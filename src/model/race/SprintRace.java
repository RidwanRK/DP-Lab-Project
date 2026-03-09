package model.race;

import model.car.Car;
import model.track.Track;

public class SprintRace extends Race {
    public SprintRace(Car car, Track track) {
        super(car, track);
        System.out.println("Preparing for SPRINT RACE");
        System.out.println("Type: Linear track - Start to Finish");
    }
    
    @Override
    protected String getRaceType() {
        return "Sprint";
    }
    
    @Override
    protected void finishLine(Track track) {
        System.out.println("Reaching the end of the track...");
        track.finishLine();
        System.out.println("Sprint race completed!");
    }
}
