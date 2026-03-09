package java_practice;

sealed class A extends Thread implements Cloneable permits B,C {

}
sealed class B extends A permits D{

}
final class C extends A{

}
class D{
   
}
public class sealedd {
   
}
