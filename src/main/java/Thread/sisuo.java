package Thread;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class sisuo {
    public static void main(String[] args) {
        Lock a = new ReentrantLock();
        Lock b = new ReentrantLock();
        Lock c = new ReentrantLock();

        Thread t1 = new Thread(){
            public void run(){
                boolean islocked = false;
                try {
                    islocked = a.tryLock(1, TimeUnit.SECONDS);
                    if (islocked) {
                        System.out.println("线程1已经占有对象a");
                    }else {
                        System.out.println("未能占用线程a");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }finally {
                    a.unlock();
                }
                    System.out.println("线程1尝试等待占用对象b");
                try {
                    islocked = b.tryLock(1,TimeUnit.SECONDS);
                    if (islocked) {
                        System.out.println("线程1已经占有对象b");
                    }else {
                        System.out.println("未能占用线程b");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }finally {
                    b.unlock();
                }
            }
        };
        Thread t2 = new Thread(){
            public void run(){
                boolean islocked = false;
                try {
                    islocked = b.tryLock(1, TimeUnit.SECONDS);
                    if (islocked) {
                        System.out.println("线程2已经占有对象b");
                    }else {
                        System.out.println("未能占用线程b");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }finally {
                    b.unlock();
                }
                System.out.println("线程2尝试等待占用对象c");
                try {
                    islocked = c.tryLock(1,TimeUnit.SECONDS);
                    if (islocked) {
                        System.out.println("线程2已经占有对象c");
                    }else {
                        System.out.println("未能占用线程c");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }finally {
                    c.unlock();
                }
            }
        };
        Thread t3 = new Thread(){
            public void run(){
                boolean islocked = false;
                try {
                    islocked = c.tryLock(1, TimeUnit.SECONDS);
                    if (islocked) {
                        System.out.println("线程3已经占有对象c");
                    }else {
                        System.out.println("未能占用线程c");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }finally {
                    c.unlock();
                }
                System.out.println("线程3尝试等待占用对象a");
                try {
                    islocked = a.tryLock(1,TimeUnit.SECONDS);
                    if (islocked) {
                        System.out.println("线程3已经占有对象a");
                    }else {
                        System.out.println("未能占用线程a");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }finally {
                    a.unlock();
                }
            }
        };

        t1.start();
        t2.start();
        t3.start();
    }
}
