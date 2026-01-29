package Thread.HeroThread;

public class recoverAndhurt {
    public static void main(String[] args) {
        Hero hero = new Hero();
        hero.name = "mmee";
        hero.hp = 765;
        Thread thread_recover[] = new Thread[2];
        for (int n =0;n<2;n++) {
            Thread thread1 = new Thread() {
                public void run() {
                    while (true) {
                        try {
                            hero.recover();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        try {
                            Thread.sleep(5);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            };
            thread1.start();
            thread_recover[n] = thread1;
        }
        Thread thread_hurt[] = new Thread[5];
        for (int i = 0;i<5;i++) {
            Thread thread2 = new Thread() {
                public void run() {
                    while (true) {
                        hero.hurt();
                        try {
                            Thread.sleep(10);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            };
            thread2.start();
            thread_hurt[i] = thread2;
        }
    }
}
