package java_practice;

import java.util.Arrays;
import java.util.List;

public class methods {
      public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4,5,6,7,8);
        int sum = 0;
        // for (int n :nums) {
        //   if(n % 2 == 0){
        //     n = n*2;
        //     sum = sum + n;
        //   }
        // }
        nums.forEach(n -> System.out.println(n));
        System.out.println(nums);
        // System.out.println(sum);
      }
}
