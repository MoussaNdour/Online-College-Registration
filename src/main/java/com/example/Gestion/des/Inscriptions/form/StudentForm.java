package com.example.Gestion.des.Inscriptions.form;



public class StudentForm extends UserForm {

    private String level="Freshmen";
    private String studentCardNumber;
    private String speciality="Computer Science";

    public StudentForm(){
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

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }
}
