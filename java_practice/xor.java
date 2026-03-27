package java_practice;

public class xor {
    public static void main(String[] args) {
      int[] arr = {1,2,3,1,2,3,5};
      System.out.print(ans(arr));
    }
    private static int ans(int[] arr){
      int unique = 0;
      for(int n : arr){
          unique ^= n;
      }
      return unique;
    }
}
