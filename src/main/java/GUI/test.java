package GUI;

import javax.swing.*;
import java.io.*;

public class test {
    public static void main(String[] args) throws IOException {
        JFrame jFrame = new JFrame("APEX");
        jFrame.setSize(400,300);
        //保存位置数据的文件位置
        File file = new File("d:/location.txt");
        try (FileReader fileReader = new FileReader(file);
             BufferedReader bufferedReader = new BufferedReader(fileReader)){
                if (file.length() != 0) {
                    String readLine;
                    int x = 0;
                    int y = 0;
                    while ((readLine = bufferedReader.readLine()) != null&&readLine.length()!=0) {
                        x = Integer.parseInt(readLine.trim().split(",")[0]);
                        y = Integer.parseInt(readLine.trim().split(",")[1]);
                    }
                    jFrame.setLocation(x, y);
                } else {
                    jFrame.setLocation(200, 200);
                }
        }
        jFrame.setLayout(null);
        //创建字符输出流
        FileWriter fileWriter = new FileWriter(file);
        Thread thread = new Thread("保存图形框位置"){
            public void run(){
                while (true){
                    int x = jFrame.getX();
                    int y = jFrame.getY();
                    try {
                        fileWriter.write(""+x+","+y+System.lineSeparator());
                        //及时将位置数据保存
                        fileWriter.flush();

                        Thread.sleep(100);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        };
        thread.start();
        JButton jButton = new JButton("开始游戏");
        jButton.setBounds(50,50,280,30);
        jFrame.add(jButton);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setVisible(true);
    }
}
