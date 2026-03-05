package java_practice;
import java.util.*;
class A{
public void show(){
  try{
    Class.forName("Calc");
  }
  catch(ClassNotFoundException e){
       System.out.print("not able to find the class" + e);
  }
}
}
public class exceptions {

      static{
    System.out.println("class loaded");
    }
     public static void main(String[] args) {
      int i = 0;
      int j = 0;
      try{
        j = 18/i;
      }
      // catch(Exception e){
      //   System.out.println("something went wrong");
      // }

      //to handle exception give some value

      catch(Exception e){
        j = 18/1;
        System.out.println("thats default output");
      }

      System.out.print(j);
      System.out.print("bye");
    }
}
