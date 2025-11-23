package com.healthcare.patient_service.service;


import com.healthcare.patient_service.entity.Patient;
import com.healthcare.patient_service.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PatientService {
@Autowired
    private PatientRepository patientRepository;

public Patient savePatient(Patient patient){
    return patientRepository.save(patient);
}

public List<Patient> getAllPatients(){
    return patientRepository.findAll();
}

public Patient getPatientById(Long id){

    return patientRepository.findById(id).orElse(null);

}

public String deletePatient(Long Id){

     patientRepository.deleteById(Id);
    return "Patient Deleted Success...!"+ Id;

}

    public Patient updatePatient(Long id, Patient patient) {
        Patient existing = patientRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setFirstName(patient.getFirstName());
            existing.setLastName(patient.getLastName());
            existing.setAddress(patient.getAddress());
            existing.setPhone(patient.getPhone());
            existing.setEmail(patient.getEmail());
            existing.setAge(patient.getAge());
            existing.setGender(patient.getGender());

            return patientRepository.save(existing);
        } else {
            throw new RuntimeException("Patient not found with id: " + id);
        }
    }






}
