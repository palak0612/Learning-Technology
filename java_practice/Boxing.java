package java_practice;

public class Boxing {
  public static void main(String[] args) {
    int num = 7;
    Integer num1 = num; // autoboxing
    int num2 = num1.intValue(); // auto-unboxing
    System.out.println(num2);

    String str = "12";

    int num3 = Integer.parseInt(str); // converts string to integer
    System.out.println(num3*2);
  }
}
