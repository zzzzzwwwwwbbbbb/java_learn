package Node.Generic;

import Node.Generic.Charactor.AdHero;
import Node.Generic.Charactor.ApHero;
import Node.Generic.Charactor.Hero;

import java.util.ArrayList;
import java.util.List;

public class Generic_char {
    public static void iterate(List<? extends Hero> arrayList){
        for (Hero hero: arrayList) {
            System.out.println(hero.name);
        }
        //System.out.println(arrayList.get(0));
    }

    public static void main(String[] args) {
        List<Hero> list = new ArrayList<>();
        list.add(new Hero("hero"));
        list.add(new AdHero("adhero"));
        list.add(new ApHero("aphero"));
        //System.out.println(list.get(0));
        iterate(list);
    }
}
