
package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.entity.Doctor;
import com.edutech.progressive.config.DatabaseConnectionManager;

public class DoctorDAOImpl implements DoctorDAO {

    // ADD DOCTOR
    @Override
    public int addDoctor(Doctor doctor) throws SQLException {

        String sql = "INSERT INTO doctor "
                + "(full_name, specialty, contact_number, email, years_of_experience) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, doctor.getFullName());
            statement.setString(2, doctor.getSpecialty());
            statement.setString(3, doctor.getContactNumber());
            statement.setString(4, doctor.getEmail());
            statement.setInt(5, doctor.getYearsOfExperience());

            statement.executeUpdate();

            try (ResultSet resultSet = statement.getGeneratedKeys()) {

                if (resultSet.next()) {
                    int generatedId = resultSet.getInt(1);
                    doctor.setDoctorId(generatedId);
                    return generatedId;
                } else {
                    throw new SQLException("Failed to generate Doctor ID");
                }
            }

        } catch (SQLException e) {
            throw e;
        }
    }

    // GET DOCTOR BY ID
    @Override
    public Doctor getDoctorById(int doctorId) throws SQLException {

        String sql = "SELECT * FROM doctor WHERE doctor_id = ?";

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, doctorId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Doctor doctor = new Doctor();

                    doctor.setDoctorId(resultSet.getInt("doctor_id"));
                    doctor.setFullName(resultSet.getString("full_name"));
                    doctor.setSpecialty(resultSet.getString("specialty"));
                    doctor.setContactNumber(resultSet.getString("contact_number"));
                    doctor.setEmail(resultSet.getString("email"));
                    doctor.setYearsOfExperience(
                            resultSet.getInt("years_of_experience"));

                    return doctor;
                }
            }

        } catch (SQLException e) {
            throw e;
        }

        return null;
    }

    // UPDATE DOCTOR
    @Override
    public void updateDoctor(Doctor doctor) throws SQLException {

        String sql = "UPDATE doctor SET full_name = ?, specialty = ?, "
                + "contact_number = ?, email = ?, years_of_experience = ? "
                + "WHERE doctor_id = ?";

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, doctor.getFullName());
            statement.setString(2, doctor.getSpecialty());
            statement.setString(3, doctor.getContactNumber());
            statement.setString(4, doctor.getEmail());
            statement.setInt(5, doctor.getYearsOfExperience());
            statement.setInt(6, doctor.getDoctorId());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw e;
        }
    }

    // DELETE DOCTOR
    @Override
    public void deleteDoctor(int doctorId) throws SQLException {

        String sql = "DELETE FROM doctor WHERE doctor_id = ?";

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, doctorId);

            statement.executeUpdate();

        } catch (SQLException e) {
            throw e;
        }
    }

    // GET ALL DOCTORS
    @Override
    public List<Doctor> getAllDoctors() throws SQLException {

        List<Doctor> doctors = new ArrayList<>();

        String sql = "SELECT * FROM doctor";

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Doctor doctor = new Doctor();

                doctor.setDoctorId(resultSet.getInt("doctor_id"));
                doctor.setFullName(resultSet.getString("full_name"));
                doctor.setSpecialty(resultSet.getString("specialty"));
                doctor.setContactNumber(resultSet.getString("contact_number"));
                doctor.setEmail(resultSet.getString("email"));
                doctor.setYearsOfExperience(
                        resultSet.getInt("years_of_experience"));

                doctors.add(doctor);
            }

        } catch (SQLException e) {
            throw e;
        }

        return doctors;
    }
}
