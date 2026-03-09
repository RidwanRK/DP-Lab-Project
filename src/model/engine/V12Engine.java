package model.engine;

public class V12Engine implements Engine {
    @Override
    public void start() {
        System.out.println("V12 Engine started with a thunderous roar!");
    }
    
    @Override
    public void accelerate() {
        System.out.println("V12 Engine accelerating with extreme power!");
    }
    
    @Override
    public String getType() {
        return "V12";
    }
}
