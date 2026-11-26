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

import com.appointment.model.Doctor;
import com.appointment.service.DoctorService;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    private final DoctorService doctorService;
    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }
    // Create Doctor
    @PostMapping
    public ResponseEntity<Doctor> insertDoctor(@RequestBody Doctor doctor){
        return ResponseEntity.status(201).body(doctorService.insertDoctor(doctor));
    }
    // Select Doctor
    @GetMapping
    public ResponseEntity<List<Doctor>> selectDoctor() {
        return ResponseEntity.ok(doctorService.selectDoctor());
    }
    // Select Doctor id
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> selectDoctor(@PathVariable Integer id) {
        return ResponseEntity.ok(doctorService.selectDoctorId(id));
    }
    // Update Doctor
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Integer id, @RequestBody Doctor Doctor) {
        Doctor.setDoctorId(id);
        return ResponseEntity.ok(doctorService.updateDoctor(Doctor));
    }
    // Delete Doctor
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDoctor(@PathVariable Integer id) {
        return ResponseEntity.ok(doctorService.deleteDoctor(id));
    }
     
}