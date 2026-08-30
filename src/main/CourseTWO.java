package main;

import kc.Class;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class CourseTWO {
    private final ArrayList<Class> arr;
    private final CourseONE courseONE = CourseONE.getCourseONE();
    private static final LocalDateTime localDate = LocalDateTime.now();


    public static void main(String[] args) {
    }

    public CourseTWO() {
        UIManager.put("Label.font",new Font("楷体",Font.PLAIN,12));
        LocalDate now = LocalDate.now();
        arr = courseONE.getDayOfCourse(now.getDayOfWeek().getValue(),LocalDate.now(), courseONE.getWeekOfDate());
    }

    /**
     * 拼接字符串
     * @return StringBuffer
     */
    public StringBuffer queryTime(){
        StringBuffer sb = new StringBuffer();
        int count=0;
        if (arr.isEmpty()){
            return sb.append("当前无课");
        }
        sb.append("当前时间为:\n");

        int j=1;
        for (int i=1 ;i<arr.size()+1;i++) {
            Class aClass = arr.get(i-1);

            //防止下标越界
            if(i==arr.size()){
                count--;
                j--;
            }
            if (aClass == courseONE.getOne() && arr.get(j)== courseONE.getTwo()){
                if (ifTime(8, 0, 8, 45)) {
                    sb.append(aClass.printMessage());
                }
                if (ifTime(8, 55, 9, 40)) {
                    sb.append(aClass.printMessage());
                }
                if (ifTime(10, 5, 10, 50)) {
                    sb.append(aClass.printMessage());
                }
                if (ifTime(11, 0, 11, 45)) {
                    sb.append(aClass.printMessage());
                }
                count++;
                break;
            }
            if (aClass == courseONE.getOne()) {
                if (ifTime(8, 0, 8, 45)) {
                    sb.append(aClass.printMessage());
                }
                if (ifTime(8, 55, 9, 40)) {
                    sb.append(aClass.printMessage());
                }
                count++;
            }
            if (aClass == courseONE.getTwo()) {
                if (ifTime(10, 5, 10, 50)) {
                    sb.append(aClass.printMessage());
                }
                if (ifTime(11, 0, 11, 45)) {
                    sb.append(aClass.printMessage());
                }
                count++;
            }
            if (aClass ==courseONE.getThree() && arr.get(j) == courseONE.getFour()){
                if (ifTime(14, 0, 14, 45)) {
                    sb.append(aClass.printMessage());
                }
                if (ifTime(14, 55, 15, 40)) {
                    sb.append(aClass.printMessage());
                }
                if (ifTime(16, 5, 16, 50)) {
                    sb.append(aClass.printMessage());
                }
                if (ifTime(17, 0, 17, 45)) {
                    sb.append(aClass.printMessage());
                }
                count++;
                break;
            }
            if (aClass == courseONE.getThree()) {
                if (ifTime(14, 0, 14, 45)) {
                    sb.append(aClass.printMessage());
                }
                if (ifTime(14, 55, 15, 40)) {
                    sb.append(aClass.printMessage());
                }
                count++;
            }
            if (aClass == courseONE.getFour()) {
                if (ifTime(16, 5, 16, 50)) {
                    sb.append(aClass.printMessage());
                }
                if (ifTime(17, 0, 17, 45)) {
                    sb.append(aClass.printMessage());
                }
                count++;
            }
            if (aClass == courseONE.getFive()) {
                if (ifTime(19, 0, 19, 45)) {
                    sb.append(aClass.printMessage());
                }
                if (ifTime(19, 55, 20, 40)) {
                    sb.append(aClass.printMessage());
                }
                count++;
            }
            if (aClass == courseONE.getSix()) {
                if (ifTime(20, 50, 21, 35)) {
                    sb.append(aClass.printMessage());
                }
                if (ifTime(21, 45, 22, 30)) {
                    sb.append(aClass.printMessage());
                }
                count++;
            }
            // 检查是否存在下一个对象
//            if (i < arr.size()-1) {
//                Class nextClass = arr.get(count + 1);
//                // 这里可以对下一个对象进行操作
//                sb.append("\n下一节课程是: \n").append(nextClass.printMessage());
//                return sb;
//            }else {
//                sb.append("\n今天没课了");
//            }
            j++;
        }
        if (sb.indexOf("课程")==-1){
            sb.append("空闲时间");
        }else {
            Class nextClass = arr.get(count);
            sb.append("\n下一节课程是: \n").append(nextClass.printMessage());
        }
        return sb;
    }

    private boolean ifTime(int startH, int startM, int endH, int endM) {
        LocalDateTime start = LocalDateTime.of(localDate.getYear(), localDate.getMonth(), localDate.getDayOfMonth(), startH, startM);
        LocalDateTime end = LocalDateTime.of(localDate.getYear(), localDate.getMonth(), localDate.getDayOfMonth(), endH, endM);
        return localDate.isAfter(start) && localDate.isBefore(end);
    }
}
