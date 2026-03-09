package factory.turbocharger;

import model.turbocharger.Turbocharger;
import model.turbocharger.AlpineTurbo;
import model.turbocharger.CumminsTurbo;
import model.turbocharger.HoneywellTurbo;

public class TurbochargerFactory {
    public static Turbocharger createTurbocharger(int choice) {
        switch (choice) {
            case 1:
                return new AlpineTurbo();
            case 2:
                return new CumminsTurbo();
            case 3:
                return new HoneywellTurbo();
            default:
                return new AlpineTurbo();
        }
    }
}
