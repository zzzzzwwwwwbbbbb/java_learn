package Thread;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

public class thread_pool {
    static String targetName = "class";
    static File dir = new File("C:/Users/zwb/Desktop/dir");

    static ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
            10,
            15,
            60,
            TimeUnit.SECONDS,
            new LinkedBlockingDeque<>()
    );

    public static void main(String[] args) {
        searchjavafile(dir);
        threadPoolExecutor.shutdown();
        System.out.println("所有文件已经遍历");
    }
    static void searchjavafile(File dir){
        if (!dir.exists()||!dir.isDirectory()){
            System.out.println("目录不存在或无效");
            return;
        }
        File files[] = dir.listFiles();
        if (files == null||files.length==0){
            return;
        }
        for (File f:files) {
            if (f.isDirectory()){
                searchjavafile(f);
            }else if (f.getName().endsWith(".java")){
                threadPoolExecutor.execute(new Runnable() {
                    @Override
                    public void run() {
                        System.out.println(Thread.currentThread().getName()+"接收到任务");
                        checkjavafile(f,targetName);
                    }

                });
            }
        }
    }
    static void checkjavafile(File file,String target){
        try (FileReader fileReader = new FileReader(file);
        BufferedReader bufferedReader = new BufferedReader(fileReader)){
            String readLine;
            while ((readLine = bufferedReader.readLine()) !=null){
                if (readLine.contains(target)){
                    System.out.println(Thread.currentThread().getName()+"在"+file.getAbsolutePath()+"找到关键词:"+target);
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
