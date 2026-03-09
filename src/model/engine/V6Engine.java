package model.engine;

public class V6Engine implements Engine {
    @Override
    public void start() {
        System.out.println("V6 Engine started with a smooth roar!");
    }
    
    @Override
    public void accelerate() {
        System.out.println("V6 Engine accelerating steadily!");
    }
    
    @Override
    public String getType() {
        return "V6";
    }
}
