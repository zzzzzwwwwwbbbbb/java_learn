package Node;

import java.util.ArrayList;
import java.util.List;

public class test {
    public static void main(String[] args) {
        Hero hero;
        List<Hero> arraylist = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            hero = new Hero("hero" + i, (int) (Math.random() * 100));
            arraylist.add(hero);
        }
        System.out.println(arraylist);
        HeroNode heroNode = new HeroNode();
        for (Hero h : arraylist) {
            heroNode.add(h);
        }
        System.out.println(heroNode.list());
        System.out.println(System.lineSeparator());
        heroNode.LastNode();
    }
}
