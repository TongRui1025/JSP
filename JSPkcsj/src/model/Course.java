package model;

public class Course {
    private int id;
    private String courseName;
    private String teacher;
    private int credit;
    private String courseTime;

    public Course() {}

    public Course(String courseName, String teacher, int credit, String courseTime) {
        this.courseName = courseName;
        this.teacher = teacher;
        this.credit = credit;
        this.courseTime = courseTime;
    }

    // getter和setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public String getTeacher() { return teacher; }
    public void setTeacher(String teacher) { this.teacher = teacher; }
    public int getCredit() { return credit; }
    public void setCredit(int credit) { this.credit = credit; }
    public String getCourseTime() { return courseTime; }
    public void setCourseTime(String courseTime) { this.courseTime = courseTime; }
}