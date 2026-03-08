package java_practice;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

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

        // Consumer<Integer> con = new Consumer<Integer>() {
        //   public void accept(Integer n){
        //        System.out.println(n);
        //   }
        // };
        // nums.forEach(con);
        // nums.forEach(n -> System.out.println(n));
        // System.out.println(nums);
        // System.out.println(sum);


        Stream<Integer> s1 = nums.stream(); //stream provide so many methods to work with
        s1.forEach(n -> System.out.println(n));
      }
}
