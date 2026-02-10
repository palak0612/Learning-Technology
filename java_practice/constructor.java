package java_practice;

// if we want to execute only one constructor at a time

// class A{
//   public A(){
//     super();
//     System.out.println("in a");
//   }
//    public A(int n){
//     super();
//     System.out.println("in a int");
//   }
// }
// class B extends A{
//   public B(){
//     super();
//     System.out.println("in b");
//   }
//   public B(int n){
//     super(n);
//     System.out.println("in b int"); // parametrised constructor  
//   }
// }
// public class constructor {
//   public static void main(String[] args) {
//     B obj = new B(5); 
//   }
// }

// if you want that both the constructor of b work together.
class A{
  public A(){
    super();
    System.out.println("in a");
  }
   public A(int n){
    super();
    System.out.println("in a int");
  }
}
class B extends A{
  public B(){
    super();
    System.out.println("in b");
  }
  public B(int n){
    this();
    System.out.println("in b int"); // parametrised constructor  
  }
}
public class constructor {
  public static void main(String[] args) {
    B obj = new B(5); 
  }
}
