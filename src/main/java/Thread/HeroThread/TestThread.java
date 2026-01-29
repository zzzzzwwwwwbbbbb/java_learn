package Thread.HeroThread;

import Lambda.HeroChecker;

public class TestThread {
    public static void main(String[] args) throws InterruptedException {
        /*Hero hero = new Hero();
        hero.name="盖伦";
        hero.hp = 100;
        hero.damage = 10;

        Hero hero1 = new Hero();
        hero1.name = "提莫";
        hero1.hp = 100;
        hero1.damage = 10;


        Hero hero2 = new Hero();
        hero2.name="女枪";
        hero2.hp = 100;
        hero2.damage = 10;

        Hero hero3 = new Hero();
        hero3.name = "瞎子";
        hero3.hp = 100;
        hero3.damage = 10;*/
       /* while (!hero1.isdead()){
            hero.attackHero(hero1);
        }
        while (!hero3.isdead()){
            hero2.attackHero(hero3);
        }*/
        /*KillThread k1 = new KillThread(hero,hero1);
        k1.start();
        KillThread k2 = new KillThread(hero2,hero3);
        k2.start();*/

        final Hero hero = new Hero();
        hero.name = "garen";
        hero.hp = 10000;
        System.out.printf("%s初始血量为%.0f%n", hero.name, hero.hp);

        int n = 10000;
        Thread addthread[] = new Thread[n];
        Thread reducethread[] = new Thread[n];

        for (int i = 0; i < n; i++) {
            Thread thread = new Thread() {
                public void run() {
                    try {
                        hero.recover();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
            thread.start();
            addthread[i] = thread;
        }

        for (int i = 0; i < n; i++) {
            Thread thread = new Thread() {
                public void run() {
                    hero.hurt();
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
            thread.start();
            reducethread[i] = thread;
        }
        for (Thread t:addthread) {
            t.join();
        }
        for (Thread t:reducethread) {
            t.join();
        }

        System.out.printf("%d个增加线程和%d个减少线程，%s的血量为%.0f",n,n,hero.name,hero.hp);
    }

}
