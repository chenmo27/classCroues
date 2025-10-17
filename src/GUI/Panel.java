package GUI;

import javax.swing.*;

import main.CourseONE;
import main.CourseTWO;
import main.Main;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class Panel extends JPanel {
    static {
        UIManager.put("Label.font", new Font("楷体", Font.PLAIN, 12));
    }

    private final CourseTWO CourseTWO = new CourseTWO();
    private final JButton buttonWithCopy = new Button("Cope");
    private final JButton buttonWithPrint = new Button("Print");
    private final Text textArea = new Text();
    private final Text2 textArea2 = new Text2();
    private final JTextField textField = new textField("月");
    private final JTextField textField1 = new textField("周");
    private final JTextField textField2 = new textField("日");
    private final ScrollPane scrollPane;
    private final String time = CourseONE.getCourseONE().getTime().toString();
    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH时mm分ss秒 EEE");
    private final Timer timer;

    public Panel() {
        UIManager.put("Label.font", new Font("楷体", Font.PLAIN, 12));
        setLayout(null);
        setSize(800, 500);
        setBackground(null);
        setOpaque(false);
        add(text());
        scrollPane = new ScrollPane(textArea);
        add(scrollPane());
        add(textFieldWeek());
        add(textFieldWeek1());
        add(textFieldWeek2());
        add(buttonWithPrint());
        add(text2());
        add(buttonWithCopy());
        buttonWithCopy.addActionListener(e -> {
            StringSelection selection = new StringSelection(CourseONE.getCourseONE().getTime().toString());
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, selection);
            JOptionPane.showMessageDialog(null, "Cope!");
        });
        buttonWithPrint.addActionListener(e -> {
            int month = 0;
            int day = 0;
            int week = 0;
            try {
                month = Integer.parseInt(textFieldWeek().getText());
                day = Integer.parseInt(textFieldWeek2().getText());
                week = Integer.parseInt(textFieldWeek1().getText());
                if (!(month > 0 && month < 12) && !(day > 0 && day < 31) && !(week > 0 && week < 6)) {
                    throw new Exception("请输入正确的时间!");
                }
                CourseONE getCourseONE = CourseONE.getCourseONE();
                LocalDate date = LocalDate.of(LocalDate.now().getYear(), month, day);
                CourseONE.getCourseONE().setTime(getCourseONE.system(date.getDayOfWeek().getValue(), date, week));
                StringSelection selection = new StringSelection(CourseONE.getCourseONE().getTime().toString());
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, selection);

                // 使用自定义按钮的对话框
                Object[] options = {"复制"};
                JOptionPane.showOptionDialog(null,
                        CourseONE.getCourseONE().getTime().toString(),
                        "提示",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.INFORMATION_MESSAGE,
                        null,
                        options,
                        options[0]);

            } catch (Exception e1) {
                JOptionPane.showMessageDialog(null, "请输入正确的时间");
            }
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

    private JTextField textFieldWeek1() {
        textField1.setLocation(textArea.getWidth() + 130, CourseONE.config.getInt("GUI.lineHeight"));
        textField1.setSize(80, 40);
        textField1.setBackground(new Color(255, 255, 255, 100));
        return textField1;
    }

    private JTextField textFieldWeek2() {
        textField2.setLocation(textArea.getWidth() + 225, CourseONE.config.getInt("GUI.lineHeight"));
        textField2.setSize(80, 40);
        textField2.setBackground(new Color(255, 255, 255, 100));
        return textField2;
    }

    private JTextField textFieldWeek() {
        textField.setLocation(textArea.getWidth() + 35, CourseONE.config.getInt("GUI.lineHeight"));
        textField.setSize(80, 40);
        textField.setBackground(new Color(255, 255, 255, 100));
        return textField;
    }

    private ScrollPane scrollPane() {
        scrollPane.setLocation(10, CourseONE.config.getInt("GUI.lineHeight"));
        scrollPane.setSize((getWidth() / 2) - 40, getHeight() - 150);
        scrollPane.setBackground(new Color(255, 255, 255, 100));
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setOpaque(false);
        scrollPane.getHorizontalScrollBar().setOpaque(false);
        scrollPane.setBorder(null);
        return scrollPane;
    }

    private JButton buttonWithCopy() {
        buttonWithCopy.setText("Cope");
        buttonWithCopy.setLocation((textArea.getWidth() / 3) + 15, getHeight() - 110);
        buttonWithCopy.setSize(100, 40);
        buttonWithCopy.setBackground(new Color(255, 255, 255, 100));
        return buttonWithCopy;
    }

    private JButton buttonWithPrint() {
        buttonWithPrint.setText("Print");
        buttonWithPrint.setLocation(textArea.getWidth() + 320, CourseONE.config.getInt("GUI.lineHeight"));
        buttonWithPrint.setSize(80, 40);
        buttonWithPrint.setBackground(new Color(255, 255, 255, 100));
        return buttonWithPrint;
    }

    private JTextArea text() {
        textArea.setLocation(10, 10);
        textArea.setFont(new Font("微软", Font.BOLD, 15));
        textArea.setSize((getWidth() / 2) - 40, getHeight() - 150);
        textArea.setBackground(new Color(255, 255, 255, 0));
        textArea.setLineWrap(true);
        textArea.setEditable(false);
        textArea.setWrapStyleWord(true);
        return textArea;
    }

    private JTextArea text2() {
        textArea2.setLocation(textArea.getWidth() + 35, 60);
        textArea2.setSize((getWidth() / 2) - 20, getHeight() - 200);
        textArea2.setFont(new Font("微软", Font.BOLD, 15));
        textArea2.setText(CourseTWO.queryTime().toString());
        textArea2.setBackground(new Color(255, 255, 255, 100));
        textArea2.setLineWrap(true);
        textArea2.setEditable(false);
        return textArea2;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.fillRoundRect(textArea.getWidth() + 20, 30, 5, getHeight() - 100, 5, 5);
    }
}
