package com.example.hospital.controller;

import com.example.hospital.service.PatientService;
import com.example.hospital.model.Patient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service){
        this.service = service;
    }

    @GetMapping
    public List<Patient> getAllPatientDetail(){
        return service.getAllPatients();
    }

    @GetMapping("/{patientId}")
    public Patient getPatientDetailById(@PathVariable Integer patientId){
        return service.getPatientById(patientId);
    }

    @PostMapping
    public Patient addpatientDetail(@RequestBody Patient patient){
        return service.addPatient(patient);
    }

    @PutMapping("/{patientId}")
    public Patient updatePatientDetail(@PathVariable Integer patientId,@RequestBody Patient patient){
        return service.updatePatient(patientId, patient);
    }

    @DeleteMapping("/{patientId}")
    public void deletePatientDetail(@PathVariable Integer patientId){
        service.deletePatient(patientId);
    }


}
