package Lambda;

import java.util.*;

public class Comparator_Lambda {
    public static void main(String[] args) {
        Random r =new Random();
        List<Hero> heros = new ArrayList<Hero>();

        for (int i = 0; i < 10; i++) {
            //通过随机值实例化hero的hp和damage
            heros.add(new Hero("hero "+ i, r.nextInt(100), r.nextInt(100)));
        }
        System.out.println("初始化后的集合：");
        System.out.println(heros);
        //Collections.sort(heros,(h1, h2) ->h1.hp>=h2.hp?1:-1);
        /*引用静态方法
        Collections.sort(heros,Comparator_Lambda::compare);*/
       /*引用对象方法
        Hero hero = new Hero();
        Collections.sort(heros,hero::compaerHero);*/
       Collections.sort(heros,Hero::compaerHero);
        System.out.println(heros);
        }

        public static int compare(Hero h1, Hero h2) {
            if (h1.hp >= h2.hp)return 1;
            else return -1;
        }
    }
