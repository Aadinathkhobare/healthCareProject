package com.healthcare.billing_service.client;

import com.healthcare.billing_service.dto.Patient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PATIENT-SERVICE")
public interface PatientClient {

    @GetMapping("/api/patients/{id}")
    Patient getPatientById(@PathVariable("id") Long id);
}
