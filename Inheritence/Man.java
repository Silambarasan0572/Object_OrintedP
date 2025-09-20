package Inheritence;

import Singleton.simbu;

public class Man {   //it's a main class of parant class and child class
    public static void main(String[] args) {
        // Human Human=new Human();
        // Human Human2=new Human(Human);
        // System.out.println("H "+Human.highet+"W "+Human.w+"D"+Human.d);
        Human3 parson=new Human3(6,54,80,"simbu",216);
        System.out.println(parson.name);

        //we can using for parant class parperities
        Human ref=new Human3(5, 70, 60, "amil", 215);
        System.out.println(ref.d);
    }
}
