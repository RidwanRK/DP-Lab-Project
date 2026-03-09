package model.track;

public class CircuitDeSpaFrancorchamps extends Track {
    public CircuitDeSpaFrancorchamps() {
        this.name = "Circuit de Spa-Francorchamps";
        this.country = "Germany";
        this.type = "Grand Prix Circuit";
    }
    
    @Override
    public void trackInfo() {
        System.out.println("===== Track Information =====");
        System.out.println("Track: " + name);
        System.out.println("Country: " + country);
        System.out.println("Type: " + type);
        System.out.println("Description: Historic European racing circuit");
        System.out.println("=============================");
    }
    
    @Override
    public void startLine() {
        System.out.println("Positioned at the starting line of " + name);
    }
    
    @Override
    public void finishLine() {
        System.out.println("Crossed the finish line at " + name + "!");
    }
}
