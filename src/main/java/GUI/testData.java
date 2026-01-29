package GUI;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class testData {
    public static void main(String[] args) {
        JFrame jFrame = new JFrame("APEX");
        jFrame.setSize(400, 300);
        File file = new File("d:/location1.txt");

        // 默认位置
        int x = 200;
        int y = 200;

        // --- 1. 读取位置 ---
        if (file.exists() && file.length() >= 8) {
            try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
                x = raf.readInt();
                y = raf.readInt();
                jFrame.setLocation(x, y);
            } catch (IOException e) {
                e.printStackTrace();
                jFrame.setLocation(x, y);
            }
        } else {
            jFrame.setLocation(x, y);
        }

        jFrame.setLayout(null);

        // --- 2. 保存位置 (使用 RandomAccessFile) ---
        // 使用 "rw" 模式：读写
        final RandomAccessFile raf;
        try {
            raf = new RandomAccessFile(file, "rw");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(jFrame, "无法创建保存文件");
            return;
        }

        Thread thread = new Thread("保存图形框位置") {
            public void run() {
                int lastX = -1;
                int lastY = -1;
                while (true) {
                    int currentX = jFrame.getX();
                    int currentY = jFrame.getY();

                    if (currentX != lastX || currentY != lastY) {
                        try {
                            // 关键点：将指针移回文件开头 (0位置)
                            raf.seek(0);

                            // 写入新数据，覆盖旧数据
                            raf.writeInt(currentX);
                            raf.writeInt(currentY);

                            // 强制写入磁盘
                            raf.getFD().sync();

                            lastX = currentX;
                            lastY = currentY;
                        } catch (IOException e) {
                            e.printStackTrace();
                            break;
                        }
                    }

                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        };
        thread.start();

        JButton jButton = new JButton("开始游戏");
        jButton.setBounds(50, 50, 280, 30);
        jFrame.add(jButton);

        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 确保关闭窗口时释放文件句柄
        jFrame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                try {
                    if (raf != null) raf.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });

        jFrame.setVisible(true);
    }
}
