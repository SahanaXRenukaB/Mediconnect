package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


import com.edutech.progressive.dao.DoctorDAO;
import com.edutech.progressive.entity.Doctor;
import com.edutech.progressive.service.DoctorService;


public class DoctorServiceImplJdbc implements DoctorService {

    private final DoctorDAO doctorDAO;

    // Constructor Injection
    public DoctorServiceImplJdbc(DoctorDAO doctorDAO) {
        this.doctorDAO = doctorDAO;
    }

    // GET ALL DOCTORS
    @Override
    public List<Doctor> getAllDoctors() throws Exception {

        try {
            return doctorDAO.getAllDoctors();

        } catch (SQLException e) {
            throw new Exception(
                "Unable to retrieve doctors from database", e
            );
        }
    }

    // GET DOCTOR BY ID
    @Override
    public Doctor getDoctorById(int doctorId) throws Exception {

        try {
            Doctor doctor = doctorDAO.getDoctorById(doctorId);

            if (doctor == null) {
                throw new Exception(
                    "Doctor not found with ID: " + doctorId
                );
            }

            return doctor;

        } catch (SQLException e) {
            throw new Exception(
                "Error retrieving doctor with ID: " + doctorId, e
            );
        }
    }

    // ADD DOCTOR
    @Override
    public Integer addDoctor(Doctor doctor) throws Exception {

        try {
            return doctorDAO.addDoctor(doctor);

        } catch (SQLException e) {
            throw new Exception(
                "Unable to add doctor: " + doctor.getFullName(), e
            );
        }
    }

    // SORT DOCTORS BY EXPERIENCE
    @Override
    public List<Doctor> getDoctorSortedByExperience()
            throws Exception {

        try {
            List<Doctor> doctors = doctorDAO.getAllDoctors();

            Collections.sort(
                doctors,
                Comparator.comparing(Doctor::getYearsOfExperience)
            );

            return doctors;

        } catch (SQLException e) {
            throw new Exception(
                "Unable to sort doctors by experience", e
            );
        }
    }

    // UPDATE DOCTOR
    @Override
    public void updateDoctor(Doctor doctor) throws Exception {

        try {
            doctorDAO.updateDoctor(doctor);

        } catch (SQLException e) {
            throw new Exception(
                "Unable to update doctor with ID: "
                + doctor.getDoctorId(), e
            );
        }
    }

    // DELETE DOCTOR
    @Override
    public void deleteDoctor(int doctorId) throws Exception {

        try {
            doctorDAO.deleteDoctor(doctorId);

        } catch (SQLException e) {
            throw new Exception(
                "Unable to delete doctor with ID: " + doctorId, e
            );
        }
    }
}