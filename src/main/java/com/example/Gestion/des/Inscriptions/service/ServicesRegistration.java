package com.example.Gestion.des.Inscriptions.service;

import com.example.Gestion.des.Inscriptions.entity.Admin;
import com.example.Gestion.des.Inscriptions.entity.Registration;
import com.example.Gestion.des.Inscriptions.entity.Student;
import com.example.Gestion.des.Inscriptions.entity.User;
import com.example.Gestion.des.Inscriptions.repository.DatabaseManagement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import java.io.ByteArrayOutputStream;

@Service
public class ServicesRegistration {
    @Value("${previousNumber}")
    int number;

    @Autowired
    DatabaseManagement database;

    @Autowired
    private TemplateEngine templateEngine;

    public boolean checkRegistration(String email){
        return database.checkUser(email);
    }


    public Student createStudent(String firstName, String familyName, String email, String password, String level, String speciality, java.util.Date date_de_naissance){
        System.out.println("service appele");

        Student student=new Student();
        student.setFirstName(firstName);
        student.setFamilyName(familyName);
        student.setEmail(email);
        student.setPassword(password);
        student.setLevel(level);
        student.setSpeciality(speciality);
        student.setDate_de_naissance(date_de_naissance);

        this.provideCardNumber(student);
        database.saveStudent(student);

        return student;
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
    
    public User connection(String email, String password){
        return database.connection(password,email);
    }

    public void registerRegistration(Registration registration){
        database.saveRegistration(registration);
    }

    public boolean checkStudentRegistration(Student student){
        return database.checkRegistration(student);
    }


    public byte[] generatePdf(Student student) {
        Registration registration=database.getRegistration(student);
        Context context = new Context();
        context.setVariable("registration", registration);

        // Génère le HTML avec Thymeleaf
        String html = templateEngine.process("student-pdf", context);

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();
            builder.withHtmlContent(html, "");
            builder.toStream(out);
            builder.run();
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Erreur génération PDF", e);
        }
    }
}
