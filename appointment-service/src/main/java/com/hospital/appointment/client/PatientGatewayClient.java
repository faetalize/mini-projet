package com.hospital.appointment.client;

import com.hospital.appointment.dto.PatientClientResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "patientGatewayClient", url = "${patient-gateway.base-url}")
public interface PatientGatewayClient {

    @GetMapping("/api/patients/{id}")
    PatientClientResponse recupererPatient(@PathVariable("id") Long id);
}
