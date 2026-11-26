package com.appointment.model;

import java.time.LocalDateTime;

public class Appointment {
    private Integer appointmentId;
    private Integer patientId;   
    private Integer doctorId; 
    private LocalDateTime appointmentDatetime;
    private String appointmentReason;
    private String appointmentStatus;
    private LocalDateTime appointmentCreatedAt;
    // Contructor
    public Appointment(){}
    public Appointment(Integer appointmentId, Integer patientId, Integer doctorId, LocalDateTime appointmentDatetime,
        String appointmentReason, String appointmentStatus, LocalDateTime appointmentCreatedAt){
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDatetime = appointmentDatetime;
        this.appointmentReason = appointmentReason;
        this.appointmentStatus = appointmentStatus;
        this.appointmentCreatedAt = appointmentCreatedAt;
    }
    // Getter
    public Integer getAppointmentId(){
        return appointmentId;
    }
    public Integer getPatientId(){
        return patientId;
    }
    public Integer getDoctorId(){
        return doctorId;
    }
    public LocalDateTime getAppointmentDatetime(){
        return appointmentDatetime;
    }
    public String getAppointmentReason(){
        return appointmentReason;
    }
    public String getAppointmentStatus(){
        return appointmentStatus;
    }
    public LocalDateTime getAppointmentCreatedAt(){
        return appointmentCreatedAt;
    }
    // Setter
    public void setAppointmentId(Integer appointmentId){
        this.appointmentId = appointmentId;
    }
    public void setPatientId(Integer patientId){
        this.patientId = patientId;
    }
    public void setDoctorId(Integer doctorId){
        this.doctorId = doctorId;
    }
    public void setAppointmentDatetime(LocalDateTime appointmentDatetime){
        this.appointmentDatetime = appointmentDatetime;
    }
    public void setAppointmentReason(String appointmentReason){
        this.appointmentReason = appointmentReason;
    }
    public void setAppointmentStatus(String appointmentStatus){
        this.appointmentStatus = appointmentStatus;
    }
    public void setAppointmentCreatedAt(LocalDateTime appointmentCreatedAt){
        this.appointmentCreatedAt = appointmentCreatedAt;
    }
    @Override
    public String toString(){
        return "Appointment{\nAppointmentId=" + appointmentId + "',\nPatientId=" + patientId + ",\nDoctorId=" + doctorId + ",\nAppointmentDatetime='" + appointmentDatetime + 
            "',\nAppointmentReason='" + appointmentReason + "',\nAppointmentStatus='" + appointmentStatus + "',\nAppointmentCreatedAt='" +
            appointmentCreatedAt + "'\n}";
    }
}
