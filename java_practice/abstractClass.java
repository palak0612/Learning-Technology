package java_practice;


abstract class car{
  public abstract void drive();
  public void playmusic(){
    System.out.println("play music");
  }
}

class wagnR extends car{
  public void drive(){
    System.out.println("Driving");
  }
}
public class abstractClass {
  public static void main(String[] args) {
  car obj = new wagnR();
  obj.drive();
  obj.playmusic(); 
  }
}
