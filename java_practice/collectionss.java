package java_practice;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
public class collectionss {
    public static void main(String[] args) {
    //   Collection<Integer> nums = new ArrayList<Integer>();
    //   nums.add(8);
    //   nums.add(9);
    //   nums.add(2);
    //   nums.add(6);
    //   for(int n : nums){
    //   System.out.println(n);

    List<Integer> nums = new ArrayList<Integer>();
      nums.add(8);
      nums.add(9);
      nums.add(2);
      nums.add(6);
      System.out.println(nums.get(2));
      System.out.println(nums.indexOf(9));
      }
}
