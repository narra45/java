package ListCommon;

import java.util.ArrayList;
import java.util.List;

public class CommonList {

    public List<Integer> list=new ArrayList<>();
    public CommonList(){
        list.add(5);
        list.add(8);
        list.add(3);
        list.add(1,4);



    }



    public void Show(){
        for(int K:list){
            System.out.println(K);
        }
    }




}
