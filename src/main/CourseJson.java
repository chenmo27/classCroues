package main;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CourseJson {

    private static final Logger log = LogManager.getLogger(CourseJson.class);
    private String json;
    private final StringBuilder builder = new StringBuilder();

    public CourseJson(InputStreamReader inputStreamReader)throws IOException {
        UIManager.put("Label.font",new Font("楷体",Font.PLAIN,12));
        try (BufferedReader reader = new BufferedReader(inputStreamReader)) {
            String line;
            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }
        }
    }
    // 解析JSON内容
    public ArrayList<ArrayList<String>> getDayCourse(int day){
        ArrayList<ArrayList<String>> dayCourse=new ArrayList<>();

        try{
            if (builder==null){
                throw new Exception();
            }
        }catch (Exception e){
            log.log(Level.ERROR,"builder为空"+e);
            System.exit(0);
        }


        json = builder.toString();
        JSONObject jsonObject = JSON.parseObject(json);
        List day1=JSON.parseObject(jsonObject.get("day"+ day).toString(), List.class);
        for (Object s : day1) {
            JSONObject day1course = JSON.parseObject(String.valueOf(s));
            dayCourse.add(new ArrayList<>(){
                {
                    add(day1course.getString("name"));
                    add(day1course.getString("teacher"));
                    add(day1course.getString("place"));
                    add(day1course.getString("time"));
                    add(day1course.getString("whichClass"));
                }
            });
        }
        return dayCourse;
    }

    @Override
    public String toString() {
        return json;
    }
}