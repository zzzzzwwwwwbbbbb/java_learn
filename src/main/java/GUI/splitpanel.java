package GUI;

import javax.swing.*;
import java.awt.*;

public class splitpanel {
    public static void main(String[] args) {
        // 1. 主窗口（固定尺寸，避免null布局问题）
        JFrame frame = new JFrame("LOL英雄展示");
        frame.setSize(600, 400); // 放大窗口，避免内容被挤压
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // 2. 左侧面板（垂直布局，按钮竖着排，避免遮挡）
        JPanel panel_left = new JPanel();
        panel_left.setBackground(Color.LIGHT_GRAY);
        panel_left.setLayout(new BoxLayout(panel_left, BoxLayout.Y_AXIS)); // 垂直布局
        JButton btnGaren = new JButton("盖伦");
        JButton btnTimoo = new JButton("提莫");
        JButton btnAnnie = new JButton("安妮");
        // 按钮间距，确保能点击到
        panel_left.add(Box.createVerticalStrut(30));
        panel_left.add(btnGaren);
        panel_left.add(Box.createVerticalStrut(15));
        panel_left.add(btnTimoo);
        panel_left.add(Box.createVerticalStrut(15));
        panel_left.add(btnAnnie);

        // 3. 右侧面板（关键：强制null布局，让图片能显示）
        JPanel panel_right = new JPanel();
        panel_right.setBackground(Color.WHITE);
        panel_right.setLayout(null); // 必须加！否则图片无法定位

        // 4. 图片加载 + 校验（重点：路径一定要对！）
        // ==== 请确认下面的路径是你图片的真实路径 ====
        ImageIcon iconGaren = new ImageIcon("C:/Users/zwb/Desktop/garen.jpeg");
        ImageIcon iconTimoo = new ImageIcon("C:/Users/zwb/Desktop/timoo.jpeg");
        ImageIcon iconAnnie = new ImageIcon("C:/Users/zwb/Desktop/annie.jpeg");

        // 校验图片是否加载成功（弹框提示，快速定位路径问题）
        if (iconGaren.getImageLoadStatus() != MediaTracker.COMPLETE) {
            JOptionPane.showMessageDialog(null, "盖伦图片加载失败！\n路径：C:/Users/zwb/Desktop/gareen.png");
        }
        if (iconTimoo.getImageLoadStatus() != MediaTracker.COMPLETE) {
            JOptionPane.showMessageDialog(null, "提莫图片加载失败！\n路径：C:/Users/zwb/Desktop/timoo.png");
        }
        if (iconAnnie.getImageLoadStatus() != MediaTracker.COMPLETE) {
            JOptionPane.showMessageDialog(null, "安妮图片加载失败！\n路径：C:/Users/zwb/Desktop/annie.png");
        }

        // 5. 图片标签（固定位置，确保能看到）
        JLabel lblGaren = new JLabel(iconGaren);
        JLabel lblTimoo = new JLabel(iconTimoo);
        JLabel lblAnnie = new JLabel(iconAnnie);
        // 设置标签位置和大小（null布局下生效）
        lblGaren.setBounds(20, 20, 200, 200);
        lblTimoo.setBounds(20, 20, 200, 200);
        lblAnnie.setBounds(20, 20, 200, 200);
        // 初始全部隐藏
        lblGaren.setVisible(false);
        lblTimoo.setVisible(false);
        lblAnnie.setVisible(false);

        panel_right.add(lblGaren);
        panel_right.add(lblTimoo);
        panel_right.add(lblAnnie);

        // 6. 按钮点击事件（逻辑极简，只显示当前图片）
        btnGaren.addActionListener(e -> {
            lblGaren.setVisible(true);
            lblTimoo.setVisible(false);
            lblAnnie.setVisible(false);
        });
        btnTimoo.addActionListener(e -> {
            lblTimoo.setVisible(true);
            lblGaren.setVisible(false);
            lblAnnie.setVisible(false);
        });
        btnAnnie.addActionListener(e -> {
            lblAnnie.setVisible(true);
            lblGaren.setVisible(false);
            lblTimoo.setVisible(false);
        });

        // 7. 分割面板（调整分隔线位置，避免遮挡左侧按钮）
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panel_left, panel_right);
        splitPane.setDividerLocation(150); // 增大左侧宽度，确保按钮能点击
        frame.setContentPane(splitPane);

        // 8. 显示窗口（最后执行）
        frame.setVisible(true);
    }
}