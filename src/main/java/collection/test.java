package collection;

import garen_kill.main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class test {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<Integer>();
        for (int i =0;i<10;i++){
            list.add(i);
        }
        System.out.println(list);
        int count = 0;
        for (int n = 0;n<1000000;n++){
            Collections.shuffle(list);
            if (list.get(0).equals(3)&&list.get(1).equals(1)&&list.get(2).equals(4)){
                count++;
                System.out.println(list);
            }
        }
        System.out.println(count);
    }
}
