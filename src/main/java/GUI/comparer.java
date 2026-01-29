package GUI;

import javax.swing.*;
import java.awt.*;

public class comparer {
    public static void main(String[] args) {
        JFrame frame = new JFrame("计算器");
        frame.setSize(500,500);
        frame.setLocation(200,200);
        frame.setLayout(new GridLayout(4,5,8,8));

        String[] arr={"7","8","9","/","sq","4","5","6","*","%","1","2","3","-","1/x","0","+/-",".","+","="};
        for (int i = 0; i < 20; i++) {
            frame.add(new JButton(arr[i]));
        }
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
