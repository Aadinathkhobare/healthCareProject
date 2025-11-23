package com.healthcare.billing_service.controller;
import com.healthcare.billing_service.BillingServiceApplication;
import com.healthcare.billing_service.dto.BillResponse;
import org.springframework.http.HttpStatus;
import com.healthcare.billing_service.entity.Bill;
import com.healthcare.billing_service.response.ApiResponse;
import com.healthcare.billing_service.service.BillService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    private static final Logger log=LoggerFactory.getLogger(BillingServiceApplication.class);
    @Autowired
    private BillService service;

    @PostMapping
    public ResponseEntity<ApiResponse<Bill>> addBill(@Valid @RequestBody Bill bill){

        log.info("Creating new bill for patientId={}, doctorId={}",bill.getPatientId(),bill.getDoctorId());

        Bill saveBill=service.createBill(bill);

        log.info("Fetching bill details for ID {}",saveBill.getId());
        return new ResponseEntity<>(ApiResponse
                .success("Bill Created Successfully..!", saveBill)
                ,HttpStatus.CREATED);
    }

//    @GetMapping
//    public ResponseEntity<ApiResponse<List<Bill>>> getBill(@RequestBody Bill bill){
//        log.info("Fetching all bills...");
//              List<Bill> bills=service.getAllBills();
//             return ResponseEntity.ok(ApiResponse.success("All bills retrieved successfully", bills));
//    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Bill>>> getAllBills() {
        log.info("Fetching all bills...");
        List<Bill> bills = service.getAllBills();
        return ResponseEntity.ok(ApiResponse.success("All bills retrieved successfully", bills));
    }


    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BillResponse>>  getBillById(@PathVariable Long id){
        log.info("Fetching bill details for ID {}",id);
       BillResponse response = service.getBillById(id);
       log.info("Bill fetched successfully for ID {}",id);
        return ResponseEntity.ok(ApiResponse.success("Bill fetched successfully", response));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteBill(@PathVariable Long id){

        String bill = service.deleteBill(id);

        return  ResponseEntity.ok(ApiResponse.success("Data Deleted Successfully", null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Bill>> updateBill(@PathVariable Long id, @Valid @RequestBody Bill bill) {

       Bill updateBill=service.updateBill(id, bill);
       return ResponseEntity.ok(ApiResponse.success("Bill updated successfully", updateBill));
    }








}
