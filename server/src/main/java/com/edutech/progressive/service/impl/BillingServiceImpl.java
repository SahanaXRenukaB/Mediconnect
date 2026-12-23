package com.edutech.progressive.service.impl;

import com.edutech.progressive.entity.Billing;
import com.edutech.progressive.repository.BillingRepository;
import com.edutech.progressive.service.BillingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillingServiceImpl implements BillingService {

    private BillingRepository billingRepository;

    @Autowired
    public BillingServiceImpl(BillingRepository billingRepository) {
        this.billingRepository = billingRepository;
    }

    @Override
    public List<Billing> getAllBills() {
        return billingRepository.findAll();
    }

    @Override
    public Billing getBillById(int billingId) {
        return billingRepository.findById(billingId).orElse(null);
    }

    @Override
    public Integer createBill(Billing billing) {
        Billing savedBill = billingRepository.save(billing);
        return savedBill.getBillingId();
    }

    @Override
    public void deleteBill(int billingId) {
        billingRepository.deleteById(billingId);
    }

    @Override
    public List<Billing> getBillsByPatientId(int patientId) {
        return billingRepository.findByPatientPatientId(patientId);
    }
}