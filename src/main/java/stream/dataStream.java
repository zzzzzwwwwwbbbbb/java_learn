package stream;

import java.io.*;

public class dataStream {

    public static void bufferedStream(File file) throws IOException {
        String str = "31,35";
        try (FileWriter fileWriter =new FileWriter(file);
        PrintWriter printWriter =new PrintWriter(fileWriter)){
            printWriter.println(str);
            printWriter.flush();
            try (FileReader fileReader =new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader)){
                String line = bufferedReader.readLine();
                System.out.println(line);
            }catch (IOException ioException){
                ioException.printStackTrace();
            }
        }catch (IOException ioException){
            ioException.printStackTrace();
        }
    }
    public static void read(File file){
        try (FileInputStream fileInputStream =new FileInputStream(file);
        DataInputStream dataInputStream = new DataInputStream(fileInputStream)){
            int i =dataInputStream.readInt();
            int c =dataInputStream.readInt();
            System.out.println(i);
            System.out.println(c);
        }catch (IOException ioException){
            ioException.printStackTrace();
        }
    }
    public static void write(File file){
        try (FileOutputStream fileOutputStream =new FileOutputStream(file);
        DataOutputStream dataOutputStream =new DataOutputStream(fileOutputStream)) {
            dataOutputStream.writeInt(31);
            dataOutputStream.writeInt(35);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws IOException {
        File file =new File("C:/Users/zwb/Desktop/test1.txt");
        //bufferedStream(file);
        write(file);
        read(file);
    }
}
