package com.appointment.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.appointment.model.Patient;
import com.appointment.repository.PatientRepository;
@Service
public class PatientService {
    private final PatientRepository patientRepository;
    public PatientService(PatientRepository patientRepository){
        this.patientRepository = patientRepository;
    }
    // Insert patient
    public Patient insertPatient(Patient patient){
        if (patientRepository.insertPatient(patient) > 0) {
            return patientRepository.selectPatientId(patient.getPatientId());
        }
       return null;
    }
    // Select patient
    public List<Patient> selectPatient(){
        return patientRepository.selectPatient();
    }
    // Select patient id
    public Patient selectPatientId(Integer id){
        return patientRepository.selectPatientId(id);
    }
    // Update patient
    public Patient updatePatient(Patient patient) {
        return patientRepository.updatePatient(patient);
    }
    // Delete patient
    public String deletePatient(Integer id) {
        if(patientRepository.deletePatient(id) > 0){
            return "Deleted.";
        }
        return "Couldn't delete.";
    }
}
