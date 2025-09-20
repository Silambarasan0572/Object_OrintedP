package Inheritence.calculater;

public class calculate {
    double a;
    double b;
    double c;
    double d;
    calculate(double a,double b){
        this.a=10.0;
        this.b=30.0+a;
        System.out.println(b);
    }
    calculate(double a,double b,double c,double d){
        this.a=20.0;
        this.b=50.0;
        this.c=50.0+b+a-(b);
        this.d=c;
        System.out.println(d);
    }
    calculate(){
       this.a=a*b;

    }
    calculate(calculate two){
         this.d=two.a/b;
    }
}
