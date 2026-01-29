package hashcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class test2 {
    public static void main(String[] args) {
        List<Hero> list = new ArrayList<>();
        Hero hero;
        for (int i = 0;i<100000;i++){
            hero = new Hero("hero-"+(int)(Math.random()*8999)+1000);
            list.add(hero);
        }
        int count = 0;
        long cruuernttime = System.currentTimeMillis();
        for (int i =0;i<list.size();i++) {
            if (list.get(i).equals("hero-5555")) {
                count++;
            }
        }
        long endtime = System.currentTimeMillis();
        System.out.println("for"+(endtime-cruuernttime)+",出现的次数是"+count);



        MyHashMap map = new MyHashMap();
        for (Hero h:list) {
            map.put(h.name,h);
        }
        long cruuernttime1 = System.currentTimeMillis();
        Object o = map.get("hero-5555");
        long endtime1 = System.currentTimeMillis();
        System.out.println(endtime1-cruuernttime1);
    }
}
