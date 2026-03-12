package com.hospital.medicalrecord.dto;

import java.time.LocalDate;

public record PatientSummary(
        Long id,
        String nom,
        String prenom,
        LocalDate dateNaissance,
        String contact,
        boolean disponible,
        String message
) {

    public static PatientSummary depuisClient(PatientClientResponse patient) {
        return new PatientSummary(
                patient.getId(),
                patient.getNom(),
                patient.getPrenom(),
                patient.getDateNaissance(),
                patient.getContact(),
                true,
                "Patient verifie via le service Patient"
        );
    }

    public static PatientSummary indisponible(Long patientId, String message) {
        return new PatientSummary(
                patientId,
                "Indisponible",
                "Service Patient",
                null,
                null,
                false,
                message
        );
    }
}
