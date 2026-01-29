package Thread;

import java.io.File;

public class srearchJavaFile {
    private static final String target= "class";
    public static void traverseDir(File dir){
        if (!dir.exists() || !dir.isDirectory()){
            System.out.println("目录不存在或无效");
            return;
        }

        File files[] = dir.listFiles();
        if (files == null || files.length == 0) {
            return;
        }
        for (File f :files) {
            if (f.isDirectory()){
                traverseDir(f);
            }else{
                if (f.getName().endsWith(".java")){
                    Thread searchFile = new Thread(new CheckJavaFile(f,target));
                    searchFile.start();
                }
            }
        }

    }

    public static void main(String[] args) {
        File file = new File("C:/Users/zwb/Desktop/dir");
        System.out.println("开始遍历目录并启动多线程查找.java文件内容...");
        traverseDir(file);

        // 注意：主线程会先于查找线程结束（因为无需等待子线程），此处打印提示信息
        System.out.println("目录遍历完成，所有查找线程已启动，正在异步执行查找任务...");
    }
}
