package Generics;

import java.util.ArrayList;
import java.util.Arrays;

public class demoGenerics <ss,sk>{

    private ss[]num;
    private sk[]str;
    private int predefine=10;
    private int  size=0;
    demoGenerics(){
        this.num=(ss[])new Object[predefine];
        this.str=(sk[])new Object[predefine];

    }
    public void add(ss n,sk st){
            if (isfull()) {
                resize();
            }
            num[size]=n;
            str[size]=st;
            size++;




    }
   private boolean isfull(){
           return size==num.length;
   }
   private void resize(){
            ss []temp=(ss[]) new Object[num.length*2];
            for(int i=0;i<=14;i++){
                temp[i]=num[i];
            }
            num=temp;

   }
  public ss remove(){
    return num[--size];
   }
  public ss get(int index){
    return num[index];
   }
  public int size(){
    return size();
   }
   public ss set(int index,ss value){
    return num[index]=value;
   }
   @Override
   public String toString() {
       
       return "demoGenerics{"+"num="
       +Arrays.toString(num)+
       ",size="+size+'}'+Arrays.toString(str);
   }
   public static void main(String[] args) {
    
        demoGenerics<Integer,String> list =new demoGenerics();
        for(int i=0;i<=4;i++){
            list.add(2*i,"king");
        }
        // System.out.println(list.get(2));
        System.out.println(list);
   }
}
