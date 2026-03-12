package com.hospital.appointment.service;

import com.hospital.appointment.dto.AppointmentRequest;
import com.hospital.appointment.dto.AppointmentResponse;
import com.hospital.appointment.dto.PatientSummary;
import com.hospital.appointment.entity.Appointment;
import com.hospital.appointment.repository.AppointmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientLookupService patientLookupService;

    public AppointmentService(AppointmentRepository appointmentRepository, PatientLookupService patientLookupService) {
        this.appointmentRepository = appointmentRepository;
        this.patientLookupService = patientLookupService;
    }

    @Transactional
    public AppointmentResponse creerRendezVous(AppointmentRequest request) {
        PatientSummary patient = patientLookupService.recupererPatient(request.patientId());

        Appointment appointment = new Appointment();
        appointment.setPatientId(request.patientId());
        appointment.setMedecin(request.medecin());
        appointment.setDateRendezVous(request.dateRendezVous());
        appointment.setMotif(request.motif());
        appointment.setPatientVerifie(patient.disponible());

        return mapToResponse(appointmentRepository.save(appointment), patient);
    }

    @Transactional(readOnly = true)
    public AppointmentResponse recupererRendezVous(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Rendez-vous introuvable"));

        PatientSummary patient = patientLookupService.recupererPatient(appointment.getPatientId());
        return mapToResponse(appointment, patient);
    }

    @Transactional(readOnly = true)
    public List<AppointmentResponse> recupererRendezVousPatient(Long patientId) {
        PatientSummary patient = patientLookupService.recupererPatient(patientId);
        return appointmentRepository.findByPatientIdOrderByDateRendezVousDesc(patientId)
                .stream()
                .map(appointment -> mapToResponse(appointment, patient))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AppointmentResponse> listerRendezVous() {
        return appointmentRepository.findAll()
                .stream()
                .map(appointment -> {
                    PatientSummary patient = patientLookupService.recupererPatient(appointment.getPatientId());
                    return mapToResponse(appointment, patient);
                })
                .toList();
    }

    private AppointmentResponse mapToResponse(Appointment appointment, PatientSummary patient) {
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getPatientId(),
                appointment.getMedecin(),
                appointment.getDateRendezVous(),
                appointment.getMotif(),
                appointment.isPatientVerifie(),
                patient
        );
    }
}
