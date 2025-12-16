package model;

public class Student {
    private int id;
    private String sno;
    private String name;
    private String gender;
    private int classId;
    private String className; // 用于显示班级名称
    private String phone;
    private String email;

    // 构造方法
    public Student() {}

    public Student(String sno, String name, String gender, int classId, String phone, String email) {
        this.sno = sno;
        this.name = name;
        this.gender = gender;
        this.classId = classId;
        this.phone = phone;
        this.email = email;
    }

    // getter和setter方法
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getSno() { return sno; }
    public void setSno(String sno) { this.sno = sno; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public int getClassId() { return classId; }
    public void setClassId(int classId) { this.classId = classId; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}