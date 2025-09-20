public class Staticblock {
    static int a=5;
    static int b;
    static{
        System.out.println("your ans is : ");
        b=a*4;
    }
    public static void main(String[] args) {
        Staticblock obj=new Staticblock();
        System.out.println(Staticblock.b);
    }
}
