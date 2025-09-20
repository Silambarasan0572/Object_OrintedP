 class str {
    static String name;
    public str(String name){
        str.name=name;
    }  
} 
public class outterclass {
   public static void main(String[] args) {
    str obj1=new str("str");
    str obj2=new str("ss");

    System.out.println(obj1.name);
    System.out.println(obj2.name);

   } 
}
