package com.hospital.appointment.controller;

import com.hospital.appointment.dto.AppointmentRequest;
import com.hospital.appointment.dto.AppointmentResponse;
import com.hospital.appointment.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AppointmentResponse creerRendezVous(@Valid @RequestBody AppointmentRequest request) {
        return appointmentService.creerRendezVous(request);
    }

    @GetMapping("/{id}")
    public AppointmentResponse recupererRendezVous(@PathVariable Long id) {
        return appointmentService.recupererRendezVous(id);
    }

    @GetMapping("/patient/{patientId}")
    public List<AppointmentResponse> recupererRendezVousPatient(@PathVariable Long patientId) {
        return appointmentService.recupererRendezVousPatient(patientId);
    }

    @GetMapping
    public List<AppointmentResponse> listerRendezVous() {
        return appointmentService.listerRendezVous();
    }
}
