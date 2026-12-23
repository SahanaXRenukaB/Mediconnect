package com.edutech.progressive.service.impl;

import com.edutech.progressive.entity.Appointment;
import com.edutech.progressive.repository.AppointmentRepository;
import com.edutech.progressive.service.AppointmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private AppointmentRepository appointmentRepository;

    @Autowired
    public AppointmentServiceImpl(
            AppointmentRepository appointmentRepository) {

        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public List<Appointment> getAllAppointments() {

        return appointmentRepository.findAll();
    }

    @Override
    public int createAppointment(Appointment appointment) {

        Appointment savedAppointment =
                appointmentRepository.save(appointment);

        return savedAppointment.getAppointmentId();
    }

    @Override
    public void updateAppointment(Appointment appointment) {

        appointmentRepository.save(appointment);
    }

    @Override
    public Appointment getAppointmentById(int appointmentId) {

        return appointmentRepository.findById(appointmentId)
                .orElse(null);
    }

    @Override
    public List<Appointment> getAppointmentByClinic(int clinicId) {

        return appointmentRepository.findByClinicClinicId(clinicId);
    }

    @Override
    public List<Appointment> getAppointmentByPatient(int patientId) {

        return appointmentRepository.findByPatientPatientId(patientId);
    }

    @Override
    public List<Appointment> getAppointmentByStatus(String status) {

        return appointmentRepository.findByStatus(status);
    }
}