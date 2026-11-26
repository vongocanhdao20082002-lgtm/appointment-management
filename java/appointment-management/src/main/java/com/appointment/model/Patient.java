package com.appointment.model;

import java.time.LocalDate;

public class Patient {
    private Integer patientId;
    private String patientFullname;
    private LocalDate patientDateOfBirth;
    private String patientGender;
    private String patientPhone;
    private String patientAddress;
    // Contructor
    public Patient(){}
    public Patient(Integer patientId, String patientFullname, LocalDate patientDateOfBirth, 
    String patientGender, String patientPhone, String patientAddress){
        this.patientId = patientId;
        this.patientFullname = patientFullname;
        this.patientDateOfBirth = patientDateOfBirth;
        this.patientGender = patientGender;
        this.patientPhone = patientPhone;
        this.patientAddress = patientAddress;
    }
    // Getter
    public Integer getPatientId(){
        return patientId;
    }
    public String getPatientFullname(){
        return patientFullname;
    }
    public LocalDate getPatientDateOfBirth(){
        return patientDateOfBirth;
    }
    public String getPatientGender(){
        return patientGender;
    }
    public String getPatientPhone(){
        return patientPhone;
    }
    public String getPatientAddress(){
        return patientAddress;
    }
    // Setter
    public void setPatientId(Integer patientId){
        this.patientId = patientId;
    }
    public void setPatientFullname(String patientFullname){
        this.patientFullname = patientFullname;
    }
    public void setPatientDateOfBirth(LocalDate patientDateOfBirth){
        this.patientDateOfBirth = patientDateOfBirth;
    }
    public void setPatientGender(String patientGender){
        this.patientGender = patientGender;
    }
    public void setPatientPhone(String patientPhone){
        this.patientPhone = patientPhone;
    }
    public void setPatientAddress(String patientAddress){
        this.patientAddress = patientAddress;
    }
    @Override
    public String toString(){
        return "Patient{\npatientId=" + patientId + ",\npatientFullname='" + patientFullname +
            "',\npatientDateOfBirth=" + patientDateOfBirth + ",\npatientGender='" + patientGender + 
            "',\npatientPhone='" + patientPhone + "',\npatientAddress='" + patientAddress + "'\n}";
    }
}
