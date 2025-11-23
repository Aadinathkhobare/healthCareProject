package com.healthcare.billing_service.dto;

import com.healthcare.billing_service.entity.Bill;

public class BillResponse {
    private Bill bill;
    private Doctor doctor;

    private Patient patient;


    public BillResponse(Bill bill, Doctor doctor,Patient patient) {
        this.bill = bill;
        this.doctor = doctor;
        this.patient = patient;

    }

    public Bill getBill() {
        return bill;
    }

    public void setBill(Bill bill) {
        this.bill = bill;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }


    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
}
