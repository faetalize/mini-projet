package com.hospital.appointment.dto;

import java.time.LocalDateTime;

public record AppointmentResponse(
        Long id,
        Long patientId,
        String medecin,
        LocalDateTime dateRendezVous,
        String motif,
        boolean patientVerifie,
        PatientSummary patient
) {
}
