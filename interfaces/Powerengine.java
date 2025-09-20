package interfaces;

public class Powerengine implements Engine {
    @Override
    public void start() {
        System.out.println("i want to start the Powerengine");
    }
    @Override
    public void stop() {
        System.out.println("i want to stop the  Powerengine");
    }
    @Override
    public void acc() {
        System.out.println("i want to accelerate the Powerengine");
    }
    public Powerengine(){
        
    }
}

