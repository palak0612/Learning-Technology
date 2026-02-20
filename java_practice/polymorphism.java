package java_practice;

// poly - many -> morphism - behaviour (behaves different in different situations)

class As{
  public void show(){
    System.out.println("in A");
  }
}

class Bs extends As{
  public void show1(){
    System.out.println("in b");
  }
}
public class polymorphism {
   public static void main(String[] args) {
    As obj = (As) new Bs(); //upcasting
    obj.show();
 
    Bs obj1 = (Bs) obj; //downcasting
    obj1.show1();
   }
}
