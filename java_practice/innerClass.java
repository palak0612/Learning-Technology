package java_practice;
// anonymous inner class - An anonymous inner class in Java is a class without a name that is declared and instantiated in a single expression.
// It is usually used when you need to override a method only once.
class outer{
  public void show(){
    System.out.println("in show");
  }
}

// use both inner and abstract class
abstract class outer1{
  public abstract void show2(); //if want to implement the abstract class only once then use anonymous inner class
}
public class innerClass {
  public static void main(String[] args) {
    outer obj = new outer(){
      public void show(){
        System.out.println("in new show");
      }
    };

    outer1 obj1 = new outer1(){
        public void show2(){
          System.out.println("i m in show2");
        }
    };
    obj.show();
    obj1.show2();
  }
}
