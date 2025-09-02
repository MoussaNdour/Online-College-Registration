package com.example.Gestion.des.Inscriptions.controller;

import com.example.Gestion.des.Inscriptions.form.UserForm;
import com.example.Gestion.des.Inscriptions.service.ServicesRegistration;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Registration {

    @Autowired
    ServicesRegistration services;

    @RequestMapping("/registration")
    public String registration(Model model){
        model.addAttribute("User",new UserForm());
        return "registration";
    }
    @RequestMapping("/confirmation")
    public String confirmation() {
        return "confirmation";
    }

    @PostMapping("/register")
    public String registration(@Valid @ModelAttribute("User") UserForm userForm, BindingResult results, HttpServletRequest request){
        if(results.hasErrors()){
            return "registration";
        }
        String confirmPassword=request.getParameter("confirmPassword");
        String passwordFilled=userForm.getPassword();
        if (!passwordFilled.equals(confirmPassword)) {
            results.reject("password.mismatch", "Le mot de passe n'est pas bien confirmé");
            return "registration";
        }

        String firstName=userForm.getFirstName();
        String familyName=userForm.getFamilyName();
        String email=userForm.getEmail();
        String password=userForm.getPassword();

        if(services.checkRegistration(email))
        {
            results.reject("email.exists", "Il existe deja un compte pour ce mail");
            return "registration";
        }
        else{
            services.createStudent(firstName,familyName,email,password);
        }

        return "redirect:/confirmation";
    }
}
