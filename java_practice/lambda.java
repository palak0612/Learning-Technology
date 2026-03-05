package java_practice;
class innerThread implements Runnable{ 
  public void run() {
    for (int i = 0; i < 7; i++) {
      System.out.println("hi");
    }
  }
}

class outerThread implements Runnable{
  public void run() {
    for (int i = 0; i < 7; i++) {
      System.out.println("hello");
    } 
  }
}

public class lambda {
  public static void main(String[] args) {
    Runnable obj1 = () -> 
    {
      for (int i = 0; i < 7; i++) {
      System.out.println("hi");
    }
    };
    Runnable  obj2 = () ->
    {
      for (int i = 0; i < 7; i++) {
      System.out.println("hello");
    }
    }; 
    Thread t1 = new Thread(obj1);
    Thread t2 = new Thread(obj2);
    t1.start();
    t2.start(); 
  }
}
