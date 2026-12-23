package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Billing;
import com.edutech.progressive.service.BillingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Collections;

@RestController
@RequestMapping("/billing")
public class BillingController {

    @Autowired
    private BillingService billingService;

    @GetMapping
    public ResponseEntity<List<Billing>> getAllBills() {
        try {
            return ResponseEntity.ok(billingService.getAllBills());
        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Integer> createBill(@RequestBody Billing billing) {
        try {
            Integer id = billingService.createBill(billing);

            return ResponseEntity.status(HttpStatus.CREATED).body(id);
        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{billingID}")
    public ResponseEntity<Void> deleteBill(
            @PathVariable("billingID") int billingId) {
        try {
            billingService.deleteBill(billingId);

            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Preserve original starter method signature
    public ResponseEntity<Integer> deleteBill(Billing billing) {
        try {
            billingService.deleteBill(billing.getBillingId());

            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{billingID}")
    public ResponseEntity<List<Billing>> getBillsByBillingID(
            @PathVariable("billingID") int billingId) {
        try {
            Billing bill = billingService.getBillById(billingId);

            if (bill == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            return ResponseEntity.ok(Collections.singletonList(bill));
        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/patient/{patientID}")
    public ResponseEntity<List<Billing>> getBillsByPatient(
            @PathVariable("patientID") int patientId) {
        try {
            return ResponseEntity.ok(
                    billingService.getBillsByPatientId(patientId));
        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}