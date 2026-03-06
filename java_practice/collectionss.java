package java_practice;

import java.util.HashMap;
import java.util.Map;

// import java.util.ArrayList;
// import java.util.Collection;
// import java.util.HashSet;
// import java.util.Iterator;
// import java.util.List;
// import java.util.Set;
// import java.util.TreeSet;
public class collectionss {
    public static void main(String[] args) {
    //   Collection<Integer> nums = new ArrayList<Integer>();
    //   nums.add(8);
    //   nums.add(9);
    //   nums.add(2);
    //   nums.add(6);
    //   for(int n : nums){
    //   System.out.println(n);

    // List<Integer> nums = new ArrayList<Integer>();
    //   nums.add(8);
    //   nums.add(9);
    //   nums.add(2);
    //   nums.add(6);
    //   System.out.println(nums.get(2));
    //   System.out.println(nums.indexOf(9));

    //  
    // 
    
    // Collection<Integer> nums = new TreeSet<Integer>(); 
    //   nums.add(88);
    //   nums.add(93);
    //   nums.add(22);
    //   nums.add(62);
    //   Iterator<Integer> values = nums.iterator();
    //   while (values.hasNext()) {
    //     System.out.println(values.next());
    //   }

      Map<String,Integer> students = new  HashMap<>();
      students.put("Palak", 76);
      students.put("Priya", 78);
      students.put("mehak",89);
      students.put("hari", 96);
      
      System.out.println(students);
      System.out.println(students.keySet());
      }
}
