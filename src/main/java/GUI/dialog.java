package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class dialog {
    public static void main(String[] args) {
        JFrame frame = new JFrame("主窗口");
        frame.setSize(500,500);
        frame.setLocation(500,500);
        frame.setLayout(null);
        JButton button = new JButton("打开一个模态窗口");
        button.setSize(200,100);
        button.setLocation(50,50);
        frame.add(button);


        JDialog dialog = new JDialog(frame);
        dialog.setTitle("这是一个模态窗口");
        dialog.setSize(250,250);
        dialog.setLocation(100,100);
        dialog.setModal(true);
        dialog.setLayout(null);
        JButton button_dia = new JButton("锁定大小");
        button_dia.setSize(100,50);
        button_dia.setLocation(50,50);
        dialog.add(button_dia);
        button_dia.addActionListener(new ActionListener() {
            //未锁定窗口为假
            boolean flag = false;
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!flag){
                    dialog.setResizable(false);
                    button_dia.setText("解锁大小");
                    flag = !flag;
                }else {
                    dialog.setResizable(true);
                    button_dia.setText("锁定大小");
                    flag = !flag;
                }
            }
        });
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.setVisible(true);
            }
        });
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
