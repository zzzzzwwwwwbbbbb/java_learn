package arraylist;

import util.Add_data;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class test2 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        int total = 100*1000;
        long start=System.currentTimeMillis();
        Add_data.insert_start(list,"arrarlist",total);
        //Add_data.insert_final(list,"arraylist",total);
        //Add_data.insert_mid(list,"arraylist");
        long end = System.currentTimeMillis();
        System.out.println("arraylist"+(end-start));
        List<Integer> linkedList = new LinkedList<>();
        long l_start=System.currentTimeMillis();
        //Add_data.insert_final(linkedList,"linklist",total);
        //Add_data.insert_mid(linkedList,"linklist");
        Add_data.insert_start(linkedList,"linklist",total);
        long l_end = System.currentTimeMillis();
        System.out.println("linklist"+(l_end-l_start));
    }
}
