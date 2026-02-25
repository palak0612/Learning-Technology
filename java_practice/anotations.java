package java_practice;

class Ano{
  public void showTheDetails(){
    System.out.println("in A show");
  }
}
class Bno extends Ano{
  public static Bno objectAno;

  @Override
  public void showTheDetails(){
    System.out.println("in b");
  }
}
public class anotations {
    public static void main(String[] args) {
      Bno objectAno = new Bno();
      objectAno.showTheDetails();
    }
}
