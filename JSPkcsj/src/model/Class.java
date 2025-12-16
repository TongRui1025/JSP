package model;

public class Class {
    private int id;
    private String className;
    private String department;
    private String counselor;

    public Class() {}

    public Class(String className, String department, String counselor) {
        this.className = className;
        this.department = department;
        this.counselor = counselor;
    }

    // getter和setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getCounselor() { return counselor; }
    public void setCounselor(String counselor) { this.counselor = counselor; }
}