package Thread.battleRunndble;

import Thread.HeroThread.Hero;

public class Battle implements Runnable{
    public Hero hero1;
    public Hero hero2;

    public Battle(Hero hero1, Hero hero2) {
        this.hero1 = hero1;
        this.hero2 = hero2;
    }
    public void run(){
        while (!hero2.isdead()){
            hero1.attackHero(hero2);
        }
    }
}
