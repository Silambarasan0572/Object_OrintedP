package Singleton;
import Encapsulation.Access;

public class Diff_pkg_en extends Access{

    public Diff_pkg_en(int n,String name){
        super(n,name);
    }
    public static void main(String[] args) {

        Diff_pkg_en encap=new Diff_pkg_en(25, "silambarasan");
        int ans=encap.n;
    }
   
}
