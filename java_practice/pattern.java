package java_practice;

public class pattern {
  public static void main(String[] args) {
    // int n = 2;
    // for(int i = 1; i <= 9; i++){
    // System.out.println(2*i); //2 table
    // }

    // int[] arr = {2,4,5,6,7,8,9};
    // for(int i = 0; i < arr.length; i++){
    // if(arr[i] % 2 == 0 && i % 2 == 0){
    // System.out.println(arr[i]);
    // }
    // }

    // String name = "Phlak";
    //  String b = "";
    // for (int i = 0; i < name.length()-1; i++) {
    //   b = b+name.charAt(i) + "#";
    //   System.out.println(b);
    // }

    String b = "";
    for(int i = 5; i >= 0; i--){
      b = b + i;
      if( b % 2 == 0){
        b = "x";
      }
      System.out.print(b);
      System.out.println();
    }
  }
}
