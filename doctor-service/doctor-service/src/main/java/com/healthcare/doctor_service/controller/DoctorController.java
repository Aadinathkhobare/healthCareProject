package com.healthcare.doctor_service.controller;

import com.healthcare.doctor_service.entity.Doctor;
import com.healthcare.doctor_service.response.ApiResponse;
import com.healthcare.doctor_service.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private DoctorService service;

    @PostMapping
    public ResponseEntity<ApiResponse<Doctor>> addDoctor(@Valid @RequestBody Doctor doctor) {
        Doctor save= service.saveDoctor(doctor);
        return new ResponseEntity<>(ApiResponse.success("Doctor created successfully", save), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Doctor>>>  getAllDoctors() {
        List<Doctor> get=service.getAllDoctors();
        return new ResponseEntity<>(ApiResponse.success("All Doctor's Retried.!", get),HttpStatus.CREATED);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Doctor>>  getDoctorById(@PathVariable Long id) {
        Doctor getById= service.getDoctorById(id);
        return new ResponseEntity<>(ApiResponse.success("Doctor retrieved", getById),HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteDoctor(@PathVariable Long id) {
        String deleteAll= service.deleteDoctor(id);
        return new ResponseEntity<>(ApiResponse.success("Doctor's Deleted Successfully.", deleteAll),HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Doctor>>  updateDoctor(@PathVariable Long id, @Valid @RequestBody Doctor doctor) {
      Doctor updated= service.updateDoctor(id, doctor);
      return new ResponseEntity<>(ApiResponse.success("Updated Successfully Doctor's..", updated),HttpStatus.CREATED);
    }
}
