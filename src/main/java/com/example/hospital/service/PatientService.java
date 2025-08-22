package com.example.hospital.service;

import com.example.hospital.model.Patient;
import com.example.hospital.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private final PatientRepository repo;

    public PatientService(PatientRepository repo){
        this.repo = repo;
    }

    public List<Patient> getAllPatients(){
        return repo.findAll();
    }

    public Patient getPatientById(int id){
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient Not found"));
    }

    public Patient addPatient(Patient patient){
        return repo.save(patient);
    }

    public Patient updatePatient(Integer id, Patient updatedPatient){
        Patient existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient Not Found"));
        existing.setName(updatedPatient.getName());
        existing.setAge(updatedPatient.getAge());
        existing.setGender(updatedPatient.getGender());
        existing.setPhone(updatedPatient.getPhone());

        return repo.save(existing);
    }

    public void deletePatient(Integer id){
        if(!repo.existsById(id)){
            throw new RuntimeException("Patient Not Found");
        }
        repo.deleteById(id);
    }

}
