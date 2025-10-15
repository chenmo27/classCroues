package main;

import GUI.Window;

import javax.swing.*;


public class Main {
    public static void main(String[] args){
        System.setProperty("file.encoding","UTF-8");
        System.setProperty("fastjson2.unsafe", "false");
        SwingUtilities.invokeLater(Window::new);
    }
}