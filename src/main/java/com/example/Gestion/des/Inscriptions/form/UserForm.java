package com.example.Gestion.des.Inscriptions.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class UserForm {
    @NotBlank(message="The firstName field must be filled")
    private String firstName;
    @NotBlank(message="The familyName field must be filled")
    private String familyName;
    @Pattern(regexp = "^[\\w\\.-]+@[\\w\\.-]+\\.\\w{2,}$",message="This email is not valid")
    private String email;
    @Size(min=8,max=30, message="Le mot de passe doit avoir une longeur comprise entre 8 et 30 characteres")
    private String password;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date_de_naissance;

    private String role;

    public UserForm(){

    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getFamilyName() {
        return familyName;
    }

    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Date getDate_de_naissance() {
        return date_de_naissance;
    }

    public void setDate_de_naissance(Date date_de_naissance) {
        this.date_de_naissance = date_de_naissance;
    }
}
