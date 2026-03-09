package model.turbocharger;

public class HoneywellTurbo implements Turbocharger {
    @Override
    public void boost() {
        System.out.println("Honeywell Turbocharger providing high-performance boost!");
    }
    
    @Override
    public String getType() {
        return "Honeywell";
    }
}
