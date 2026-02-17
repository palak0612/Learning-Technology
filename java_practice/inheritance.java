package java_practice;
class first {
   public void show() {
      System.out.println("in show");
   }
}

class second extends first {

}

public class inheritance {
  
   public static void main(String args[]) {
      second obj = new second();
      obj.show();
   }
}
