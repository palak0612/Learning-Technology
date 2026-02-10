package java_practice;

class CheckShow{
  public CheckShow(){
    System.out.println("object created");
  }
  public void show(){
    System.out.println("in A show");
  }
}
public class show {
  public static void main(String[] args) {
   CheckShow obj = new CheckShow();
   obj.show();
  }
}
