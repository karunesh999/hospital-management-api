package com.example.hospital.controller;

import com.example.hospital.model.Appointment;
import com.example.hospital.repository.AppointmentRepository;
import com.example.hospital.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {
    private AppointmentService service;

    public AppointmentController(AppointmentService service){
        this.service = service;
    }

    @GetMapping
    public List<Appointment> getAllApppintmentsDetail(){
        return service.getAllAppointments();
    }

    @GetMapping("/{appointmentId}")
    public Appointment getAppointmentDetailById(@PathVariable Integer appointmentId){
        return service.getAppointmentById(appointmentId);
    }

    @PostMapping("/patientID/{patientId}/doctorID/{doctorId}")
    public Appointment createAppointment(@PathVariable Integer patientId, Integer doctorId, @RequestBody Appointment appointment){
        return service.createAppointment(patientId, doctorId, appointment);
    }

    @PutMapping("/appointmentID/{appointmentId}/pateint/{patientId}/doctor/{doctorId}/")
    public Appointment updateAppointment(@PathVariable Integer appointmentId, Integer pateintId, Integer doctorId, @RequestBody Appointment updatedAppointment){
        return service.updateAppointment(appointmentId, pateintId, doctorId, updatedAppointment);
    }

    @DeleteMapping("/{appointmentId}")
    public void deleteAppointment(@PathVariable Integer appointmentId){
        service.deleteAppointment(appointmentId);
    }

}
