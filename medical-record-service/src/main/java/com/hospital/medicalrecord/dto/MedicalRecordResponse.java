package com.hospital.medicalrecord.dto;

import java.time.LocalDateTime;
import java.util.List;

public record MedicalRecordResponse(
        Long id,
        Long patientId,
        boolean patientVerifie,
        LocalDateTime dateCreation,
        String notesInitiales,
        PatientSummary patient,
        List<DiagnosticResponse> diagnostics
) {
}
