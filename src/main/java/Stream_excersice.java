import javafx.scene.shape.Line;

import java.io.*;

public class Stream_excersice {
    public static void copyFile(String srcFile, String destFile) {
        try (FileReader fileReader = new FileReader(srcFile);
             BufferedReader bufferedReader = new BufferedReader(fileReader);
             FileWriter fileWriter = new FileWriter(destFile);
             PrintWriter printWriter = new PrintWriter(fileWriter)) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                printWriter.write(line + System.lineSeparator());
            }
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    public static void copyFolder(String srcFolder, String destFolder) throws IOException {
        File src_Folder = new File(srcFolder);
        File dest_Folder = new File(destFolder);
        if (!src_Folder.exists()) {
            System.out.println("源文件夹不存在或为空");
            return;
            }if (!dest_Folder.exists()){
            dest_Folder.mkdirs();
        }
            File[] src_Folder_File = src_Folder.listFiles();
            for (File file : src_Folder_File) {
                if (file.isFile()) {
                    String dest_fileName = file.getName();
                    try (FileReader fileReader = new FileReader(file);
                         BufferedReader bufferedReader =
                                 new BufferedReader(fileReader)) {
                        String Line;
                        File dest_file = new File(dest_Folder, dest_fileName);
                        try (FileWriter fileWriter = new FileWriter(dest_file);
                             PrintWriter printWriter = new PrintWriter(fileWriter)) {
                            while ((Line = bufferedReader.readLine()) != null) {
                                {
                                    printWriter.write(Line+System.lineSeparator());
                                    printWriter.flush();
                                }
                            }
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }else if (file.isDirectory()){
                    String src_folder_child = srcFolder+"/"+file.getName();
                    String dest_folder_child = destFolder+"/"+file.getName();
                    copyFolder(src_folder_child,dest_folder_child);
                }

            }
        }

    public static void search(File folder, String search) {
        if (!folder.exists()){
            System.out.println("目录不存在");
            return;
        }
        File folder_file[] = folder.listFiles();
        for (File file : folder_file) {
            if (file.isFile()) {
                try (FileReader fileReader = new FileReader(file);
                     BufferedReader bufferedReader = new BufferedReader(fileReader)) {
                    String Line;
                        while ((Line = bufferedReader.readLine()) !=null) {
                            if (Line.contains(search)) {
                                System.out.println("在该文件找到" + search + "该文件位置在" + file.getAbsolutePath());
                                break;
                            }
                        }

                } catch (IOException ioException) {
                    ioException.printStackTrace();
                }
            }
        if (file.isDirectory()){
            search(file,search);
        }
        }
    }


    public static void main(String[] args) throws IOException {
        //copyFile("C:/Users/zwb/Desktop/1.py","C:/Users/zwb/Desktop/test2.txt");
        //copyFolder("C:/Users/zwb/Desktop/src", "C:/Users/zwb/Desktop/dest");
        File folder =new File("C:/Users/zwb/Desktop/新建文件夹");
        search(folder,"Magic");
    }
}
