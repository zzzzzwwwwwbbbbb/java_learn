package stream;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class File_encoding {
    public static void encodeFile(File encodingFile, File encodedFile) throws IOException {
        try (FileReader fileReader = new FileReader(encodingFile)) {
            if (!encodingFile.exists() || encodingFile.length() == 0) {
                System.out.println("文件不存在或为空");
            }
            char encode[] = new char[(int) encodingFile.length()];
            int lenth = fileReader.read(encode);
            for (int i = 0; i < lenth; i++) {
                char c =encode[i];
                if (c >= '0' && c <= '9') {
                    if (c == '9') {
                        encode[i] = '0';
                    } else {
                        encode[i] = (char) (c+1);
                    }
                }
                else if (c >= 'a' && c <= 'z') {
                    if (c == 'z') {
                        encode[i] = 'a';  // 循环处理
                    } else {
                        encode[i] = (char) (c+1);
                    }
                }
                else if (c >= 'A' && c <= 'Z') {
                    if (c == 'Z') {
                        encode[i] = 'A';  // 循环处理
                    } else {
                        encode[i] = (char) (c+1);
                    }
                }
            }
            try (FileWriter fileWriter = new FileWriter(encodedFile)) {
                fileWriter.write(encode,0,lenth);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }catch (IOException ioException){
            ioException.printStackTrace();
        }
    }
    public static void decodeFile(File decodingFile,File decodedFile){
        try (FileReader fileReader = new FileReader(decodingFile)) {
            if (!decodingFile.exists() || decodingFile.length() == 0) {
                System.out.println("文件不存在或为空");
            }
            char encode[] = new char[(int) decodingFile.length()];
            int lenth = fileReader.read(encode);
            for (int i = 0; i < lenth; i++) {
                char c =encode[i];
                if (c >= '0' && c <= '9') {
                    if (c == '0') {
                        encode[i] = '9';
                    } else {
                        encode[i] = (char) (c-1);
                    }
                }
                else if (c >= 'a' && c <= 'z') {
                    if (c == 'a') {
                        encode[i] = 'z';  // 循环处理
                    } else {
                        encode[i] = (char) (c-1);
                    }
                }
                else if (c >= 'A' && c <= 'Z') {
                    if (c == 'A') {
                        encode[i] = 'Z';  // 循环处理
                    } else {
                        encode[i] = (char) (c-1);
                    }
                }
            }
            try (FileWriter fileWriter = new FileWriter(decodedFile)) {
                fileWriter.write(encode,0,lenth);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }catch (IOException ioException){
            ioException.printStackTrace();
        }
    }

    public static void main(String[] args) throws IOException {
        /*File encoding_file = new File("d:/test.txt");
        File encoded_file = new File("d:/encoded.txt");
        try {
            encodeFile(encoding_file, encoded_file);
            System.out.println("文件编码完成！");
        } catch (IOException e) {
            System.err.println("编码过程中出现错误：" + e.getMessage());
            e.printStackTrace();
        }*/
        File decodingFile=new File("C:/Users/zwb/Desktop/handcraft_trading.sql");
        File decodedFile=new File("C:/Users/zwb/Desktop/1.txt");
        decodeFile(decodingFile,decodedFile);
    }
}