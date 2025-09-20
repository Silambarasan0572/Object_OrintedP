package Abstraction.method1bs;

public class Son extends Parents{


     public Son(int age){
            super(age);
            
      }
       @Override
       void cereer(){
        System.out.println("I become a billionaire");
       } 
       @Override
       void parent() {
           System.out.println("I love cars");
       }

}
