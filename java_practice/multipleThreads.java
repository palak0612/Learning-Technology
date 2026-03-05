package java_practice;
// when we want to run two methods parallely
class innerThread extends Thread{ //now this class has become thread
  public void run() {
    for (int i = 0; i < 7; i++) {
      System.out.println("hi");
    }
  }
}
// in every thread you need to have a run method
class outerThread  extends Thread{
  public void run() {
    for (int i = 0; i < 7; i++) {
      System.out.println("hello");
    }
  }
}

public class multipleThreads {
  public static void main(String[] args) {
    innerThread obj1 = new innerThread();
    outerThread  obj2 = new outerThread();
    // obj1.show();
    // obj2.show();  
     // thread priority
     obj2.setPriority(Thread.MAX_PRIORITY); //jst sugeesting priority
    //  System.out.println(obj1.getPriority());
    obj1.start();
    obj2.start(); //schedules this thread to begin execution
  }
}
