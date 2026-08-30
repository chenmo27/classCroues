package main;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;
import kc.Class;
import kc.Course;
import org.apache.logging.log4j.LogManager;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class CourseONE {
    private static final org.apache.logging.log4j.Logger log = LogManager.getLogger(CourseONE.class);
    private Class one = null;
    private Class two = null;
    private Class three = null;
    private Class four = null;
    private Class five = null;
    private Class six = null;
    public static Config config;

    static {
        config = ConfigFactory.load();
        config = ConfigFactory.parseResources("config/Application.conf");
        if (config.isEmpty()) {
            log.error("config is null");
            System.exit(0);
        }
    }

    private static final CourseONE courseONE = new CourseONE();
    private final LocalDate endDate = LocalDate.now();
    private StringBuffer time;

    private final LocalDate startDate = LocalDate.of(config.getInt("time.startTimeYear"), config.getInt("time.startTimeMonth"), config.getInt("time.startTimeDay"));

    /**
     * 防止产生空指针异常
     */
    private boolean DO = true;

    private CourseJson courseJson;
    private ArrayList<ArrayList<String>> course;
    private Logger logger = Logger.getLogger(CourseONE.class.getName());

    private CourseONE() {
        UIManager.put("Label.font", new Font("楷体", Font.PLAIN, 12));
        try {
            courseJson = new CourseJson(new InputStreamReader(Objects.requireNonNull(CourseONE.class.getResourceAsStream(config.getString("address.course")))));
        } catch (IOException e) {
            logger.log(Level.SEVERE, "无法找到文件", e);
        }

        LocalDate localDate = LocalDate.now();
        System.out.println("当前是第" + getWeekOfDate() + "周");
        time = system(localDate.getDayOfWeek().getValue(), LocalDate.now(), getWeekOfDate());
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

    private void clearCourse() {
        one = null;
        two = null;
        three = null;
        four = null;
        five = null;
        six = null;
    }

    /**
     * 返回一天的课程以及时间
     */
    public ArrayList<Class> getDayOfCourse(int DAY_OF_WEEK, LocalDate now, int week) {
        if (DO) {
            DO = false;
            return null;
        }
        clearCourse();
        system(DAY_OF_WEEK, now, week);
        ArrayList<Class> arr = new ArrayList<>();
        isCourseNull(one,week,arr);
        isCourseNull(two,week,arr);
        isCourseNull(three,week,arr);
        isCourseNull(four,week,arr);
        isCourseNull(five,week,arr);
        isCourseNull(six,week,arr);
        return arr;
    }
    private void isCourseNull(Class number, int week, ArrayList<Class> arr){
        if (number != null){
            if (number.hasCourse(week)){
                arr.add(number);
            }
        }
    }

    /**
     * 判断今天是周几并执行printCourse
     */
    public StringBuffer system(int DAY_OF_WEEK, LocalDate now, int week) {
        DO = false;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH时mm分ss秒 EEE");
        System.out.println(sdf.format(new Date()));


        int day = DAY_OF_WEEK;
        if(day==7){
            day=1;
        }else {
            day++;
        }
        /*switch (day) {
            case 0, 7, 8:
                day = 1;
                break;
            case 6:
                return new StringBuffer("周末！");
            default:
                break;
        }*/
        course = courseJson.getDayCourse(2);
        for (int i = 0; i < course.size(); i++) {
            ArrayList<String> temporaryVariable = course.get(i);
            //把json二维的课程时间拆分成一维的list
            JSONArray jsonObject = JSON.parseArray(
                    temporaryVariable.get(
                            CourseJsonField.COURSE_WEEK_TIME.getIndex()
                    )
            );
            ArrayList<String> time = new ArrayList<>();
            for (int i1 = 0; i1 < jsonObject.size(); i1++) {
                JSONArray innerArray = jsonObject.getJSONArray(i1);
                for (int j = 0; j < innerArray.size(); j++) {
                    time.add(innerArray.getString(j));
                }
            }

            Course tempCourse=new Course(temporaryVariable.get(0), temporaryVariable.get(1), temporaryVariable.get(2), time);

            JSONArray objects = JSONArray.parseArray(
                    temporaryVariable.get(
                            CourseJsonField.COURSE_WHICHCLASS.getIndex()
                    ));


            for (Object object : objects) {
                if (tempCourse.hasCourse(week)){
                    timePicker(object.toString(),tempCourse);
                }
            }

        }

        int dayOfWeek = now.getDayOfWeek().getValue();
        int month = now.getMonthValue();
        int day1 = now.getDayOfMonth() + 1;

        if (now.getDayOfWeek().getValue() == 7) {
            week += 1;
            dayOfWeek = 1;
        } else {
            dayOfWeek += 1;
        }
        return printCourse(week, dayOfWeek, month, day1);
    }


    /**
     * 判断当前周数当前节有木有课
     */
    private StringBuffer printCourse(int week, int dayOfWeek, int month, int day) {
        StringBuffer sb = new StringBuffer();
        Map<String, Boolean> booleanMap = new HashMap<>(8);
        booleanMap.put("one", false);
        booleanMap.put("two", false);
        booleanMap.put("three", false);
        booleanMap.put("four", false);
        booleanMap.put("five", false);
        booleanMap.put("six",false);
        booleanMap.put("morning", false);
        booleanMap.put("afternoon", false);
        booleanMap.put("night", false);
        booleanMap.put("head", false);


        if (one != null) {
            if (one.hasCourse(week)) {
                booleanMap.put("one", true);
                booleanMap.put("morning", true);
                booleanMap.put("head", true);
            }
        }
        if (two != null) {
            if (two.hasCourse(week)) {
                booleanMap.put("two", true);
                booleanMap.put("morning", true);
                booleanMap.put("head", true);
            }
        }
        if (three != null) {
            if (three.hasCourse(week)) {
                booleanMap.put("three", true);
                booleanMap.put("afternoon", true);
                booleanMap.put("head", true);
            }
        }
        if (four != null) {
            if (four.hasCourse(week)) {
                booleanMap.put("four", true);
                booleanMap.put("afternoon", true);
                booleanMap.put("head", true);
            }
        }
        if (five != null) {
            if (five.hasCourse(week)) {
                booleanMap.put("five", true);
                booleanMap.put("night", true);
                booleanMap.put("head", true);
            }
        }

        if (six != null) {
            if (six.hasCourse(week)) {
                booleanMap.put("six", true);
                booleanMap.put("night", true);
                booleanMap.put("head", true);
            }
        }

        if (booleanMap.get("head")) {
            sb.append("@所有人\n(软件w1班)同学: 明天(").append(month).append("月").append(day).append("日").append(" 周").append(dayOfWeek).append(")").append("课程安排如下:\n");
        }

        if (booleanMap.get("morning")) {
            sb.append("上午⬆️\n");
        }
        if (two != null && one != null && one.name.equals(two.name) && booleanMap.get("one") || booleanMap.get("two")) {
            sb.append(one.printMessage());
            sb.append("第一节: 8:00-8:45\n第二节: 8:55-9:40\n第三节: 10:05-10:50\n第四节: 11:00-11:45\n");
            booleanMap.put("one", false);
            booleanMap.put("two", false);
        }
        if (booleanMap.get("one")) {
            sb.append(one.printMessage());
            sb.append("第一节: 8:00-8:45\n第二节: 8:55-9:40\n");
        }
        if (booleanMap.get("two")) {
            sb.append(two.printMessage());
            sb.append("第三节: 10:05-10:50\n第四节: 11:00-11:45\n");
        }
        System.out.println();
        if (booleanMap.get("afternoon")) {
            sb.append("下午⬇️\n");
        }
        if (three != null && four != null && four.name.equals(three.name)) {
            sb.append(three.printMessage());
            sb.append("第五节: 14:00-14:45\n第六节: 14:55-15:40\n第七节: 16:05-16:50\n第八节: 17:00-17:45\n");
            booleanMap.put("three", false);
            booleanMap.put("four", false);
        }
        if (booleanMap.get("three")) {
            sb.append(three.printMessage());
            sb.append("第五节: 14:00-14:45\n第六节: 14:55-15:40\n");
        }
        if (booleanMap.get("four")) {
            sb.append(four.printMessage());
            sb.append("第七节: 16:05-16:50\n第八节: 17:00-17:45\n");
        }
        if (booleanMap.get("night")){
            sb.append("晚上⬇️\n");
        }
        if (booleanMap.get("five")) {
            sb.append(five.printMessage());
            sb.append("第九节: 19:00-19:45\n第十节: 19:55-20:40\n");
        }
        if (booleanMap.get("six")) {
            sb.append(six.printMessage());
            sb.append("第十一节: 20:50-21:35\n第十二节: 21:45-22:30\n");
        }
        if (!booleanMap.get("head")) {
            return sb.append("没课!");
        }
        return sb;
    }

    private void timePicker(String count, Course course) {
        switch (count) {
            case "1":
                one = course;
                break;
            case "2":
                two = course;
                break;
            case "3":
                three = course;
                break;
            case "4":
                four = course;
                break;
            case "5":
                five = course;
                break;
            case "6":
                six = course;
                break;
            default:
                System.err.println("时间选择错误");
                break;
        }
    }

    public void setCourseJsonFile(InputStreamReader inputStreamReader) throws IOException {
        courseJson = new CourseJson(inputStreamReader);
    }

    public void setTime(StringBuffer time) {
        this.time = time;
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

    public Class getSix() {
        return six;
    }
}
