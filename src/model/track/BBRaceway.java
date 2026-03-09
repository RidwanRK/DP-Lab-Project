package model.track;

public class BBRaceway extends Track {
    public BBRaceway() {
        this.name = "BB Raceway";
        this.country = "Japan";
        this.type = "Circuit Track";
    }
    
    @Override
    public void trackInfo() {
        System.out.println("===== Track Information =====");
        System.out.println("Track: " + name);
        System.out.println("Country: " + country);
        System.out.println("Type: " + type);
        System.out.println("Description: Technical Japanese racing circuit");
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
