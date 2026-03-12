package com.hospital.medicalrecord.controller;

import com.hospital.medicalrecord.dto.AddDiagnosticRequest;
import com.hospital.medicalrecord.dto.MedicalRecordRequest;
import com.hospital.medicalrecord.dto.MedicalRecordResponse;
import com.hospital.medicalrecord.service.MedicalRecordService;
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
@RequestMapping("/medical-records")
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    public MedicalRecordController(MedicalRecordService medicalRecordService) {
        this.medicalRecordService = medicalRecordService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MedicalRecordResponse creerDossier(@Valid @RequestBody MedicalRecordRequest request) {
        return medicalRecordService.creerDossier(request);
    }

    @PostMapping("/{recordId}/diagnostics")
    public MedicalRecordResponse ajouterDiagnostic(@PathVariable Long recordId,
                                                   @Valid @RequestBody AddDiagnosticRequest request) {
        return medicalRecordService.ajouterDiagnostic(recordId, request);
    }

    @GetMapping("/{recordId}")
    public MedicalRecordResponse recupererDossier(@PathVariable Long recordId) {
        return medicalRecordService.recupererDossier(recordId);
    }

    @GetMapping("/patient/{patientId}")
    public List<MedicalRecordResponse> recupererHistoriquePatient(@PathVariable Long patientId) {
        return medicalRecordService.recupererHistoriquePatient(patientId);
    }

    @GetMapping
    public List<MedicalRecordResponse> listerDossiers() {
        return medicalRecordService.listerDossiers();
    }
}
