package com.edutech.progressive.repository;

import com.edutech.progressive.entity.Appointment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Integer> {

    List<Appointment> findByClinicClinicId(int clinicId);

    List<Appointment> findByPatientPatientId(int patientId);

    List<Appointment> findByStatus(String status);

    @Modifying
    @Transactional
    @Query("DELETE FROM Appointment a WHERE a.clinic.doctorId = :doctorId")
    void deleteByDoctorId(@Param("doctorId") int doctorId);

    @Modifying
    @Transactional
    @Query("DELETE FROM Appointment a WHERE a.patient.patientId = :patientId")
    void deleteByPatientId(@Param("patientId") int patientId);

    @Modifying
    @Transactional
    @Query("DELETE FROM Appointment a WHERE a.clinic.clinicId = :clinicId")
    void deleteByClinicId(@Param("clinicId") int clinicId);
}