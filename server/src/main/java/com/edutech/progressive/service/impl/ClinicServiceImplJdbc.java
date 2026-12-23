
package com.edutech.progressive.service.impl;

import java.util.List;
import java.sql.SQLException;
import com.edutech.progressive.dao.ClinicDAO;
import com.edutech.progressive.entity.Clinic;
import com.edutech.progressive.service.ClinicService;

public class ClinicServiceImplJdbc implements ClinicService {

    private final ClinicDAO clinicDAO;

    public ClinicServiceImplJdbc(ClinicDAO clinicDAO) {
        this.clinicDAO = clinicDAO;
    }

    @Override
    public List<Clinic> getAllClinics() {
        try {
            return clinicDAO.getAllClinics();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to retrieve all clinics", e);
        }
    }

    @Override
    public Clinic getClinicById(int clinicId) {
        try {
            return clinicDAO.getClinicById(clinicId);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to retrieve clinic with ID: " + clinicId, e);
        }
    }

    @Override
    public Integer addClinic(Clinic clinic) {
        try {
            return clinicDAO.addClinic(clinic);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to add clinic: " + clinic.getClinicName(), e);
        }
    }

    @Override
    public void updateClinic(Clinic clinic) {
        try {
            clinicDAO.updateClinic(clinic);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update clinic with ID: " + clinic.getClinicId(), e);
        }
    }

    @Override
    public void deleteClinic(int clinicId) {
        try {
            clinicDAO.deleteClinic(clinicId);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete clinic with ID: " + clinicId, e);
        }
    }
}
