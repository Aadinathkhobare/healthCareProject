package com.healthcare.billing_service.service;

import com.healthcare.billing_service.client.DoctorClient;
import com.healthcare.billing_service.client.PatientClient;
import com.healthcare.billing_service.dto.BillResponse;
import com.healthcare.billing_service.dto.Doctor;
import com.healthcare.billing_service.dto.DoctorResponse;
import com.healthcare.billing_service.dto.Patient;
import com.healthcare.billing_service.entity.Bill;
import com.healthcare.billing_service.repository.BillRepository;


import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BillService {

    private static final Logger log = LoggerFactory.getLogger(BillService.class);

    @Autowired
    private BillRepository repository;

    public Bill createBill(Bill bill) {
        log.debug("Saving bill: {}", bill);
        Bill saved = repository.save(bill);
        log.info("Bill saved successfully with ID {}", saved.getId());
        return saved;
    }

    public List<Bill> getAllBills() {
        return repository.findAll();
    }

    @Autowired
    private DoctorClient doctorClient;

    @Autowired
    private PatientClient patientClient;

    public BillResponse getBillById(Long id) {
        Bill bill = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found with ID: " + id));

        Doctor doctor = null;
        Patient patient = null;


        try {
            DoctorResponse dr = doctorClient.getDoctorById(bill.getDoctorId());
            if (dr != null && dr.getData() != null) {
                doctor = dr.getData();

                log.info("Doctor details fetched successfully for doctorId: {}",bill.getDoctorId());
            }else {
                log.warn("No doctor data found for doctorId: {}",bill.getDoctorId());
            }
        } catch (Exception e) {

            log.warn(" Doctor service unavailable or doctor not found: {}",e.getMessage());
//            System.err.println("Doctor service unavailable or doctor not found: " + e.getMessage());
        }

        if (bill.getPatientId() != null && bill.getPatientId() > 0) {
            try {
                Patient pr = patientClient.getPatientById(bill.getPatientId());
                if (pr != null && pr.getId() != null) {
                    patient = pr;

                    log.info("Patient details fetched successfully for patientId: {}",bill.getPatientId());
                }else {
                    log.warn("No patient data found for patientId: {}",bill.getPatientId());
                }
            } catch (Exception e) {
//                System.out.println("Patient Service unavailable or patient not found: " + e.getMessage());

                log.warn(" Patient service unavailable or patient not found: {}",e.getMessage());

            }
        }

        log.info("Bill details prepared successfully for response: billId={}",bill.getId());

        return new BillResponse(bill, doctor, patient);
    }

    // Fetch Patient (wrapped response)
//        try {
//            PatientResponse pr = patientClient.getPatientById(bill.getPatientId());
//            if (pr != null && pr.getData() != null) {
//                patient = pr.getData();
//            }
//        } catch (Exception e) {
//            System.err.println("Patient service unavailable or patient not found: " + e.getMessage());
//        }

//        if (bill.getPatientId() !=null &&bill.getPatientId()>0){
//            try {
//                Patient pr=patientClient.getPatientById(bill.getPatientId());
//            if (pr!=null && pr.getId()!=null){
//                patient pr;
//            }
//            }catch (Exception e ){
//                System.out.println("Patient Service unavailable or patient not Found..!"+e.getMessage());
//            }
//        }


//    public BillResponse getBillById(Long id) {
//        Bill bill = repository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Bill not found with ID:" + id));
//
////        Doctor doctor = null;
////        try {
////            doctor = doctorClient.getDoctorById(bill.getPatientId());
////
////        } catch (Exception e) {
////            System.err.println("Doctor Service not found or Doctor ID invalid: " + e.getMessage());
////        }
//        Doctor doctor = doctorClient.getDoctorById(bill.getPatientId());
//
//        return new BillResponse(bill, doctor);
//
//    }

    public Bill updateBill(Long id, Bill bill) {
        Bill existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found with ID: " + id));

        existing.setPatientId(bill.getPatientId());
        existing.setAmount(bill.getAmount());
        existing.setPaymentStatus(bill.getPaymentStatus());
        existing.setBillDate(bill.getBillDate());

        return repository.save(existing);
    }

    public String deleteBill(Long id) {
        repository.deleteById(id);
        return "Bill deleted successfully! ID: " + id;
    }
}
