package com.edutech.progressive.service.impl;

import com.edutech.progressive.dao.PatientDAO;
import com.edutech.progressive.entity.Patient;
import com.edutech.progressive.service.PatientService;

import java.sql.SQLException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PatientServiceImplJdbc implements PatientService {

    private final PatientDAO patientDAO;

    public PatientServiceImplJdbc(PatientDAO patientDAO) {
        this.patientDAO = patientDAO;
    }

    // GET ALL PATIENTS
    @Override
    public List<Patient> getAllPatients() throws Exception {

        try {
            return patientDAO.getAllPatients();

        } catch (SQLException e) {
            throw new Exception(
                "Unable to retrieve patients from database", e
            );
        }
    }

    // ADD PATIENT
    @Override
    public Integer addPatient(Patient patient) throws Exception {

        try {
            return patientDAO.addPatient(patient);

        } catch (SQLException e) {
            throw new Exception(
                "Unable to add patient: " + patient.getFullName(), e
            );
        }
    }

    // GET PATIENT BY ID
    @Override
    public Patient getPatientById(int patientId) throws Exception {

        try {
            return patientDAO.getPatientById(patientId);

        } catch (SQLException e) {
            throw new Exception(
                "Unable to retrieve patient with ID: " + patientId, e
            );
        }
    }

    // SORT PATIENTS BY NAME
    @Override
    public List<Patient> getAllPatientSortedByName() throws Exception {

        try {

            List<Patient> patients = patientDAO.getAllPatients();

            Collections.sort(
                patients,
                Comparator.comparing(Patient::getFullName)
            );

            return patients;

        } catch (SQLException e) {
            throw new Exception(
                "Unable to sort patients by name", e
            );
        }
    }

    // UPDATE PATIENT
    @Override
    public void updatePatient(Patient patient) throws Exception {

        try {
            patientDAO.updatePatient(patient);

        } catch (SQLException e) {
            throw new Exception(
                "Unable to update patient with ID: "
                + patient.getPatientId(), e
            );
        }
    }

    // DELETE PATIENT
    @Override
    public void deletePatient(int patientId) throws Exception {

        try {
            patientDAO.deletePatient(patientId);

        } catch (SQLException e) {
            throw new Exception(
                "Unable to delete patient with ID: " + patientId, e
            );
        }
    }
}