package com.example.Gestion.des.Inscriptions.controller;

import com.example.Gestion.des.Inscriptions.entity.Admin;
import com.example.Gestion.des.Inscriptions.entity.Registration;
import com.example.Gestion.des.Inscriptions.entity.Student;
import com.example.Gestion.des.Inscriptions.entity.User;
import com.example.Gestion.des.Inscriptions.form.StudentForm;
import com.example.Gestion.des.Inscriptions.service.ServicesRegistration;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.thymeleaf.TemplateEngine;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Date;

@Controller
public class RequestsManagement {

    @Autowired
    ServicesRegistration services;

    @Autowired
    private TemplateEngine templateEngine;

    @RequestMapping("/")
    public String index(HttpServletRequest request,Model model){
        HttpSession session= request.getSession(false);
        if(session==null){
            return "redirect:/connection";
        }
        else {
            Student student=(Student)session.getAttribute("user");
            model.addAttribute("student",student);
            model.addAttribute("isRegistred",services.checkStudentRegistration(student));
            return "index";
        }
    }
    @RequestMapping("/disconnect")
    public String disconnect(HttpServletRequest request){
        HttpSession session=request.getSession(false);
        session.invalidate();
        return "redirect:/connection";
    }

    @RequestMapping("/registration")
    public String registration(Model model){
        model.addAttribute("student",new StudentForm());
        return "registration";
    }

    @PostMapping("/register")
    public String registration(@Valid @ModelAttribute("student") StudentForm studentForm, BindingResult results, HttpServletRequest request){
        if(results.hasErrors()){
            return "registration";
        }
        String confirmPassword=request.getParameter("confirmPassword");
        String passwordFilled=studentForm.getPassword();
        if (!passwordFilled.equals(confirmPassword)) {
            results.reject("password.mismatch", "Le mot de passe n'est pas bien confirmé");
            return "registration";
        }

        String firstName=studentForm.getFirstName();
        String familyName=studentForm.getFamilyName();
        String email=studentForm.getEmail();
        String password=studentForm.getPassword();
        String level=studentForm.getLevel();
        String speciality=studentForm.getSpeciality();
        Date date_de_naissance=studentForm.getDate_de_naissance();

        if(services.checkRegistration(email))
        {
            results.reject("email.exists", "Il existe deja un compte pour ce mail");
            return "registration";
        }
        else{
            services.createStudent(firstName,familyName,email,password,level,speciality,date_de_naissance);
        }

        return "redirect:/confirmation";
    }

    @RequestMapping("/connection")
    public String connection(){

        return "connection";
    }

    @PostMapping("/connect")
    public String connect(HttpServletRequest request, Model model){
        String email=request.getParameter("email");
        String password=request.getParameter("password");

        User user=services.connection(email,password);
        if(user==null){
            model.addAttribute("error","L'adresse mail ou le mot de passe est incorrecte");
            return "connection";
        } else if (user instanceof Student) {
            Student student=(Student)user;

            HttpSession session=request.getSession(true);
            session.setAttribute("user",student);
        } else if (user instanceof Admin) {
            Admin admin=(Admin) user;

            HttpSession session=request.getSession(true);
            session.setAttribute("user",admin);
        }

        return "redirect:/";
    }

    @RequestMapping("/schooling")
    public String schooling(){

        return "schooling";
    }

    @RequestMapping("/profile")
    public String profile(Model model, HttpServletRequest request){
        Student student=(Student)request.getSession(false).getAttribute("user");
        model.addAttribute("studentInfos",new StudentForm());
        model.addAttribute("student",student);

        return "profile";
    }

    @PostMapping("/registerStudent")
    public String registerStudent(HttpServletRequest request){
        String payment_method=request.getParameter("payment_method");
        boolean pay_now= Boolean.parseBoolean(request.getParameter("pay-now"));
        Registration registration=new Registration();
        registration.setStudent((Student)request.getSession(false).getAttribute("user"));
        registration.setPaymentMethod(payment_method);
        registration.setPaymentDate(new Date());

        services.registerRegistration(registration);


        return "redirect:/";
    }
    @PostMapping("/changesStudent")
    public String changeStudentInfo(@Valid @ModelAttribute("studentInfos") StudentForm studentForm, BindingResult result,HttpServletRequest request){
        String firstName=studentForm.getFirstName();
        String familyName=studentForm.getFamilyName();
        String email=studentForm.getEmail();
        String speciality=studentForm.getSpeciality();
        Date date_de_naissance=studentForm.getDate_de_naissance();


        return "profile";
    }

    @RequestMapping("/registrationCertificate")
    public ResponseEntity<byte[]> getCertificateRegistration(HttpServletRequest request){

        Student student =(Student) request.getSession(false).getAttribute("user");

        byte[] pdfBytes = services.generatePdf(student);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=certificate.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }
}
