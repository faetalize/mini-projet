package com.hospital.medicalrecord.service;

import com.hospital.medicalrecord.client.PatientGatewayClient;
import com.hospital.medicalrecord.dto.PatientSummary;
import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class ResilientPatientGatewayService {

    private final PatientGatewayClient patientGatewayClient;

    public ResilientPatientGatewayService(PatientGatewayClient patientGatewayClient) {
        this.patientGatewayClient = patientGatewayClient;
    }

    @CircuitBreaker(name = "patientService", fallbackMethod = "fallbackPatient")
    @Retry(name = "patientService", fallbackMethod = "fallbackPatient")
    @TimeLimiter(name = "patientService", fallbackMethod = "fallbackPatient")
    public CompletableFuture<PatientSummary> recupererPatient(Long patientId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return PatientSummary.depuisClient(patientGatewayClient.recupererPatient(patientId));
            } catch (FeignException.NotFound exception) {
                throw new PatientNotFoundException("Patient introuvable");
            }
        });
    }

    private CompletableFuture<PatientSummary> fallbackPatient(Long patientId, Throwable throwable) {
        if (throwable instanceof PatientNotFoundException || throwable.getCause() instanceof PatientNotFoundException) {
            return CompletableFuture.failedFuture(new PatientNotFoundException("Patient introuvable"));
        }

        return CompletableFuture.completedFuture(
                PatientSummary.indisponible(patientId, "Service Patient indisponible, mode degrade active")
        );
    }
}
