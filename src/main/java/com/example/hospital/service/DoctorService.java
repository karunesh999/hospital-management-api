package com.example.hospital.service;

import com.example.hospital.model.Doctor;
import com.example.hospital.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository repo;

    public DoctorService(DoctorRepository repo){
        this.repo = repo;
    }

    public List<Doctor> getAllDoctors(){
       return repo.findAll();
    }

    public Doctor getDoctorById(Integer id){
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

    public Doctor addDoctor(Doctor doctor){
        return repo.save(doctor);
    }

    public Doctor updateDoctor(Integer id, Doctor updatedDoctor){
        Doctor existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        existing.setName(updatedDoctor.getName());
        existing.setPhone(updatedDoctor.getPhone());
        existing.setSpecialization(updatedDoctor.getSpecialization());

        return repo.save(existing);
    }

    public void deleteDoctor(Integer id){
        if(!repo.existsById(id)){
            throw new RuntimeException("Doctor not found");
        }
        repo.deleteById(id);
    }
}
