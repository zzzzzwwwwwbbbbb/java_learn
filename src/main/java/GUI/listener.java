package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class listener {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(listener::img_set);
    }

    public static void img_set() {
        JFrame jFrame = new JFrame("图片的显示和隐藏");
        jFrame.setSize(500, 400);
        jFrame.setLocation(400, 400);
        jFrame.setLayout(null);
        JLabel jLabel = new JLabel();
        ImageIcon imageIcon = new ImageIcon("C:/Users/zwb/Desktop/1.png");
        jLabel.setIcon(imageIcon);
        jLabel.setBounds(100, 50, 250, 200);
        // 关键修改1：让标签可获取焦点（否则键盘事件无法触发）
        jLabel.setFocusable(true);
        JButton jButton = new JButton("隐藏图片");
        jButton.setBounds(150, 300, 100, 30);
        //按钮监听
        jButton.addActionListener(new ActionListener() {
            //将图片在显示中的情况设为假
            boolean flag = false;
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!flag) {
                    jLabel.setVisible(false);
                    jButton.setText("显示图片");
                    flag = !flag;
                }else {
                    jLabel.setVisible(true);
                    jButton.setText("隐藏图片");
                    flag = !flag;
                }
            }
        });
        //键盘监听
        jFrame.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                }
            @Override
            public void keyPressed(KeyEvent e) {

                int keycode = e.getKeyCode();
                switch (keycode){
                    //按下左键
                    case KeyEvent.VK_LEFT:jLabel.setLocation(jLabel.getX()-10,jLabel.getY());
                    break;
                    //按下上键
                    case KeyEvent.VK_UP:jLabel.setLocation(jLabel.getX(),jLabel.getY()-10);
                    break;
                    //按下右键
                    case KeyEvent.VK_RIGHT:jLabel.setLocation(jLabel.getX()+10,jLabel.getY());
                    break;
                    //按下下键
                    case KeyEvent.VK_DOWN:jLabel.setLocation(jLabel.getX(),jLabel.getY()+10);
                    break;
                }
            }
            @Override
            public void keyReleased(KeyEvent e) {
            }
        });
            jFrame.add(jLabel);
            jFrame.add(jButton);
            jFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            jFrame.setVisible(true);
        // 关键缺失代码：让JFrame主动获取键盘焦点！
        jFrame.requestFocusInWindow();
        // 可选：如果还是不行，再添加这行（强制窗口聚焦）
        jFrame.setFocusableWindowState(true);
        }
    }
