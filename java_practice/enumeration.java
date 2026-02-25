package java_practice;

enum Status{
  failed, running , pending, success;
}
public class enumeration {
  public static void main(String[] args) {
    int i = 5;
    Status s = Status.success;
    Status[] s1 = Status.values();
    System.out.println(s.ordinal());
    for(Status s2 : s1){
      System.out.println(s + " " + s.ordinal());
    }
  }
}
