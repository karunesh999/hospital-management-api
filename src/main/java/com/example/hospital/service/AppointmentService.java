package com.example.hospital.service;

import com.example.hospital.model.Appointment;
import com.example.hospital.model.Doctor;
import com.example.hospital.model.Patient;
import com.example.hospital.repository.AppointmentRepository;
import com.example.hospital.repository.DoctorRepository;
import com.example.hospital.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepo;
    private final PatientRepository patientRepo;
    private final DoctorRepository doctorRepo;

    public AppointmentService(AppointmentRepository appointmentRepo, PatientRepository patientRepo, DoctorRepository doctorRepo){
        this.appointmentRepo = appointmentRepo;
        this.patientRepo = patientRepo;
        this.doctorRepo = doctorRepo;
    }

    public Appointment createAppointment(int patientId, int doctorId, Appointment appointment){
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        return appointmentRepo.save(appointment);
    }

    // get all appointment
    public List<Appointment> getAllAppointments(){
        return appointmentRepo.findAll();
    }

    // get appointment by id
    public Appointment getAppointmentById(int appointmentId){
        return appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    // update appointment
    public Appointment updateAppointment(int appointmentId, int patientId, int doctorId, Appointment updated){
        Appointment existing = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        existing.setAppointmentId(updated.getAppointmentId());
        existing.setPatient(updated.getPatient());
        existing.setDoctor(updated.getDoctor());

        return appointmentRepo.save(updated);

    }

    // delete appointment by id
    public void deleteAppointment(Integer appointmentId){
        if (!appointmentRepo.existsById(appointmentId)){
            throw new RuntimeException("Appointment not found or deleted already");
        }
        appointmentRepo.deleteById(appointmentId);
    }
}
