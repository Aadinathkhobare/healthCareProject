package com.healthcare.doctor_service.service;

import com.healthcare.doctor_service.entity.Doctor;
import com.healthcare.doctor_service.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository repository;

    public Doctor saveDoctor(Doctor doctor){

        return repository.save(doctor);

    }

    public List<Doctor> getAllDoctors(){
        return repository.findAll();

    }

    public Doctor getDoctorById(Long id){
        return repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Doctor Not Found By ID.."+id));
    }

    public String deleteDoctor(Long id){
        repository.deleteById(id);
        return "Doctor Deleted Successfully....!"+id;
    }

    public Doctor updateDoctor(Long id, Doctor doctor) {
        Doctor existing = repository.findById(id)
                .orElseThrow(()->new RuntimeException("Doctor Not Found By ID.."+id));

        if (existing != null) {
            existing.setFirstName(doctor.getFirstName());
            existing.setLastName(doctor.getLastName());
            existing.setSpecialization(doctor.getSpecialization());
            existing.setPhone(doctor.getPhone());
            existing.setEmail(doctor.getEmail());
            existing.setHospitalName(doctor.getHospitalName());

            return repository.save(existing);
        } else {
            return null; // or throw new RuntimeException("Doctor not found with id: " + id);
        }
    }

}
