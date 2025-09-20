package interfaces;

public class Nicecar {
   private Engine engine;
   private Media player=new CDP_player();

   Nicecar(){
    engine=new Car();
   }
   Nicecar (Engine engine){
        this.engine=engine;
   }
   public void start(){
    engine.start();
   }
   public void stop(){
    engine.stop();
   }
   public void acc(){
    engine.acc();
   }
   public void stopMusic(){
    player.stop();
   }
   public void startMusic(){
        player.start();
   }
   public void upgrade(){
    this.engine=new Eletricalengine();
   }
}
