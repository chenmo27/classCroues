package main;

import GUI.Panel;
import GUI.Window;
import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;
import javax.swing.*;
import java.io.File;
import java.nio.file.Path;


public class Main {

    /**
     * 读取供全局使用的配置文件
     */
    public static Config config= ConfigFactory.parseFile(new File("classCroues-main\\Application.conf"));
    public static void main(String[] args){
        if (config.isEmpty()){
            System.err.println("未找到配置文件");
            System.exit(1);
        }
        System.setProperty("file.encoding","UTF-8");
        Main.config.getInt("time.startTimeYear");
        System.setProperty("fastjson2.unsafe", "false");
        SwingUtilities.invokeLater(Window::new);
    }
}