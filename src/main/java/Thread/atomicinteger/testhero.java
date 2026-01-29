package Thread.atomicinteger;

import javax.sound.midi.Soundbank;
import java.util.concurrent.atomic.AtomicInteger;

public class testhero {
    public static void main(String[] args) throws InterruptedException {
       int num = 100000;
       AtomicInteger atomicInteger = new AtomicInteger(100);
       Hero hero = new Hero("garen",atomicInteger);
       Thread ts1[] = new Thread[num];
       for (int i =0;i<num;i++){
           Thread thread = new Thread(){
               public void run(){
                   hero.recover();
               }
           };
           thread.start();
           ts1[i] = thread;
       }
        for (Thread t:ts1) {
            t.join();
        }
        Thread ts2[] = new Thread[num];
        for (int i =0;i<num;i++){
            Thread thread = new Thread(){
                public void run(){
                        hero.hurt();
                }
            };
            thread.start();
            ts2[i] = thread;
        }
        for (Thread t:ts2) {
            t.join();
        }
        System.out.printf("%s经过%d次的atomicinteger的自增自减,最后的结果为%d",hero.name,num,atomicInteger.intValue());
        hero_int heroInt = new hero_int("liseen",100);
        Thread ts3[] = new Thread[num];
        for (int i = 0;i<num;i++){
            Thread thread = new Thread() {
                public void run(){
                    heroInt.hp ++;
                }
            };
            thread.start();
            ts3[i] = thread;
        }
        for (Thread t:ts3) {
            t.join();
        }
        Thread ts4[] = new Thread[num];
        for (int i = 0;i<num;i++){
            Thread thread = new Thread(){
                public void run(){
                    heroInt.hp --;
                }
            };
            thread.start();
            ts4[i] = thread;
        }
        for (Thread t:ts4) {
            t.join();
        }
        System.out.println("经过100000次的++--，最后的英雄生命值为"+heroInt.hp);
    }
}