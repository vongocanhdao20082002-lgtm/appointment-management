package com.appointment.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.appointment.model.Doctor;
import com.appointment.repository.DoctorRepository;
@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;
    public DoctorService(DoctorRepository doctorRepository){
        this.doctorRepository = doctorRepository;
    }
    // Insert Doctor
    public Doctor insertDoctor(Doctor doctor){
        if (doctorRepository.insertDoctor(doctor) > 0) {
            return doctorRepository.selectDoctorId(doctor.getDoctorId());
        }
       return null;
    }
    // Select Doctor
    public List<Doctor> selectDoctor(){
        return doctorRepository.selectDoctor();
    }
    // Select Doctor id
    public Doctor selectDoctorId(Integer id){
        return doctorRepository.selectDoctorId(id);
    }
    // Update Doctor
    public Doctor updateDoctor(Doctor doctor) {
        return doctorRepository.updateDoctor(doctor);
    }
    // Delete Doctor
    public String deleteDoctor(Integer id) {
        if(doctorRepository.deleteDoctor(id) > 0){
            return "Deleted.";
        }
        return "Couldn't delete.";
    }
}