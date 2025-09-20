package Polymorphism.override;

public class Num {
    int num;
   public Num(int num){
        this.num=num;
    } 
    @Override
    public String toString(){
        return "Num={" + 
        "Nums="+ num +
        '}';
    }
    public static void main(String[] args) {
         Num num=new Num(50);
         System.out.println(num);
    }
}
