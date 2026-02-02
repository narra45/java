package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrAyList {

    public static void main(String[] args) {

        List <Integer> list =new ArrayList<>();
        list.add(5);
        list.add(7);
        list.add(5);
        list.add(8);
        list.add(3);
        list.add(12);
        list.add(1,4);
        list.addFirst(7);
//
        System.out.println(list);

        list.set(0,9);
        System.out.println(list);


        System.out.println( list.contains(7));

        System.out.println(list.isEmpty());
        System.out.println(list.size());
        System.out.println(list.lastIndexOf(5));

        for (int s : list) {
            System.out.print(s);
        }
        System.out.println();

        for (int x : list) {
            if (x % 2 == 0) {
                System.out.print(x + " ");
            }
        }

        Collections.sort(list);
        System.out.println(list);


//
//
//        Category	Methods
//        Add	add, addAll
//        Access	get, indexOf, lastIndexOf
//        Update	set
//        Remove	remove, removeAll, retainAll, clear
//        Check	contains, isEmpty, size
//

//        list.clear();


        ArrayList<String> names = new ArrayList<>();
        names.add("Srikanth");
        names.add("  Sri ");
        names.add("Sumanth");
        names.add("Raju");
        System.out.println(names.get(2));

        System.out.println(names.get(1));
        System.out.println(names.contains("Sri"));

        for(String L:names){
            System.out.print(L);
        }

        System.out.println();


        Collections.sort(names);

        System.out.println(names);




    }


}
