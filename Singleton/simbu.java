package Singleton;

public class simbu {
    private simbu(){

    }
     private static simbu instance ;
        public static simbu getInstance(){
                //check whether 1 obj only  is created or not 
                if (instance==null) {
                    instance=new simbu();
                }
                return instance;
        }
        

}
