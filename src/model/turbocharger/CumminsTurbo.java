package model.turbocharger;

public class CumminsTurbo implements Turbocharger {
    @Override
    public void boost() {
        System.out.println("Cummins Turbocharger providing powerful boost!");
    }
    
    @Override
    public String getType() {
        return "Cummins";
    }
}
