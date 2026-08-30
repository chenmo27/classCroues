package main;

import GUI.Window;

import javax.swing.*;
import java.time.LocalDate;


public class Main {
    public static void main(String[] args){
        System.out.println(CourseONE.getCourseONE().system(LocalDate.now().getDayOfWeek().getValue(), LocalDate.now(), CourseONE.getCourseONE().getWeekOfDate()));
       System.setProperty("file.encoding","UTF-8");
        System.setProperty("fastjson2.unsafe", "false");
        SwingUtilities.invokeLater(Window::new);
    }
}