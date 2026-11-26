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

import com.appointment.model.Patient;
import com.appointment.service.PatientService;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientService patientService;
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }
    // Create patient
    @PostMapping
    public ResponseEntity<Patient> insertPatient(@RequestBody Patient patient){
        return ResponseEntity.status(201).body(patientService.insertPatient(patient));
    }
    // Select patient
    @GetMapping
    public ResponseEntity<List<Patient>> selectPatient() {
        return ResponseEntity.ok(patientService.selectPatient());
    }
    // Select patient id
    @GetMapping("/{id}")
    public ResponseEntity<Patient> selectPatient(@PathVariable Integer id) {
        return ResponseEntity.ok(patientService.selectPatientId(id));
    }
    // Update patient
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Integer id, @RequestBody Patient patient) {
        patient.setPatientId(id);
        return ResponseEntity.ok(patientService.updatePatient(patient));
    }
    // Delete patient
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePatient(@PathVariable Integer id) {
        return ResponseEntity.ok(patientService.deletePatient(id));
    }
     
}
