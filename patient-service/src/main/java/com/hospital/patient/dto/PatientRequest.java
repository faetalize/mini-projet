package com.hospital.patient.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record PatientRequest(
        @NotBlank(message = "Le nom est obligatoire")
        String nom,
        @NotBlank(message = "Le prenom est obligatoire")
        String prenom,
        @NotNull(message = "La date de naissance est obligatoire")
        LocalDate dateNaissance,
        @NotBlank(message = "Le contact est obligatoire")
        String contact
) {
}
