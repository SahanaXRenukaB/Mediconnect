package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Appointment;
import com.edutech.progressive.service.AppointmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping
    public ResponseEntity<List<Appointment>> getAllAppointments() {

        try {

            List<Appointment> appointments =
                    appointmentService.getAllAppointments();

            return ResponseEntity.ok(appointments);

        } catch (Exception e) {

            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<Integer> createAppointment(
            @RequestBody Appointment appointment) {

        try {

            int appointmentId =
                    appointmentService.createAppointment(appointment);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(appointmentId);

        } catch (Exception e) {

            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{appointmentID}")
    public ResponseEntity<Void> updateAppointment(
            @PathVariable("appointmentID") int appointmentId,
            @RequestBody Appointment appointment) {

        try {

            appointment.setAppointmentId(appointmentId);

            appointmentService.updateAppointment(appointment);

            return ResponseEntity.ok().build();

        } catch (Exception e) {

            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{appointmentID}")
    public ResponseEntity<Appointment> getAppointmentById(
            @PathVariable("appointmentID") int appointmentId) {

        try {

            Appointment appointment =
                    appointmentService.getAppointmentById(appointmentId);

            return ResponseEntity.ok(appointment);

        } catch (Exception e) {

            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/clinic/{clinicID}")
    public ResponseEntity<List<Appointment>> getAppointmentByClinic(
            @PathVariable("clinicID") int clinicId) {

        try {

            List<Appointment> appointments =
                    appointmentService.getAppointmentByClinic(clinicId);

            return ResponseEntity.ok(appointments);

        } catch (Exception e) {

            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/patient/{patientID}")
    public ResponseEntity<List<Appointment>> getAppointmentByPatient(
            @PathVariable("patientID") int patientId) {

        try {

            List<Appointment> appointments =
                    appointmentService.getAppointmentByPatient(patientId);

            return ResponseEntity.ok(appointments);

        } catch (Exception e) {

            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Appointment>> getAppointmentByStatus(
            @PathVariable("status") String status) {

        try {

            List<Appointment> appointments =
                    appointmentService.getAppointmentByStatus(status);

            return ResponseEntity.ok(appointments);

        } catch (Exception e) {

            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}