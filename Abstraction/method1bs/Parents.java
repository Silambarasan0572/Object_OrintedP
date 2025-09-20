package Abstraction.method1bs;

public abstract class Parents {
      int age;

    abstract void cereer();
    abstract void parent();

    final int num;
    
   public Parents(int age){
        this.age=age;
        this.num=33;
    }
    void str(){
        System.out.println("simbu");
    }

    void normal(){
        System.out.println("Normal guy");
    }


}
