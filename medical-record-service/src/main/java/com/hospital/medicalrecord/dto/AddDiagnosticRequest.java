package com.hospital.medicalrecord.dto;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record AddDiagnosticRequest(
        @NotBlank(message = "La description du diagnostic est obligatoire")
        String description,
        LocalDateTime dateDiagnostic
) {
}
