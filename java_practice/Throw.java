package java_practice;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Throw {
   public static void main(String args[]) throws IOException{
         System.out.println("enter a number: ");
         //int num = System.in.read(); this returns ascii values of the taken input
         InputStreamReader in = new InputStreamReader(System.in); // how to take input in java
         BufferedReader bf = new BufferedReader(in);
         int num = Integer.parseInt(bf.readLine());
        System.out.println(num);
        bf.close();
   }
}
