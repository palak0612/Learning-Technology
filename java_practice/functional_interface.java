package java_practice;
@FunctionalInterface
interface I{
  void showMethod();
}
// class B implements A{
//   public void show(){
//     System.out.println("in b");
//   }
// }
public class functional_interface {
  public static void main(String[] args) {
  // I obj = new I(){
  //   public void showMethod(){
  //     System.out.println("in show");
  //   }
  // };

  I obj = () -> 
  {
     System.out.print("in J");
  };
  obj.showMethod();
}
}
