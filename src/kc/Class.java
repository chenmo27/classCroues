package kc;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public abstract class Class {
    public String name;
    public String teacher;
    public String place = "";
    public ArrayList<String> time;

    public Class(String name, String teacher, String place, ArrayList<String> time) {
        UIManager.put("Label.font",new Font("楷体",Font.PLAIN,12));
        this.name = name;
        this.teacher = teacher;
        this.place = place;
        this.time = time;
    }
    /**
     * 时间格式为"int","int";
     */
    public void addTime(String addtime, String addtime2) {
        if (addtime == null) {
            System.out.println("输入时间为空");
            return;
        }
        if (addtime2 == null) {
            System.out.println("输入时间为空");
            return;
        }
        try {
            Integer.valueOf(addtime);
            Integer.valueOf(addtime2);
        } catch (NumberFormatException e) {
            System.out.println("非数字");
            return;
        }
        time.add(addtime);
        time.add(addtime2);
    }


    public boolean hasCourse(int week) {
        boolean flag = false;
        if (time.isEmpty()) {
            return false;
        }
            for (int i = 0; i < time.size(); i += 2) {
                if (Integer.parseInt(time.get(i)) <= week && Integer.parseInt(time.get(i + 1)) >= week) {
                    flag = true;
                    break;
                }
            }
        
        return flag;
    }


    public String printMessage() {
        if ("".equals(place)) {
            return "error";
        }
        return "课程:" + name + "\n" + "教师:" + teacher + "\n" + "地点:" + place + "\n";
    }
}
