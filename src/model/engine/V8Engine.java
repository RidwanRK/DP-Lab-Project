package model.engine;

public class V8Engine implements Engine {
    @Override
    public void start() {
        System.out.println("V8 Engine started with a powerful rumble!");
    }
    
    @Override
    public void accelerate() {
        System.out.println("V8 Engine accelerating with high torque!");
    }
    
    @Override
    public String getType() {
        return "V8";
    }
}
