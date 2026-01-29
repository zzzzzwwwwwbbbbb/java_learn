package Thread.thread_stack;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class thread_stack {
    static Stack stack_thread = new Stack<>();

    static String string = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    static Random random = new Random();
    static  Lock lock = new ReentrantLock();
    static Condition notfull = lock.newCondition();
    static Condition notempty = lock.newCondition();
    static volatile boolean islocked = false;

    static class producer {
        static Thread thread[] = new Thread[2];

        static void setthread_produncer() {
            for (int i = 0; i < 2; i++) {
                Thread thread_producer = new Thread("producer" + (i + 1)) {
                    public void run() {
                        while (true) {
                       /* synchronized (stack_thread) {
                                int num = random.nextInt(26);
                                char c = string.charAt(num);
                                if (stack_thread.size() >= 200) {
                                    try {
                                        stack_thread.wait();
                                    } catch (InterruptedException e) {
                                        throw new RuntimeException(e);
                                    }
                                } else {
                                    stack_thread.push(c);
                                    System.out.println(this.getName() + "压入:" + c);
                                    stack_thread.notifyAll();
                                    try {
                                        Thread.sleep(100);
                                    } catch (InterruptedException e) {
                                        throw new RuntimeException(e);
                                    }
                                }
                            }*/
                            try {
                                islocked = lock.tryLock(1, TimeUnit.SECONDS);
                                if (islocked) {
                                    while (stack_thread.size()>=200){
                                        notfull.await();
                                    }
                                        int num = random.nextInt(26);
                                        char c = string.charAt(num);
                                        stack_thread.push(c);
                                        System.out.println(this.getName() + "压入:" + c);
                                        notempty.signalAll();
                                    //System.out.println("成功占有lock对象");
                                }
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            } finally {
                                if (islocked) {
                                    lock.unlock();
                                }
                            }
                            try {
                                Thread.sleep(100);
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                                throw new RuntimeException("线程被中断", e);
                            }
                        }
                    }
                };
                thread_producer.start();
                thread[i] = thread_producer;
            }
        }
    }

    static class consumer {
        static void setThread_consumer() {
            Thread thread[] = new Thread[3];
            for (int i = 0; i < 3; i++) {
                Thread thread_consumer = new Thread("consumer" + (i + 1)) {
                    public void run() {
                        while (true) {
                            /*synchronized (stack_thread) {
                                    while (stack_thread.isEmpty()){
                                        try {
                                            stack_thread.wait();
                                        } catch (InterruptedException e) {
                                            throw new RuntimeException(e);
                                        }
                                    }
                                        stack_thread.notifyAll();
                                    Character character = (Character) stack_thread.pop();
                                System.out.println(this.getName()+"弹出:"+character);
                                        try {
                                            Thread.sleep(100);
                                        } catch (InterruptedException e) {
                                            throw new RuntimeException(e);
                                        }
                                }
                            }*/
                                try {
                                    islocked = lock.tryLock(1, TimeUnit.SECONDS);
                                    if (islocked) {
                                        while (stack_thread.isEmpty()) {
                                            notempty.await();
                                        }
                                        Character character = (Character) stack_thread.pop();
                                        System.out.println(this.getName() + "弹出:" + character);
                                        notfull.signalAll();
                                    }
                                }catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                } finally {
                                    if (islocked){
                                        lock.unlock();
                                    }
                                }
                        }
                        }
                };
                thread_consumer.start();
                thread[i] = thread_consumer;
            }
        }
    }

        public static void main(String[] args) {
            producer.setthread_produncer();
            consumer.setThread_consumer();
        }
}
