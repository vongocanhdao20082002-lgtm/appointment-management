package com.appointment.controller;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.appointment.model.Appointment;
import com.appointment.service.AppointmentService;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    private final AppointmentService appointmentService;
    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }
    // Create Appointment
    @PostMapping
    public ResponseEntity<Appointment> insertAppointment(@RequestBody Appointment appointment){
        return ResponseEntity.status(201).body(appointmentService.insertAppointment(appointment));
    }
    // Select Appointment
    @GetMapping
    public ResponseEntity<List<Appointment>> selectAppointment() {
        return ResponseEntity.ok(appointmentService.selectAppointment());
    }
    // Select Appointment id
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> selectAppointment(@PathVariable Integer id) {
        return ResponseEntity.ok(appointmentService.selectAppointmentId(id));
    }
    // Update Appointment
    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable Integer id, @RequestBody Appointment appointment) {
        appointment.setAppointmentId(id);
        return ResponseEntity.ok(appointmentService.updateAppointment(appointment));
    }
    // Delete Appointment
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAppointment(@PathVariable Integer id) {
        return ResponseEntity.ok(appointmentService.deleteAppointment(id));
    }
     
}