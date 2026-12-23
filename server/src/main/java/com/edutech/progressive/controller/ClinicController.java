package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Clinic;
import com.edutech.progressive.service.ClinicService;
import com.edutech.progressive.exception.ClinicAlreadyExistsException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clinic")
public class ClinicController {

    @Autowired
    private ClinicService clinicService;

    @GetMapping
    public ResponseEntity<List<Clinic>> getAllClinics() {

        try {
            List<Clinic> clinics = clinicService.getAllClinics();

            return ResponseEntity.ok(clinics);

        } catch (Exception e) {
            return ResponseEntity.status(
                HttpStatus.INTERNAL_SERVER_ERROR
            ).build();
        }
    }

    @GetMapping("/{clinicID}")
    public ResponseEntity<Clinic> getClinicById(
            @PathVariable("clinicID") int clinicId) {

        try {
            Clinic clinic = clinicService.getClinicById(clinicId);

            return ResponseEntity.ok(clinic);

        } catch (Exception e) {
            return ResponseEntity.status(
                HttpStatus.INTERNAL_SERVER_ERROR
            ).build();
        }
    }

    @PostMapping
    public ResponseEntity<Integer> addClinic(
            @RequestBody Clinic clinic) {

        try {
            Integer clinicId = clinicService.addClinic(clinic);

            return ResponseEntity.status(
                HttpStatus.CREATED
            ).body(clinicId);

        } catch (ClinicAlreadyExistsException e) {
            return ResponseEntity.status(
                HttpStatus.CONFLICT
            ).build();

        } catch (Exception e) {
            return ResponseEntity.status(
                HttpStatus.INTERNAL_SERVER_ERROR
            ).build();
        }
    }

    @PutMapping("/{clinicID}")
    public ResponseEntity<Void> updateClinic(
            @PathVariable("clinicID") int clinicId,
            @RequestBody Clinic clinic) {

        try {
            clinic.setClinicId(clinicId);

            clinicService.updateClinic(clinic);

            return ResponseEntity.ok().build();

        } catch (ClinicAlreadyExistsException e) {
            return ResponseEntity.status(
                HttpStatus.CONFLICT
            ).build();

        } catch (Exception e) {
            return ResponseEntity.status(
                HttpStatus.INTERNAL_SERVER_ERROR
            ).build();
        }
    }

    @DeleteMapping("/{clinicID}")
    public ResponseEntity<Void> deleteClinic(
            @PathVariable("clinicID") int clinicId) {

        try {
            clinicService.deleteClinic(clinicId);

            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity.status(
                HttpStatus.INTERNAL_SERVER_ERROR
            ).build();
        }
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<Clinic>> getAllClinicByLocation(
            @PathVariable("location") String location) {

        try {
            List<Clinic> clinics =
                clinicService.getAllClinicByLocation(location);

            return ResponseEntity.ok(clinics);

        } catch (Exception e) {
            return ResponseEntity.status(
                HttpStatus.INTERNAL_SERVER_ERROR
            ).build();
        }
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Clinic>> getAllClinicByDoctorId(
            @PathVariable("doctorId") int doctorId) {

        try {
            List<Clinic> clinics =
                clinicService.getAllClinicByDoctorId(doctorId);

            return ResponseEntity.ok(clinics);

        } catch (Exception e) {
            return ResponseEntity.status(
                HttpStatus.INTERNAL_SERVER_ERROR
            ).build();
        }
    }
}