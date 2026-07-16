package com.example.demo.entity;
public class CourseSchedule {
    private Integer id; private Integer classroomId; private String courseName;
    private String teacher; private String weekDay; private String timeSlot;
    private Integer startWeek; private Integer endWeek; private String classroomName;
    public Integer getId() { return id; } public void setId(Integer v) { this.id = v; }
    public Integer getClassroomId() { return classroomId; } public void setClassroomId(Integer v) { this.classroomId = v; }
    public String getCourseName() { return courseName; } public void setCourseName(String v) { this.courseName = v; }
    public String getTeacher() { return teacher; } public void setTeacher(String v) { this.teacher = v; }
    public String getWeekDay() { return weekDay; } public void setWeekDay(String v) { this.weekDay = v; }
    public String getTimeSlot() { return timeSlot; } public void setTimeSlot(String v) { this.timeSlot = v; }
    public Integer getStartWeek() { return startWeek; } public void setStartWeek(Integer v) { this.startWeek = v; }
    public Integer getEndWeek() { return endWeek; } public void setEndWeek(Integer v) { this.endWeek = v; }
    public String getClassroomName() { return classroomName; } public void setClassroomName(String v) { this.classroomName = v; }
}
