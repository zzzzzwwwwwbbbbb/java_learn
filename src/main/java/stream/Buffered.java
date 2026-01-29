package stream;

import java.io.*;

public class Buffered {
    public static void removeComments(File javafile){
        StringBuffer stringBuffer = new StringBuffer();
        try (FileReader fileReader =new FileReader(javafile);
             BufferedReader bufferedReader =
                     new BufferedReader(fileReader)){
            String readLine ;
            while ((readLine = bufferedReader.readLine()) !=null){
                if (readLine == null){
                    break;
                }
                if (!readLine.trim().startsWith("//")){
                    stringBuffer.append(readLine).append(System.lineSeparator());
                }
                System.out.println(readLine);
            }
            try (FileWriter fileWriter = new FileWriter(javafile);
            PrintWriter printWriter = new PrintWriter(fileWriter)){
                printWriter.println(stringBuffer);
            }
        }catch (IOException ioException){
            ioException.printStackTrace();
        }
    }

    public static void main(String[] args) {
        File file = new File("C:/Users/zwb/Desktop/test1.txt");
        removeComments(file);
    }
}
