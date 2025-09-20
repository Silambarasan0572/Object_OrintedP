package Abstraction.method1bs;

public class Daughter extends Parents{


     public Daughter(int age){
            super(age);
            
        }
        @Override
        void cereer() {
            System.out.println("i am java daveloper");
        }    
        @Override
        void parent() {
            System.out.println("Your become a loyal person");
        }
}