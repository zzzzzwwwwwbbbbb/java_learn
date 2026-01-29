package Lambda;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class testStream {
    public static void main(String[] args) {
        List<Hero> heroes = new ArrayList<>();
        for (int i = 0;i<10;i++){
            heroes.add(new Hero("hero"+i,(int)(Math.random()*100)+100,(int)(Math.random()*100)+100));
        }
        Collections.sort(heroes,Hero::compaerHero);
        System.out.println(heroes.get(2));
        System.out.println(heroes);
        heroes
                .stream()
                .sorted(Hero::compaerHero)
                .limit(3)
                .skip(2)
                .forEach(System.out::println);
    }
}
