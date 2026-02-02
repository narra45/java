package Collections;

import java.util.LinkedList;

public class LAmbDA {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(1, 20);
        list.addFirst(5);
        list.addLast(30);

        list.forEach(x-> System.out.println(x));






    }
}
