package model.track;

public abstract class Track {
    protected String name;
    protected String country;
    protected String type;
    
    public abstract void trackInfo();
    public abstract void startLine();
    public abstract void finishLine();
    
    public String getName() {
        return name;
    }
    
    public String getCountry() {
        return country;
    }
}
