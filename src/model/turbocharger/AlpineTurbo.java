package model.turbocharger;

public class AlpineTurbo implements Turbocharger {
    @Override
    public void boost() {
        System.out.println("Alpine Turbocharger providing smooth boost!");
    }
    
    @Override
    public String getType() {
        return "Alpine";
    }
}
