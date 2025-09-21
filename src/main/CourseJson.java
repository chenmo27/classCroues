package main;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;


import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CourseJson {

    private String json;
    private StringBuilder builder = new StringBuilder();
    public CourseJson(File file) throws IOException {
        // 正确读取文件内容
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }
        }
    }
    // 解析JSON内容
    public ArrayList<ArrayList<String>> getDayCourse(int day){
        ArrayList<ArrayList<String>> dayCourse=new ArrayList<>();
        if (builder==null){
            System.err.println("builder为空");
            return null;
        }
        if (day<=0 || day>=6){
            System.err.println("day参数错误");
            return null;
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