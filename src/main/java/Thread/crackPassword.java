package Thread;

import com.sun.org.apache.bcel.internal.generic.NEW;

import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;

public class crackPassword {
    private static final int password_len = 3;
    private static final String char_pool="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static volatile boolean iscracked = false;
    private static String targetPassword;
    private static final Queue<String> passwordQueue = new ConcurrentLinkedQueue<>();

    public static String random_password(int password_len){
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i< password_len; i++){
            int num = random.nextInt(char_pool.length());
            char random_char = char_pool.charAt(num);
            stringBuilder.append(random_char);
        }
        return stringBuilder.toString();
    }
    static class crackThread implements Runnable{
        public void run(){
            System.out.println("开始进行密码破解");
            int len = char_pool.length();
            for (int i =0;i<len&&!iscracked;i++){
                char c1 = char_pool.charAt(i);
                for (int j = 0;j<len&&!iscracked;j++){
                    char c2 = char_pool.charAt(j);
                    for (int n =0;n<len&&!iscracked;n++){
                        char c3 = char_pool.charAt(n);

                        String currentPassword = ""+c1+c2+c3;

                        passwordQueue.offer(currentPassword);

                        if (currentPassword.equals(targetPassword)){
                            iscracked = true;
                            System.out.println("破解密码成功，密码为："+currentPassword);
                            return;
                        }
                    }
                }
            }
        }
    }
    static class logThread implements Runnable{
        public void run(){
            System.out.println("日志开始尝试打印尝试过的密码");
            while (!iscracked||!passwordQueue.isEmpty()){
                //poll,队列为空是打印null
                String currentTryPassword = passwordQueue.poll();
                if (currentTryPassword !=null){
                    System.out.printf("日志尝试密码:%s%n",currentTryPassword);
                }else {
                    try {
                        System.out.println("队列中暂时没有新密码停顿一秒");
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        System.out.println("日志线程被中断");
                        break;
                    }
                }
            }
            System.out.println("日志打印完成");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        targetPassword =random_password(password_len);
        System.out.printf("设置准备破解的密码为%s",targetPassword);

        Thread crackThread = new Thread(new crackThread(),"密码破解进程");
        Thread logThread = new Thread(new logThread(),"日志进程");

        //日志线程设为守护线程必须在start之前
        logThread.setDaemon(true);

        logThread.start();
        crackThread.start();

        crackThread.join();

        Thread.sleep(2000);

        System.out.println("===============================================");
        System.out.println("【主线程】程序执行完毕，退出");

    }
}
