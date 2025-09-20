package interfaces.Nested_interface;

public class A {
    public interface InnerA {
        boolean isNum(int num);    
    }

}
class B implements A.InnerA {

    @Override
    public boolean isNum(int num) {
        if (num%2==0) {
            return true;
        }
       return false;
    }
    
}