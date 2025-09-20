package Inheritence.BoxExample;

public class Box {
    double h;
    double l;
    double w;
    Box(){
        this.h=122;
        this.l=40;
        this.w=100;
    }
    Box(double value){
        this.l=40;
        this.w=90;
    }
    Box(double h,double l,double w){
        this.h=h;
        this.l=l;
        this.w=w;
    }
    Box(Box newone){
        this.h=newone.h;
        this.l=newone.l;
        this.w=newone.w;
    }
}
