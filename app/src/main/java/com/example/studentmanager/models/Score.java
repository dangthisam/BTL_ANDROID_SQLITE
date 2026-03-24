package com.example.studentmanager.models;

public class Score {
    private int id;
    private String codeStudent;
    private String subject;
    private double score;

    public Score() {}

    public Score(int id, String codeStudent, String subject, double score) {
        this.id = id;
        this.codeStudent = codeStudent;
        this.subject = subject;
        this.score = score;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCodeStudent() { return codeStudent; }
    public void setCodeStudent(String codeStudent) { this.codeStudent = codeStudent; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }
}
