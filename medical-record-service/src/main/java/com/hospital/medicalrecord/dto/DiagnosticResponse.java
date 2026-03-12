package com.hospital.medicalrecord.dto;

import java.time.LocalDateTime;

public record DiagnosticResponse(
        Long id,
        String description,
        LocalDateTime dateDiagnostic
) {
}
