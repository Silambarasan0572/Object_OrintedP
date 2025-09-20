package interfaces;

public class Eletricalengine implements Engine{
    @Override
    public void start() {
        System.out.println("i want to start the ECengine");
    }
    @Override
    public void stop() {
        System.out.println("i want to stop the  ECengine");
    }
    @Override
    public void acc() {
        System.out.println("i want to accelerate the ECengine");
    }
}
