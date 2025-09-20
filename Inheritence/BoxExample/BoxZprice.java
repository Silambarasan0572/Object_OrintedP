package Inheritence.BoxExample;

import Static_Basic.this_in_static;

public class BoxZprice extends Boxweight{
    double price;
    BoxZprice(){
        this.price=1000;
    }
    BoxZprice(BoxZprice other){
        super();
        System.out.println(other);
    }
    BoxZprice(double h,double l,double w,double weight,double price){
        super(h,l,w,weight);
        this.price=price;
    }
    BoxZprice(double value,double weight){
        super(value,weight);
    }
    

}
