package Polymorphism.over_loading;

public class over_loading {
     int sum(int a,int b){
        return a+b;
    }
    int sum(int a,int b,int c){
        return a+b+c;
    }

    public static void main(String[] args) {
        over_loading oLoading=new over_loading();
      int asn=oLoading.sum(20, 80,40);
      System.out.println("over loading is : "+asn);

    }
}
