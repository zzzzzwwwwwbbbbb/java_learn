package stream;

import javax.imageio.IIOException;
import java.io.*;
import java.nio.charset.Charset;
import java.sql.SQLOutput;
import java.util.Arrays;

public class UTF_8_BOM {
    public static void main(String[] args)throws UnsupportedEncodingException {
        File file = new File("C:/Users/zwb/Desktop/test1.txt");
        //1.测试常规的FileReader使用默认编码读取的结果
        try (FileReader fileReader =new FileReader(file)){
            char cd[] = new char[(int) file.length()];
            fileReader.read(cd);
            System.out.println(String.format("filereader默认编码情况下:%s,结果为%s%n",
                    Charset.defaultCharset(),new String(cd)));
            //2.测试InputStreamReader使用UTF-8编码读取的结果
            try (InputStreamReader inputStreamReader =
                         new InputStreamReader(new FileInputStream(file))){
                inputStreamReader.read(cd);
                System.out.println("\r\nInputStreamReader使用UTF-8编码，读取结果为：");
//3.纠正UTF-8编码出现的标识符和冗余的空白符
                String res = correctUTF8(cd);
                System.out.println(res);
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
    /*纠正UTF-8编码出现的BOM标识符，以及冗余的空字符
     * */
    public static String correctUTF8(char cd[]){
        StringBuffer buffer = new StringBuffer();
        for (char c :cd){
            String hex = Integer.toHexString(c).toUpperCase();
            if (hex.equals("FEFF"))continue;//跳过UTF-8的BOM标示符
            if (hex.equals("0"))continue;//跳过冗余的空字符
            buffer.append(c);
        }
    return buffer.toString();
    }
}
