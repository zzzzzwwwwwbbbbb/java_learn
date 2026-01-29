package Thread;
import java.io.*;

public class CheckJavaFile implements Runnable{
    private final File javafile;
    private final String keyword;

    public CheckJavaFile(File javafile, String keyword) {
        this.javafile = javafile;
        this.keyword = keyword;
    }

    @Override
    public void run() {
        String threadInfo = Thread.currentThread().getName();
        System.out.format("[%s]开始查找%s文件%n",threadInfo,javafile.getAbsolutePath());

        try (FileReader fileReader = new FileReader(javafile);
        BufferedReader bufferedReader = new BufferedReader(fileReader)){
            String readLine;
            while ((readLine = bufferedReader.readLine()) != null){
                if (readLine.contains(keyword)){
                    System.out.format("在%s文件中找到关键词%s%n",javafile.getAbsolutePath(),keyword);
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
