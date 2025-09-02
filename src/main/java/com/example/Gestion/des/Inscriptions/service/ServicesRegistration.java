package com.example.Gestion.des.Inscriptions.service;

import com.example.Gestion.des.Inscriptions.entity.Admin;
import com.example.Gestion.des.Inscriptions.entity.Student;
import com.example.Gestion.des.Inscriptions.repository.DatabaseManagement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ServicesRegistration {
    @Value("${previousNumber}")
    int number;

    @Autowired
    DatabaseManagement database;


    public boolean checkRegistration(String email){
        return database.checkUser(email);
    }


    public void createStudent(String firstName, String familyName, String email, String password){
        Student student=new Student();
        student.setFirstName(firstName);
        student.setFamilyName(familyName);
        student.setEmail(email);
        student.setPassword(password);

        this.provideCardNumber(student);
        database.saveStudent(student);
    }

    public void createAdmin(String firstName, String familyName, String email, String password){
        Admin admin=new Admin();
        admin.setFirstName(firstName);
        admin.setFamilyName(familyName);
        admin.setEmail(email);
        admin.setPassword(password);

        database.saveAdmin(admin);
    }

    public void provideCardNumber(Student student){
        number++;
        String CardNumber="20210ATX"+number;
        student.setStudentCardNumber(CardNumber);
    }
}
