package java_practice;
class counter{
  int count;
  public synchronized void increement(){ //  synchronized  ensures that only one thread works at one time.
    count++;
  }
}
public class joins {
  public static void main(String[] args) throws InterruptedException {
    counter c = new counter();
    Runnable obj1 = () -> 
    {
      for (int i = 0; i < 7000; i++) {
      c.increement();
    }
    };
    Runnable  obj2 = () ->
    {
      for (int i = 0; i < 7000; i++) {
      c.increement();
    }
    }; 
    Thread t1 = new Thread(obj1);
    Thread t2 = new Thread(obj2);
    t1.start();
    t2.start();

    t1.join();
    t2.join();
    System.out.println(c.count);
  }
}
