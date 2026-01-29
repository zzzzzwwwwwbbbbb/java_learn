package linkList;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Mystack implements Stack{

    LinkedList<Hero> linkedList = new LinkedList<>();
    Lock lock = new ReentrantLock();
    Condition condition = lock.newCondition();
    public static String now() {
        return new SimpleDateFormat("HH:mm:ss").format(new Date());
    }

    public static void log(String msg) {
        System.out.printf("%s %s %s %n", now() , Thread.currentThread().getName() , msg);
    }

    @Override
    public void push(Hero h) throws InterruptedException {
        try {
            log("线程启动");
            log("试图占有对象lock");
            lock.lock();
            log("push占有对象lock，并进行5s的工作");
            linkedList.addLast(h);
            log("唤醒等待中的线程");
            condition.signal();
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            log("工作完成释放log");
            lock.unlock();
        }
    }

    @Override
    public Hero pull() throws InterruptedException {
        try {
            log("线程启动");
            log("尝试占有lock对象");
            lock.lock();
            log("占有lock对象pull开始工作");
            Hero hero =linkedList.getLast();
            linkedList.remove(hero);
        }catch (Exception e){
            e.printStackTrace();
        }
        finally {
            log("任务完成释放lock");
            lock.unlock();
        }
        return null;
    }

    @Override
    public Hero peek() {
        try {
            log("线程启动");
            log("尝试占有lock对象");
            lock.lock();
            log("占有lock对象pull开始工作");
            Hero hero = linkedList.getLast();
            System.out.println(hero);
        }catch (Exception e){
            e.printStackTrace();
        }
        finally {
            log("任务完成释放lock");
            lock.unlock();
        }
        return linkedList.getLast();
    }
    /*LinkedList<Hero> linkedList1 = (LinkedList<Hero>) Collections.synchronizedList(linkedList);

    @Override
    public  void push(Hero h) throws InterruptedException {
       if (linkedList1.size()>=200){
           this.wait();
       }
        linkedList1.addLast(h);

    }

    @Override
    public synchronized Hero pull() throws InterruptedException {
        if (linkedList1.size()==0){
            this.wait();
        }
         Hero hero=linkedList1.getLast();
        linkedList1.remove(hero);
        return hero;
    }

    @Override
    public synchronized Hero peek() {
        Hero hero= linkedList1.getLast();
        return hero;
    }

    @Override
    public synchronized String toString() {
        return "Mystack{" +
                "linkedList=" + linkedList1 +
                '}';
    }*/
}
