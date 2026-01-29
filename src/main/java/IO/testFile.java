package IO;

import java.io.File;
import java.io.IOException;

public class testFile {
    long max = 0 ;
    long min = Long.MAX_VALUE;
    String max_name = "";
    String min_name = "";
    public static void main(String[] args) throws IOException {
        File file = new File("c:/Windows");
        testFile testFile = new testFile();
        testFile.traverse(file);
        testFile.display();
    }

    public void traverse(File file){
        if (file.listFiles() == null){
            if (file.length()>max){
                max_name = file.getAbsolutePath();
                max = file.length();
            }
            if (file.length()>0&&file.length()<min){
                min_name = file.getAbsolutePath();
                min = file.length();
            }
            return;
        }
        if (file.isDirectory()){
            for (File f:file.listFiles()) {
                traverse(f);
            }
        }
    }
    public void display(){
        System.out.println(max+max_name);
        System.out.println(min+min_name);
    }
}
