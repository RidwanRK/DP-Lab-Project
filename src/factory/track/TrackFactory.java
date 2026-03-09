package factory.track;

import model.track.Track;
import model.track.BlueMoonBaySpeedway;
import model.track.BBRaceway;
import model.track.CircuitDeSpaFrancorchamps;

public class TrackFactory {
    public static Track createTrack(int choice) {
        switch (choice) {
            case 1:
                System.out.println("Creating Blue Moon Bay Speedway track...");
                return new BlueMoonBaySpeedway();
            case 2:
                System.out.println("Creating BB Raceway track...");
                return new BBRaceway();
            case 3:
                System.out.println("Creating Circuit de Spa-Francorchamps track...");
                return new CircuitDeSpaFrancorchamps();
            default:
                return new BlueMoonBaySpeedway();
        }
    }
}
