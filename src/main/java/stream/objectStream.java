package stream;

import stream.entity.Hero;

import java.io.*;

public class objectStream {
    public static void os(File file) {
        Hero heros[] = new Hero[10];
        for (int i = 0;i<heros.length;i++){
            heros[i] = new Hero();
            heros[i].name = String.valueOf(i);
        }
        try (
             FileOutputStream fileOutputStream
                     = new FileOutputStream(file);
             ObjectOutputStream objectOutputStream
                     = new ObjectOutputStream(fileOutputStream);
        FileInputStream fileInputStream
                     = new FileInputStream(file);
        ObjectInputStream objectInputStream
                = new ObjectInputStream(fileInputStream)){
            objectOutputStream.writeObject(heros);
            Hero herosT[] ;
            herosT = (Hero[]) objectInputStream.readObject();
            for (Hero h:herosT) {
                System.out.println(h.name);
            }
        }catch (IOException | ClassNotFoundException fileNotFoundException){
                 fileNotFoundException.printStackTrace();
        }
    }

    public static void main(String[] args) {
        File file =new File("C:/Users/zwb/Desktop/test1.txt");
        os(file);
    }
}
