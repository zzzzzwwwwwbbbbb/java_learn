package Lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class testLambda {
    public static void main(String[] args) {
        Random r = new Random();
        List<Hero> heros = new ArrayList<Hero>();
        for (int i = 0; i < 10; i++) {
            heros.add(new Hero("hero " + i, r.nextInt(1000), r.nextInt(100)));
        }
        System.out.println("初始化后的集合：");
        System.out.println(heros);
        System.out.println("筛选出 hp>100 && damange<50的英雄");
        /*HeroChecker heroChecker = new HeroChecker() {
            @Override
            public boolean test(Hero hero) {
                return (hero.hp>100&&hero.damage<50);
            }
        };*/
        filter(heros,hero -> hero.hp>100&&hero.damage<50);
        filter(heros,hero -> testHero(hero));
        filter(heros,testLambda::testHero);
    }
    public static void filter(List<Hero> heroes,HeroChecker heroChecker){
        for (Hero h: heroes) {
            if (heroChecker.test(h)){
                System.out.println(h);
            }
        }
    }
    public static boolean testHero(Hero h){
        return h.hp>100&&h.damage<50;
    }
}
