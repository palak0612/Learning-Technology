package java_practice;
import java.util.*;
public class exceptions {
     public static void main(String[] args) {
      int i = 0;
      int j = 0;
      try{
        j = 18/i;
      }
      catch(Exception e){
        System.out.println("something went wrong");
      }

      System.out.print(j);
      System.out.print("bye");
    }
}
