package GUI;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class textField extends JTextField {
    private boolean isHint;
    public textField(String inputMassage){
        super.setText(inputMassage);
        setBorder(null);
        setOpaque(false);
        this.isHint=true;
        setForeground(Color.GRAY);

        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (isHint) {
                    setText("");
                    setForeground(Color.BLACK);
                    isHint = false;
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (getText().isEmpty()) {
                    setText(inputMassage);
                    setForeground(Color.GRAY);
                    isHint = true;
                }
            }
        });
    }
    @Override
    public String getText() {
        return isHint ? "" : super.getText();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 绘制圆角矩形背景
        g2.setColor(getBackground());
        int arcHeight = 15;
        int arcWidth = 15;
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arcWidth, arcHeight);

        // 绘制圆角矩形边框
        g2.setColor(getForeground());
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arcWidth, arcHeight);

        g2.dispose();
        super.paintComponent(g);
    }

}
