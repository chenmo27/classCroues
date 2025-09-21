package main;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import kc.Class;
import kc.*;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;

import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Stream;


public class CourseONE{
    private Class one = null;
    private Class two = null;
    private Class three = null;
    private Class four = null;
    private Class five = null;
    private static final CourseONE courseONE = new CourseONE();
    private final LocalDate startDate = LocalDate.of(2025, 9, 1);
    private LocalDate endDate = LocalDate.now();
    private StringBuffer time;
    /**
     * 防止产生空指针异常
     */
    private boolean DO = true;

    CourseJson courseJson;
    ArrayList<ArrayList<String>> course;
    private CourseONE() {
        try {
            courseJson=new CourseJson(new File("course.json"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        time=system(DONOT);
    }

    public static CourseONE getCourseONE() {
        return courseONE;
    }

    /**
     * 当前是第几周
     */
    public int getWeekOfDate() {
        long day = ChronoUnit.DAYS.between(startDate, endDate);
        return (int) (day / 7) + 1;
    }

    private void clearCourse(){
        one=null;
        two=null;
        three=null;
        four=null;
        five=null;
    }

    /**
     * 返回一天的课程以及时间
     */
    public ArrayList<Class> getDayOfCourse() {
        if (DO){
            return null;
        }
        clearCourse();
        system(RDAY);
        ArrayList<Class> arr = new ArrayList<>();
        int week = getWeekOfDate();
        if (one != null) {
            if (one.hasCourse(week)){
                arr.add(one);
            }
        }
        if (two != null) {
            if (two.hasCourse(week)){
                arr.add(two);
            }
        }
        if (three != null) {
            if (three.hasCourse(week)){
                arr.add(three);
            }
        }
        if (four != null) {
            if (four.hasCourse(week)){
                arr.add(four);
            }
        }
        return arr;
    }
    private final int DONOT=0;
    private final int ADAY=1;
    private final int RDAY=-1;
    /**
     * 判断今天是周几并执行printCourse
     */
    public StringBuffer system(int DAY) {
//        int a=switch (DAY){
//            case 0 -> DONOT;
//            case 1 -> ADAY;
//            case -1 -> RDAY;
//            default -> 0;
//        };
        int a=1;
        DO = false;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH时mm分ss秒 EEE");
        System.out.println(sdf.format(new Date()));
        Calendar cal = Calendar.getInstance();

        int day=cal.get(Calendar.DAY_OF_WEEK);
        switch (day){
            case 6:
                return new StringBuffer("周末！");
            case 7:
                day=1;
                break;
            default:
                break;
        }
        course=courseJson.getDayCourse(day);
        for (int i = 0; i < course.size(); i++) {
            ArrayList<String> temporaryVariable=course.get(i);
            //把json二维的课程时间拆分成一维的list
            JSONArray jsonObject=JSON.parseArray(temporaryVariable.get(3));
            ArrayList<String> time=new ArrayList<>();
            for (int i1 = 0; i1 < jsonObject.size(); i1++) {
                JSONArray innerArray = jsonObject.getJSONArray(i1);
                for (int j = 0; j < innerArray.size(); j++) {
                    time.add(innerArray.getString(j));
                }
            }

            JSONArray objects=JSONArray.parseArray(temporaryVariable.get(4));

            objects.forEach(
                    object-> timePicker(object.toString(),new Course(temporaryVariable.get(0),temporaryVariable.get(1),temporaryVariable.get(2),time))
            );

        }
        return printCourse();
    }

    /**
     * 判断当前周数当前节有木有课
     */
    private StringBuffer printCourse() {
        int week = getWeekOfDate();
        int dayOfWeek =LocalDate.now().getDayOfWeek().getValue();
        StringBuffer sb = new StringBuffer();
        LocalDate now = LocalDate.now();
        if(now.getDayOfWeek().getValue() == 7){
            week+=1;
            dayOfWeek=1;
        }else {
            dayOfWeek+=1;
        }
        int month = now.getMonthValue();
        int day = now.getDayOfMonth() + 1;

        sb.append("@所有人\n(软件w1班)同学: 明天(").append(month).append("月").append(day).append("日").append(" 周").append(dayOfWeek).append(")").append("课程安排如下:\n");
        Map<String,Boolean> booleanMap=new HashMap<>(7);
        booleanMap.put("one",false);
        booleanMap.put("two",false);
        booleanMap.put("three",false);
        booleanMap.put("four",false);
        booleanMap.put("five",false);
        booleanMap.put("morning",false);
        booleanMap.put("afternoon",false);

        if (one != null) {
            if (one.hasCourse(week)) {
                booleanMap.put("one",true);
                booleanMap.put("morning",true);
            }
        }
        if (two != null) {
            if (two.hasCourse(week)) {
                booleanMap.put("two",true);
                booleanMap.put("morning",true);
            }
        }


        if (three != null) {
            if (three.hasCourse(week)) {
                booleanMap.put("three",true);
                booleanMap.put("afternoon",true);
            }
        }
        if (four != null) {
            if (four.hasCourse(week)) {
                booleanMap.put("four",true);
                booleanMap.put("afternoon",true);
            }
        }
        if (five != null) {
            if (five.hasCourse(week)) {
                booleanMap.put("five",true);
            }
        }


        if (booleanMap.get("morning")) {
            sb.append("上午⬆️\n");
        }
        if (two != null && one != null && one.name.equals(two.name) && booleanMap.get("one") || booleanMap.get("two")) {
            sb.append(one.printMessage());
            sb.append("第一节: 8:40-9:20\n第二节: 9:30-10:10\n第三节: 10:30-11:10\n第四节: 11:20-12:00\n");
            booleanMap.put("one", false);
            booleanMap.put("two", false);
        }
        if (booleanMap.get("one")){
            sb.append(one.printMessage());
            sb.append("第一节: 8:40-9:20\n第二节: 9:30-10:10\n");
        }
        if (booleanMap.get("two")){
            sb.append(two.printMessage());
            sb.append("第三节: 10:30-11:10\n第四节: 11:20-12:00\n");
        }

        if (booleanMap.get("afternoon")) {
            sb.append("下午⬇️\n");
        }
        if (three != null && four != null && four.name.equals(three.name)) {
            if (three == four) {
                sb.append(three.printMessage());
                sb.append("第五节: 14:30-15:10\n第六节: 15:20-16:00\n第七节: 16:10-16:50\n第八节: 17:00-17:40\n");
                return sb;
            }
        }
        if (booleanMap.get("three")){
            sb.append(three.printMessage());
            sb.append("第五节: 14:30-15:10\n第六节: 15:20-16:00\n");
        }
        if (booleanMap.get("four")){
            sb.append(four.printMessage());
            sb.append("第七节: 16:10-16:50\n第八节: 17:00-17:40\n");
        }
        if (booleanMap.get("five")){
            sb.append(five.printMessage());
            sb.append("第九节: 19:00-19:40\n第十节: 19:50-20:30\n");
        }
        return sb;
    }

    private void timePicker(String count,Course course){
        switch (count){
            case "1":
                  one=course;
                  break;
            case "2":
                  two=course;
                  break;
            case "3":
                  three=course;
                  break;
            case "4":
                  four=course;
                  break;
            case "5":
                  five=course;
                  break;
            default:
                System.err.println("时间选择错误");
                  break;
        }
    }


    public StringBuffer getTime() {
        return time;
    }

    public Class getOne() {
        return one;
    }

    public Class getTwo() {
        return two;
    }

    public Class getThree() {
        return three;
    }

    public Class getFour() {
        return four;
    }

    public Class getFive() {
        return five;
    }
}
