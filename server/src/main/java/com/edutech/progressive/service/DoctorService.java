
package com.edutech.progressive.service;

import java.util.List;

import com.edutech.progressive.entity.Doctor;
import com.edutech.progressive.dto.DoctorDTO;

public interface DoctorService {

    List<Doctor> getAllDoctors() throws Exception;

    Integer addDoctor(Doctor doctor) throws Exception;

    List<Doctor> getDoctorSortedByExperience() throws Exception;

    // Default method
    default void emptyArrayList() {
    }

    // Default methods for JDBC operations
    default void updateDoctor(Doctor doctor) throws Exception {
        throw new UnsupportedOperationException(
                "Update operation is not supported");
    }

    default void deleteDoctor(int doctorId) throws Exception {
        throw new UnsupportedOperationException(
                "Delete operation is not supported");
    }

    default Doctor getDoctorById(int doctorId) throws Exception {
        throw new UnsupportedOperationException(
                "Get doctor by ID is not supported");
    }

    // Reserved for JPA implementation
    default void modifyDoctorDetails(DoctorDTO doctorDTO) throws Exception {
        throw new UnsupportedOperationException(
                "Modify doctor details is not supported");
    }
}
