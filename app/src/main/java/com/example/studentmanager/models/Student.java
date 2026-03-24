package com.example.studentmanager.models;

public class Student {
    private String code;
    private String name;
    private String className;

    public Student() {}

    public Student(String code, String name, String className) {
        this.code = code;
        this.name = name;
        this.className = className;
    }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
}
