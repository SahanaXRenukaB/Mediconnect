package com.edutech.progressive.dao;

import com.edutech.progressive.entity.Patient;
import com.edutech.progressive.config.DatabaseConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

public class PatientDAOImpl implements PatientDAO {

    @Override
    public int addPatient(Patient patient) throws SQLException {

        String sql = "INSERT INTO patient "
                + "(full_name, date_of_birth, contact_number, email, address) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, patient.getFullName());

            ps.setDate(2, new java.sql.Date(
                    patient.getDateOfBirth().getTime()));

            ps.setString(3, patient.getContactNumber());
            ps.setString(4, patient.getEmail());
            ps.setString(5, patient.getAddress());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    int id = rs.getInt(1);
                    patient.setPatientId(id);
                    return id;
                }
            }

            return -1;
        }
    }

    @Override
    public Patient getPatientById(int patientId) throws SQLException {

        String sql = "SELECT * FROM patient WHERE patient_id = ?";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapRowToPatient(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void updatePatient(Patient patient) throws SQLException {

        String sql = "UPDATE patient SET "
                + "full_name = ?, "
                + "date_of_birth = ?, "
                + "contact_number = ?, "
                + "email = ?, "
                + "address = ? "
                + "WHERE patient_id = ?";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, patient.getFullName());

            ps.setDate(2, new java.sql.Date(
                    patient.getDateOfBirth().getTime()));

            ps.setString(3, patient.getContactNumber());
            ps.setString(4, patient.getEmail());
            ps.setString(5, patient.getAddress());
            ps.setInt(6, patient.getPatientId());

            ps.executeUpdate();
        }
    }

    @Override
    public void deletePatient(int patientId) throws SQLException {

        String sql = "DELETE FROM patient WHERE patient_id = ?";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);

            ps.executeUpdate();
        }
    }

    @Override
    public List<Patient> getAllPatients() throws SQLException {

        List<Patient> patients = new ArrayList<>();

        String sql = "SELECT * FROM patient";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                patients.add(mapRowToPatient(rs));
            }
        }

        return patients;
    }

    private Patient mapRowToPatient(ResultSet rs)
            throws SQLException {

        Patient patient = new Patient();

        patient.setPatientId(rs.getInt("patient_id"));
        patient.setFullName(rs.getString("full_name"));
        patient.setDateOfBirth(rs.getDate("date_of_birth"));
        patient.setContactNumber(rs.getString("contact_number"));
        patient.setEmail(rs.getString("email"));
        patient.setAddress(rs.getString("address"));

        return patient;
    }
}