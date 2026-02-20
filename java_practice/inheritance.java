package java_practice;
class first {
   public void show() {
      System.out.println("in show");
   }
   public void config(){
      System.out.println("in palak");
   }
}

class second extends first {
   public void show(){ // over riding 
    System.out.println("inside inheritance");
   }
}

public class inheritance {
  
   public static void main(String args[]) {
      second obj = new second();
      obj.show();
   }
}

// package is the folder in which a particular class is made... in order to use that class in another folder --> import packageName.Classname

// if want to access an object outside the package always make it public


public void add(){ // can b used in same class 
  private int marks;
  int price; // default can b accessed in same class and package
  protected String age = "cute";



}