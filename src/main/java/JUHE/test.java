package JUHE;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class test {
    public static void main(String[] args) {
        List<hero> list = new ArrayList<>();
        for (int i = 0 ;i<10;i++){
            list.add(new hero("hero"+i,(int) (Math.random()*100)+100,(int)(Math.random()*100)+100));
        }
        System.out.println(list);
        //传统方式
        Collections.sort(list, new Comparator<hero>() {

            @Override
            public int compare(hero o1, hero o2) {
                return o2.hp-o1.hp;
            }
        });
        System.out.println(list);
        hero hero = list.get(2);
        System.out.println("按照血量排序下来第三个的是"+hero.name);
        //聚合方式
        String name = list
                .stream()
                .sorted((h1,h2)->h1.hp>h2.hp?-1:1)
                .skip(2)
                .map(h->h.name)
                .findFirst()
                .get();
        System.out.println("通过聚合操作找出血量第三高的英雄名称是："+name);

    }
}
