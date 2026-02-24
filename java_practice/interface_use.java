package java_practice;

// interface developer {
//    void code();
// }
// class laptop implements developer{
//   public void code(){
//     System.out.println("code, complement, run");
//   }
// }

// class desktop implements developer{
//   public void code(){
//     System.out.println("run fast");
//   }
// }
// class develop{
//   public void devApp(developer lap){
//     lap.code();
//   }
// }
// public class interface_use {
//   public static void main(String args[]){
//   developer lap = new laptop();
//   developer desk = new desktop();
//   develop palak = new develop();
//   palak.devApp(lap);

//   }

interface here{
   int age = 44; // final & static
   String area = "Pune";
   void show();
   void config();
} 
interface X{
  void run();
}
class there implements here,X{ // any function in interface which extends its code must be specified in the extended one.
   public void show(){
    System.out.println("in show");
   }
   public void config(){
    System.out.println("in config");
   }
   public void run(){
    System.out.println("in run");
   }
}

public class interface_use {
  public static void main(String args[]){
  here obj;
  obj = new there();
  obj.show();
  obj.config();
  System.out.println(here.area);

  }
}
