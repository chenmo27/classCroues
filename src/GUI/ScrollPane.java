package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;

public class ScrollPane extends JScrollPane {
    public ScrollPane(JTextArea textArea) {
        super(textArea);
        setOpaque(false);
        setBackground(null);

        JScrollBar ver =getVerticalScrollBar();
        ver.setUI(new CustomScrollBarUI());
    }

    static class CustomScrollBarUI extends BasicScrollBarUI {
        private static final int THUMB_WIDTH = 10; // 滑块宽度
        private static final int ARC_WIDTH = 12; // 圆角宽度
        private static final int ARC_HEIGHT = 12; // 圆角高度

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.DARK_GRAY); // 滑块颜色
            int x = thumbBounds.x + (thumbBounds.width - THUMB_WIDTH) / 2;
            int y = thumbBounds.y;
            int width = THUMB_WIDTH;
            int height = thumbBounds.height;

            g2.fillRoundRect(x, y, width, height, ARC_WIDTH, ARC_HEIGHT);
            g2.dispose();
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(255,255,255,0)); // 轨道颜色
            g2.fillRoundRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height, ARC_WIDTH, ARC_HEIGHT);
            g2.dispose();
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
            return createZeroButton(); // 隐藏减少按钮
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return createZeroButton(); // 隐藏增加按钮
        }

        private JButton createZeroButton() {
            JButton button = new JButton();
            button.setPreferredSize(new Dimension(0, 0)); // 设置按钮大小为 0
            button.setMinimumSize(new Dimension(0, 0));
            button.setMaximumSize(new Dimension(0, 0));
            return button;
        }
    }


    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 绘制圆角矩形背景
        g2.setColor(getBackground());
        int arcHeight = 20;
        int arcWidth = 20;
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arcWidth, arcHeight);

        // 绘制圆角矩形边框
        g2.setColor(getForeground());
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arcWidth, arcHeight);

        g2.dispose();
        super.paintComponent(g);
    }
}
