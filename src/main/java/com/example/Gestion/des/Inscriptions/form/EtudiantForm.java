package com.example.Gestion.des.Inscriptions.form;



public class EtudiantForm extends UserForm {

    private String level;
    private String studentCardNumber;

    public EtudiantForm(){
        super();
        this.setRole("Student");
    }
}
