public class Innerclass {

    static class one {
         String name;
        public one(String name){       
             this.name=name;//we cannot create this for in the static that's why we here to create the  inside one class
        }
    }
    public static void main(String[] args) {
        one obj1=new one("simbu");
        one obj2=new one("amil");
        System.out.println(obj1.name);
        System.out.println(obj2.name);
    }
}