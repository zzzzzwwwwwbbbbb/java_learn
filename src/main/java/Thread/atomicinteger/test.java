package Thread.atomicinteger;

import java.util.concurrent.atomic.AtomicInteger;

public class test {
    private static int value =0;
    private static AtomicInteger atomicInteger = new AtomicInteger();
    public static void main(String[] args) throws InterruptedException {
        int num = 100000;
        Thread ts1[] = new Thread[num];
        for (int i =0;i<num;i++){
            Thread thread = new Thread(){
                public void run(){
                    value++;
                }
            };
            thread.start();
            ts1[i] = thread;
        }
        for (Thread t:ts1) {
            t.join();
        }
        System.out.printf("经过++运算后，value的值为%d%n",value);
        Thread ts2[] = new Thread[num];
        for (int j =0;j<num;j++){
            Thread thread = new Thread(){
                public void run(){
                    atomicInteger.incrementAndGet();
                }
            };
            thread.start();
            ts2[j] = thread;
        }
        for (Thread t:ts2) {
            t.join();
        }
        System.out.printf("经过atomicinteger运算后，atomicinteger的值为%d%n",atomicInteger.intValue());
    }
}
