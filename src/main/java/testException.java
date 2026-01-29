import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class testException {
    public static void main(String[] args) {
        File f = new File("d:/1.txt");
        try {
            System.out.println("试图打开文件");
            new FileInputStream(f);
            System.out.println("成功打开");
        }catch (FileNotFoundException e){
            System.out.println("文件不存在");
            e.printStackTrace();
        }
    }
}
