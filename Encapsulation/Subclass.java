package Encapsulation;

public class Subclass extends Access{
    
    public Subclass(int n,String name){
        super(n, name);

    }
    public static void main(String[] args) {
        Subclass obj=new Subclass(34,"str");
       int ans= obj.n;

    }
}
