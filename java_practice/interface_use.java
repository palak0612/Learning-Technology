package java_practice;

interface developer {
   void code();
}
class laptop implements developer{
  public void code(){
    System.out.println("code, complement, run");
  }
}

class desktop implements developer{
  public void code(){
    System.out.println("run fast");
  }
}
class develop{
  public void devApp(developer lap){
    lap.code();
  }
}
public class interface_use {
  public static void main(String args[]){
  developer lap = new laptop();
  developer desk = new desktop();
  develop palak = new develop();
  palak.devApp(lap);

  }
}
