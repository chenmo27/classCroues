package main;

public enum CourseJsonField {
    COURSE_NAME(0),
    COURSE_TEACHER(1),
    COURSE_WEEK_TIME(3),
    COURSE_PLACE(2),
    COURSE_WHICHCLASS(4);

    private int index;

    CourseJsonField(int index){
        this.index=index;
    }

    public int getIndex(){
        return index;
    }
}
