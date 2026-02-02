package Collections;

import java.util.LinkedList;
import java.util.List;

public class LinkEDlist {
    public static void main(String[] args) {
        List<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(1, 20);
        list.addFirst(5);
        list.addLast(30);



        System.out.println(list.get(0));
        System.out.println(list.getFirst());
        System.out.println(list.getLast());


        for (int x : list) {
            System.out.println(x);
        }

        System.out.println(list.contains(10));
        System.out.println(list.indexOf(10));
        System.out.println(list.lastIndexOf(10));




    }
}
