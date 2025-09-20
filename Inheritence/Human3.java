package Inheritence;

public class Human3 extends Human{//it's a child class
    String name="every human have bones is :";
    int Humanbones=216;
    public Human3( int highet,int w, int d,String name,int Humanbones){
        super(highet,w,d);
        this.name=name;
        this.Humanbones=Humanbones;
    }
}
