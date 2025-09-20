package Practies;

 class Student {
        int ro;
        int di;
        String name;
        String password;
        public EX(int di,int ro,String name,String password){
                this.di=2;
                this.ro=123456;
                this.name="str";
                this.password="0572";
        }
        public static void main(String[] args) {
            Student one=new Student();
            System.out.println(one.password);
        }
    
}
