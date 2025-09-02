package com.example.Gestion.des.Inscriptions.entity;

public class Student extends User{

    private String level="L3 Informatique";
    private String studentCardNumber;

    public Student(){
        super();
        this.setRole("Student");
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getStudentCardNumber() {
        return studentCardNumber;
    }

    public void setStudentCardNumber(String studentCardNumber) {
        this.studentCardNumber = studentCardNumber;
    }
}
