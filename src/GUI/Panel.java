package GUI;

import javax.swing.*;
import main.CourseInterface;
import main.CourseONE;
import main.CourseTWO;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Panel extends JPanel {
    private final CourseTWO CourseTWO = new CourseTWO();
    private final Button button = new Button("Cope");
    private final Text textArea = new Text();
    private final Text2 textArea2 = new Text2();
    private final ScrollPane scrollPane;
    private final String time=CourseONE.getCourseONE().getTime().toString();
    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH时mm分ss秒 EEE");
    private final Timer timer;

    public Panel() {
        setLayout(null);
        setSize(800, 500);
        setBackground(null);
        setOpaque(false);
        add(text());
        scrollPane=new ScrollPane(textArea);
        add(scrollPane());
        add(text2());
        add(button());
        button.addActionListener(e -> {
            StringSelection selection = new StringSelection(time);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, selection);
            JOptionPane.showMessageDialog(null, "Cope!");
        });


        timer = new Timer(1000, e -> {
            JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
            int scrollPosition = verticalScrollBar.getValue();
            textArea.setText(time + "\n当前时间:" + sdf.format(new Date()));
            SwingUtilities.invokeLater(() -> verticalScrollBar.setValue(scrollPosition));
            repaint();
        });
        timer.start();
    }

    private ScrollPane scrollPane() {
        scrollPane.setLocation(10,10);
        scrollPane.setSize((getWidth()/2)-40, getHeight()-150);
        scrollPane.setBackground(new Color(255, 255, 255,100));
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setOpaque(false);
        scrollPane.getHorizontalScrollBar().setOpaque(false);
        scrollPane.setBorder(null);
        return scrollPane;
    }
    private JButton button() {
        button.setText("Cope");
        button.setLocation((textArea.getWidth()/3)+15,getHeight()-110);
        button.setSize(100, 40);
        button.setBackground(new Color(255, 255, 255,100));
        return button;
    }
    private JTextArea text() {
        textArea.setLocation(10,10);
        textArea.setFont(new Font("微软", Font.BOLD, 15));
        textArea.setSize((getWidth()/2)-40, getHeight()-150);
        textArea.setBackground(new Color(255, 255, 255,0));
        textArea.setLineWrap(true);
        textArea.setEditable(false);
        textArea.setWrapStyleWord(true);
        return textArea;
    }
    private JTextArea text2(){
        textArea2.setLocation(textArea.getWidth()+35,10);
        textArea2.setSize((getWidth()/2)-20,getHeight()-150);
        textArea2.setFont(new Font("微软", Font.BOLD, 15));
        textArea2.setText(CourseTWO.queryTime().toString());
        textArea2.setBackground(new Color(255, 255, 255,100));
        textArea2.setLineWrap(true);
        textArea2.setEditable(false);
        return textArea2;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.fillRoundRect(textArea.getWidth()+37, 30,5,getHeight()-100,5,5);
    }
}
