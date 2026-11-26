package com.appointment.model;

import java.time.LocalDate;

public class Doctor {
    private Integer doctorId;
    private String doctorFullname;
    private LocalDate doctorDateOfBirth;
    private String doctorGender;
    private String doctorPhone;
    private String doctorAddress;
    private String doctorSpecialty;
    // Contructor
    public Doctor(){}
    public Doctor(Integer doctorId, String doctorFullname, LocalDate doctorDateOfBirth, 
    String doctorGender, String doctorPhone, String doctorAddress, String doctorSpecialty){
        this.doctorId = doctorId;
        this.doctorFullname = doctorFullname;
        this.doctorDateOfBirth = doctorDateOfBirth;
        this.doctorGender = doctorGender;
        this.doctorPhone = doctorPhone;
        this.doctorAddress = doctorAddress;
        this.doctorSpecialty = doctorSpecialty;
    }
    // Getter
    public Integer getDoctorId(){
        return doctorId;
    }
    public String getDoctorFullname(){
        return doctorFullname;
    }
    public LocalDate getDoctorDateOfBirth(){
        return doctorDateOfBirth;
    }
    public String getDoctorGender(){
        return doctorGender;
    }
    public String getDoctorPhone(){
        return doctorPhone;
    }
    public String getDoctorAddress(){
        return doctorAddress;
    }
    public String getDoctorSpecialty(){
        return doctorSpecialty;
    }
    // Setter
    public void setDoctorId(Integer doctorId){
        this.doctorId = doctorId;
    }
    public void setDoctorFullname(String doctorFullname){
        this.doctorFullname = doctorFullname;
    }
    public void setDoctorDateOfBirth(LocalDate doctorDateOfBirth){
        this.doctorDateOfBirth = doctorDateOfBirth;
    }
    public void setDoctorGender(String doctorGender){
        this.doctorGender = doctorGender;
    }
    public void setDoctorPhone(String doctorPhone){
        this.doctorPhone = doctorPhone;
    }
    public void setDoctorAddress(String doctorAddress){
        this.doctorAddress = doctorAddress;
    }
    public void setDoctorSpecialty(String doctorSpecialty){
        this.doctorSpecialty = doctorSpecialty;
    }
    @Override
    public String toString(){
        return "Doctor{\nDoctorId=" + doctorId + ",\nDoctorFullname='" + doctorFullname +
            "',\nDoctorDateOfBirth=" + doctorDateOfBirth + ",\nDoctorGender='" + doctorGender + 
            "',\nDoctorPhone='" + doctorPhone + "',\nDoctorAddress='" + doctorAddress + "',\nDoctorSpecialty='" +
            doctorSpecialty + "'\n}";
    }
}
