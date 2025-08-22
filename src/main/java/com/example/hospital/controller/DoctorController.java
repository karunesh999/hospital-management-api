package com.example.hospital.controller;

import com.example.hospital.model.Doctor;
import com.example.hospital.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

    private final DoctorService service;

    public DoctorController(DoctorService service){
        this.service = service;
    }

    @GetMapping
    public List<Doctor> getDoctorDetails(){
        return service.getAllDoctors();
    }

    @GetMapping("/{doctorId}")
    public Doctor getDoctorDetailById (@PathVariable Integer doctorId){
        return service.getDoctorById(doctorId);
    }

    @PostMapping
    public Doctor addDoctorDetails (@RequestBody Doctor doctor){
        return service.addDoctor(doctor);
    }

    @PutMapping("/{doctorId}")
    public Doctor updateDoctorDetails (@PathVariable Integer doctorId,@RequestBody Doctor doctor){
        return service.updateDoctor(doctorId, doctor);
    }

    @DeleteMapping("/{doctorId}")
    public void deleteDoctorDetails (@PathVariable Integer doctorId){
         service.deleteDoctor(doctorId);
    }

}
