package com.hospital.medicalrecord.service;

import com.hospital.medicalrecord.dto.PatientSummary;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.concurrent.CompletionException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class PatientLookupService {

    private final ResilientPatientGatewayService resilientPatientGatewayService;

    public PatientLookupService(ResilientPatientGatewayService resilientPatientGatewayService) {
        this.resilientPatientGatewayService = resilientPatientGatewayService;
    }

    public PatientSummary recupererPatient(Long patientId) {
        try {
            return resilientPatientGatewayService.recupererPatient(patientId).join();
        } catch (CompletionException exception) {
            if (exception.getCause() instanceof PatientNotFoundException) {
                throw new ResponseStatusException(NOT_FOUND, "Patient introuvable");
            }
            return PatientSummary.indisponible(patientId, "Verification patient impossible pour le moment");
        }
    }
}
