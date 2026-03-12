package com.hospital.appointment.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotNull(message = "Le patient est obligatoire")
        Long patientId,
        @NotBlank(message = "Le medecin est obligatoire")
        String medecin,
        @NotNull(message = "La date du rendez-vous est obligatoire")
        @Future(message = "La date du rendez-vous doit etre dans le futur")
        LocalDateTime dateRendezVous,
        @NotBlank(message = "Le motif est obligatoire")
        String motif
) {
}
