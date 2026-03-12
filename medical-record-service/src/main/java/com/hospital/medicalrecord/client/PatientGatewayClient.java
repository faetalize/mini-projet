package com.hospital.medicalrecord.client;

import com.hospital.medicalrecord.dto.PatientClientResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "patientGatewayClientMedical", url = "${patient-gateway.base-url}")
public interface PatientGatewayClient {

    @GetMapping("/api/patients/{id}")
    PatientClientResponse recupererPatient(@PathVariable("id") Long id);
}
