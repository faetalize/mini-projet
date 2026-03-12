package com.hospital.medicalrecord.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MedicalRecordRequest(
        @NotNull(message = "Le patient est obligatoire")
        Long patientId,
        @NotBlank(message = "Les notes initiales sont obligatoires")
        String notesInitiales
) {
}
