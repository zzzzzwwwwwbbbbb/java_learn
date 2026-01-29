package LEARN.caharater;

import LEARN.Hero.hero;
import LEARN.inter.Healer;

public class support extends hero implements Healer {
    @Override
    public void heal() {
        System.out.println("治疗");
    }

}
