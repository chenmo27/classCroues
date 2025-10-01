package GUI;

import javax.swing.*;
import java.awt.*;

public class Window extends JFrame {
    public Window() {
        super("明日课表");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        Panel panel = new Panel();
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel background=new JLabel(loadImageFromResources("GUI/background.png"));
        background.setBounds(0,0,getWidth(),getHeight());

        JLayeredPane layeredPane=getLayeredPane();
        layeredPane.add(background,JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(panel,JLayeredPane.PALETTE_LAYER);

        UIManager.put("Label.font",new Font("微软雅黑",Font.PLAIN,12));
        setVisible(true);
    }

    private ImageIcon loadImageFromResources(String path) {
        java.net.URL imgUrl = getClass().getClassLoader().getResource(path);
        if (imgUrl != null) {
            Image image = new ImageIcon(imgUrl).getImage();
            Image scaledImage = image.getScaledInstance(getWidth(), getHeight(), Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImage);
        } else {
            System.err.println("图片未找到: " + path);
            return null;
        }
    }

}
