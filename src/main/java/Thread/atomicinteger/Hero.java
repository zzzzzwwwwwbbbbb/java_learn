package Thread.atomicinteger;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Hero {
    public String name;
    public AtomicInteger hp;

    public Hero(String name, AtomicInteger hp) {
        this.name = name;
        this.hp = hp;
    }
    public void recover(){
        this.hp.incrementAndGet();
    }
    public void hurt()  {
        this.hp.decrementAndGet();
    }
}
