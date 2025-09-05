package com.example.Gestion.des.Inscriptions.entity;

import com.example.Gestion.des.Inscriptions.service.ServicesRegistration;
import org.springframework.beans.factory.annotation.Autowired;

public class Student extends User{

    private String level="Freshmen";
    private String studentCardNumber;
    private String speciality="Computer Science";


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

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }


}
