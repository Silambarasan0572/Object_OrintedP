package interfaces;

public class Car implements Engine, Breake{

    @Override
    public void breake() {
        System.out.println("I have the normal break");
    }
    @Override
   public void start(){
        System.out.println("I hava the quick start");
   }
   @Override
   public void stop(){
    System.out.println("I hava the quick ABSstop ");
    
   }
   @Override
   public void acc(){
    System.out.println("I hava the quick accelerate");
   }

}
