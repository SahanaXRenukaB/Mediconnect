package com.edutech.progressive.controller;

import com.edutech.progressive.dto.DoctorDTO;
import com.edutech.progressive.entity.Doctor;
import com.edutech.progressive.service.impl.DoctorServiceImplJpa;
import com.edutech.progressive.exception.DoctorAlreadyExistsException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorServiceImplJpa doctorService;

    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {

        try {
            return ResponseEntity.ok(
                    doctorService.getAllDoctors());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{doctorID}")
    public ResponseEntity<Doctor> getDoctorById(
            @PathVariable("doctorID") int doctorId) {

        try {
            return ResponseEntity.ok(
                    doctorService.getDoctorById(doctorId));

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Integer> addDoctor(
            @RequestBody Doctor doctor) {

        try {
            Integer doctorId = doctorService.addDoctor(doctor);

            return ResponseEntity.status(
                    HttpStatus.CREATED).body(doctorId);

        } catch (DoctorAlreadyExistsException e) {
            return ResponseEntity.status(
                    HttpStatus.CONFLICT).build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{doctorID}")
    public ResponseEntity<Void> updateDoctor(
            @PathVariable("doctorID") int doctorId,
            @RequestBody Doctor doctor) {

        try {
            doctor.setDoctorId(doctorId);
            doctorService.updateDoctor(doctor);

            return ResponseEntity.ok().build();

        } catch (DoctorAlreadyExistsException e) {
            return ResponseEntity.status(
                    HttpStatus.CONFLICT).build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{doctorID}")
    public ResponseEntity<Void> deleteDoctor(
            @PathVariable("doctorID") int doctorId) {

        try {
            doctorService.deleteDoctor(doctorId);
            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/experience")
    public ResponseEntity<List<Doctor>> getDoctorSortedByExperience() {

        try {
            return ResponseEntity.ok(
                    doctorService.getDoctorSortedByExperience());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/details/{doctorId}")
    public ResponseEntity<Void> modifyDoctorDetails(
            @PathVariable("doctorId") int doctorId,
            @RequestBody DoctorDTO doctorDTO) {

        try {
            doctorDTO.setDoctorId(doctorId);
            doctorService.modifyDoctorDetails(doctorDTO);

            return ResponseEntity.ok().build();

        } catch (DoctorAlreadyExistsException e) {
            return ResponseEntity.status(
                    HttpStatus.CONFLICT).build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
