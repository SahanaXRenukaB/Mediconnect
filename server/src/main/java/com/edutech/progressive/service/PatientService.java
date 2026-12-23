package com.edutech.progressive.service;

import com.edutech.progressive.dto.PatientDTO;
import com.edutech.progressive.entity.Patient;

import java.util.List;

public interface PatientService {

    List<Patient> getAllPatients() throws Exception;

    Integer addPatient(Patient patient) throws Exception;

    List<Patient> getAllPatientSortedByName() throws Exception;

    default void emptyArrayList() {
    }

    default void updatePatient(Patient patient) throws Exception {
    }

    default void deletePatient(int patientId) throws Exception {
    }

    default Patient getPatientById(int patientId) throws Exception {
        return null;
    }

    default void modifyPatientDetails(PatientDTO patientDTO) {
    }
}