package main;

import GUI.Panel;
import GUI.Window;
import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;
import javax.swing.*;
import java.io.File;
import java.nio.file.Path;


public class Main {
    public static void main(String[] args){
        System.setProperty("file.encoding","UTF-8");
        System.setProperty("fastjson2.unsafe", "false");
        SwingUtilities.invokeLater(Window::new);
    }
}