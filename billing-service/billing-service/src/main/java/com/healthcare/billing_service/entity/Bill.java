package com.healthcare.billing_service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.Date;

@Entity
@Table(name = "bills")
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Patient ID is required.")
    @Positive(message = "Patient ID must contain only positive numbers.")
    @Column(name = "patient_id", nullable = false)
    private Long patientId;

    @NotNull(message = "Doctor ID is required.")
    @Positive(message = "Doctor ID must contain only positive numbers.")
    @Column(name = "doctor_id", nullable = false)
    private Long doctorId;


    @NotNull(message = "Amount is required.")
    @Positive(message = "Amount must be a positive number.")
    @Column(name = "amount", nullable = false)
    private Double amount;

    @NotBlank(message = "Payment status is required.")
    @Pattern(regexp = "^(PAID|UNPAID|PENDING)$", message = "paymentStatus must be one of [PAID, UNPAID, PENDING]")
    @Size(min = 3, max = 20)
    @Column(name = "payment_status", nullable = false, length = 20)
    private String paymentStatus;

    @Temporal(TemporalType.DATE)
    @Column(name = "bill_date", nullable = false)
    private Date billDate;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }
}
