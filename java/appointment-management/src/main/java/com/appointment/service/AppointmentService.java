package com.appointment.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.appointment.model.Appointment;
import com.appointment.repository.AppointmentRepository;
@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    public AppointmentService(AppointmentRepository appointmentRepository){
        this.appointmentRepository = appointmentRepository;
    }
    // Insert Appointment
    public Appointment insertAppointment(Appointment appointment){
        if (appointmentRepository.insertAppointment(appointment) > 0) {
            return appointmentRepository.selectAppointmentId(appointment.getAppointmentId());
        }
       return null;
    }
    // Select Appointment
    public List<Appointment> selectAppointment(){
        return appointmentRepository.selectAppointment();
    }
    // Select Appointment id
    public Appointment selectAppointmentId(Integer id){
        return appointmentRepository.selectAppointmentId(id);
    }
    // Update Appointment
    public Appointment updateAppointment(Appointment appointment) {
        return appointmentRepository.updateAppointment(appointment);
    }
    // Delete Appointment
    public String deleteAppointment(Integer id) {
        if(appointmentRepository.deleteAppointment(id) > 0){
            return "Deleted.";
        }
        return "Couldn't delete.";
    }
}