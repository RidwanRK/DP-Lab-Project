package factory.engine;

import model.engine.Engine;
import model.engine.V6Engine;
import model.engine.V8Engine;
import model.engine.V12Engine;

public class EngineFactory {
    public static Engine createEngine(int choice) {
        switch (choice) {
            case 1:
                return new V6Engine();
            case 2:
                return new V8Engine();
            case 3:
                return new V12Engine();
            default:
                return new V6Engine();
        }
    }
}
