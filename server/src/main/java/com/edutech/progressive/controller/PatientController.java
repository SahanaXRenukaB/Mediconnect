package com.edutech.progressive.controller;

import com.edutech.progressive.dto.PatientDTO;
import com.edutech.progressive.entity.Patient;
import com.edutech.progressive.service.impl.PatientServiceImplJpa;
import com.edutech.progressive.service.impl.PatientServiceImplArraylist;
import com.edutech.progressive.exception.PatientNotFoundException;
import com.edutech.progressive.exception.PatientAlreadyExistsException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    private PatientServiceImplJpa patientServiceImplJpa;

    @Autowired
    private PatientServiceImplArraylist patientServiceImplArraylist;

    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {

        try {
            return ResponseEntity.ok(
                    patientServiceImplJpa.getAllPatients());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{patientId}")
    public ResponseEntity<Patient> getPatientById(
            @PathVariable("patientId") int patientId) {

        try {
            return ResponseEntity.ok(
                    patientServiceImplJpa.getPatientById(patientId));

        } catch (PatientNotFoundException e) {
            return ResponseEntity.status(
                    HttpStatus.NOT_FOUND).build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Integer> addPatient(
            @RequestBody Patient patient) {

        try {
            Integer patientId =
                    patientServiceImplJpa.addPatient(patient);

            return ResponseEntity.status(
                    HttpStatus.CREATED).body(patientId);

        } catch (PatientAlreadyExistsException e) {
            return ResponseEntity.status(
                    HttpStatus.CONFLICT).build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{patientId}")
    public ResponseEntity<Void> updatePatient(
            @PathVariable("patientId") int patientId,
            @RequestBody Patient patient) {

        try {
            patient.setPatientId(patientId);

            patientServiceImplJpa.updatePatient(patient);

            return ResponseEntity.ok().build();

        } catch (PatientNotFoundException e) {
            return ResponseEntity.status(
                    HttpStatus.NOT_FOUND).build();

        } catch (PatientAlreadyExistsException e) {
            return ResponseEntity.status(
                    HttpStatus.CONFLICT).build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{patientId}")
    public ResponseEntity<Void> deletePatient(
            @PathVariable("patientId") int patientId) {

        try {
            patientServiceImplJpa.deletePatient(patientId);

            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/fromArrayList")
    public ResponseEntity<List<Patient>> getAllPatientFromArrayList() {

        try {
            return ResponseEntity.ok(
                    patientServiceImplArraylist.getAllPatients());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/toArrayList")
    public ResponseEntity<Void> addPatientToArrayList(
            @RequestBody Patient patient) {

        try {
            patientServiceImplArraylist.addPatient(patient);

            return ResponseEntity.status(
                    HttpStatus.CREATED).build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/fromArrayList/sorted")
    public ResponseEntity<List<Patient>> getAllPatientSortedByNameFromArrayList() {

        try {
            return ResponseEntity.ok(
                    patientServiceImplArraylist.getAllPatientSortedByName());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/details/{patientId}")
    public ResponseEntity<Void> modifyPatientDetails(
            @PathVariable("patientId") int patientId,
            @RequestBody PatientDTO patientDTO) {

        try {
            patientDTO.setPatientId(patientId);

            patientServiceImplJpa.modifyPatientDetails(patientDTO);

            return ResponseEntity.ok().build();

        } catch (PatientNotFoundException e) {
            return ResponseEntity.status(
                    HttpStatus.NOT_FOUND).build();

        } catch (PatientAlreadyExistsException e) {
            return ResponseEntity.status(
                    HttpStatus.CONFLICT).build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}