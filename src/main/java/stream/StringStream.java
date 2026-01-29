package stream;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class StringStream {
    public static void file_reader(File file){
        try (FileReader fileReader = new FileReader(file)){
            char c[] = new  char[(int) file.length()];
            fileReader.read(c);

            for (char b:c
                 ) {
                System.out.println(b);
            }
        }catch (IOException ioException){
            ioException.printStackTrace();
        }
    }

    public static void file_write(File file){
        try (FileWriter fileWriter = new FileWriter(file)){
            String data="zxcvbnmasdfghjkl";
            char all[] = data.toCharArray();
            fileWriter.write(all);
        }catch (IOException ioException){
            ioException.printStackTrace();
        }
    }

    public static void main(String[] args) {
        File file = new File("d:/test.txt");
        file_write(file);
        file_reader(file);
    }
}
