package com.hospital.patient.dto;

import java.time.LocalDate;

public record PatientResponse(
        Long id,
        String nom,
        String prenom,
        LocalDate dateNaissance,
        String contact
) {
}
