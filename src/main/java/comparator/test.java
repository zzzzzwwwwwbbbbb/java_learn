package comparator;

import com.sun.xml.internal.ws.policy.privateutil.PolicyUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class test {
    public static void main(String[] args) {
        Item item ;
        List<Item> list = new ArrayList<>();
        for (int i =0;i<10;i++){
            list.add(item = new Item("item"+i, (int) (Math.random()*100)+100));
        }
        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);
    }
}
