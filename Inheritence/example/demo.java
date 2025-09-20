package Inheritence.example;

class demo1 {
public void add(){
    System.out.println("hi");
}
}
class demo2 extends demo1{ 
public void add(){
System.out.println("hello");   
}
}
public class demo extends demo2{
    public void add(){
        System.out.println("hello world");
    }

    public static void main(String[] args) {
        demo1 ans= new demo();
        ans.add();
    }
}