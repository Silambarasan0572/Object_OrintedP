package Inheritence;

public class Human {//it's a parants class
    int highet;
    int w;
    int d;
    Human(){
        this.highet=6;
        this.w=48;
        this.d=65;
    }
    //cube
    Human(int value){
        this.highet=4;
        this.d=65;
        this.w=54;
    }
    Human( int highet,int w, int d){
            highet=7;
            w=65;
            d=90;
    }
    Human(Human one){
        System.out.println("Amil meassurement !");
    }
}
