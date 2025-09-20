package Inheritence.BoxExample;

public class Boxweight extends Box{
        double weight;
        Boxweight(){
            this.weight=40;
        }
    Boxweight(Boxweight other){
        super(other);
        System.out.println(other);    
    }
    Boxweight(double value,double weight){
        super();
        this.l=l;

    }
    Boxweight(double h,double l,double w,double weight){
        super(h,l,w);
        this.weight=weight;
}

}
