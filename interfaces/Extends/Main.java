package interfaces.Extends;

public class Main implements B{
    @Override
    public void welcome() {
        System.out.println("i grandly welcome to you in my company");
    }
    @Override
    public void thankyou() {
        System.out.println("thankyou for invatting");
    }
    public static void main(String[] args) {
        Main main=new Main();
        B.two();
        main.welcome();
        main.thankyou();
    }
}
