package model.track;

public class BlueMoonBaySpeedway extends Track {
    public BlueMoonBaySpeedway() {
        this.name = "Blue Moon Bay Speedway";
        this.country = "USA";
        this.type = "Oval Speedway";
    }
    
    @Override
    public void trackInfo() {
        System.out.println("===== Track Information =====");
        System.out.println("Track: " + name);
        System.out.println("Country: " + country);
        System.out.println("Type: " + type);
        System.out.println("Description: High-speed oval track");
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
