package linkList;

import util.Add_data;

import java.util.LinkedList;
import java.util.List;

public class test2 {
    public static void main(String[] args) {
        List<Integer> list = new LinkedList<>();
        int total = 100*1000;
        long start=System.currentTimeMillis();
        Add_data.insert_final(list,"linklist",total);
        long end = System.currentTimeMillis();
        System.out.println(end-start);
    }
}
