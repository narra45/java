package ListCommon;

public class ChildList extends CommonList {

    public void size(){
        if(list.size()>10){
            System.out.println("the size is big");
        }
        else {
            System.out.println("small");
        }

    }

    public int sums() {
        int sum = 0;

        for (int num : list) {
            sum += num;
        }
        return sum;
    }


    public void check(int value) {
        if (list.contains(value)) {
            System.out.println(value + " exists in the list");
        } else {
            System.out.println(value + " not found");
        }
    }



}
