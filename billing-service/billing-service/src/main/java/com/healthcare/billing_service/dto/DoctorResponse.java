package com.healthcare.billing_service.dto;

public class DoctorResponse {
    private String status;
    private String message;
    private Doctor data;



    // Getters & Setters
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Doctor getData() { return data; }
    public void setData(Doctor data) { this.data = data; }



}
