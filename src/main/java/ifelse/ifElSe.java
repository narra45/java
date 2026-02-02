package ifelse;

import java.util.Arrays;

public class ifElSe {



    public void even(){
        for(int i=1;i<=10;i++){
        if(i%2==0){
            System.out.println("even");

        }else{
            System.out.println("odd");
        }
        }





    }

    public void ar(){
        int arr[]={1,4,6,8,9};

//        System.out.println(Arrays.toString(arr));
        for(int abhi:arr){
            System.out.print(abhi);
        }

    }



//    public static void main(String[] args) {
//        ifElSe e =new ifElSe();
//        e.even();
//    }


}
