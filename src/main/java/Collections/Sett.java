package Collections;

import java.util.HashSet;
import java.util.Set;

public class Sett {
    public static void main(String[] args) {
        Set <Integer> nums=new HashSet<>();
        nums.add(4);
        nums.add(8);
        nums.add(3);
        nums.add(4);
        nums.add(1);

        System.out.println(nums.remove(1));
        System.out.println(nums.contains(5));

        System.out.println(nums);
        int size =nums.size();
        System.out.println(size);
        System.out.println(nums.isEmpty());
//        nums.clear();
//        System.out.println(nums);

        nums.forEach(x -> System.out.print(x));


    }



}
