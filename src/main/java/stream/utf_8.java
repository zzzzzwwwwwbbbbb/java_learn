package stream;

import java.io.*;
import java.nio.charset.Charset;
import java.sql.SQLOutput;

public class utf_8 {
    public static void main(String[] args) {
        System.out.println("默认编码方式"+Charset.defaultCharset());
        File file = new File("C:/Users/zwb/Desktop/test1.txt");
        try (FileOutputStream fileOutputStream = new FileOutputStream(file)){
            byte all[] = new byte[]{(byte)0xE5,(byte)0xB1,(byte)0x8c};
            fileOutputStream.write(all);
        }catch (IOException ioException){
            ioException.printStackTrace();
        }
        try (FileReader fileReader =new FileReader(file)){
            char cs[] = new char[(int) file.length()];
            fileReader.read(cs);
            System.out.println(new String(cs));
        }catch (IOException ioException){
            ioException.printStackTrace();
        }
    }

}
