package com.edutech.progressive.service.impl;

import com.edutech.progressive.dto.DoctorDTO;
import com.edutech.progressive.entity.Doctor;
import com.edutech.progressive.entity.User;
import com.edutech.progressive.repository.DoctorRepository;
import com.edutech.progressive.repository.ClinicRepository;
import com.edutech.progressive.repository.UserRepository;
import com.edutech.progressive.service.DoctorService;
import com.edutech.progressive.exception.DoctorAlreadyExistsException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
public class DoctorServiceImplJpa implements DoctorService {

    private DoctorRepository doctorRepository;
    private ClinicRepository clinicRepository;

    @Autowired(required = false)
    private UserRepository userRepository;

    @Autowired(required = false)
    private PasswordEncoder passwordEncoder;

    public DoctorServiceImplJpa(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Autowired
    public DoctorServiceImplJpa(
            DoctorRepository doctorRepository,
            ClinicRepository clinicRepository) {

        this.doctorRepository = doctorRepository;
        this.clinicRepository = clinicRepository;
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public Doctor getDoctorById(int doctorId) {
        return doctorRepository.findByDoctorId(doctorId);
    }

    @Override
    public Integer addDoctor(Doctor doctor) {

        Doctor existingDoctor =
                doctorRepository.findByEmail(doctor.getEmail());

        if (existingDoctor != null) {
            throw new DoctorAlreadyExistsException(
                    "Doctor already exists");
        }

        Doctor savedDoctor = doctorRepository.save(doctor);
        return savedDoctor.getDoctorId();
    }

    @Override
    public void updateDoctor(Doctor doctor) {

        Doctor existingDoctor =
                doctorRepository.findByDoctorId(doctor.getDoctorId());

        if (existingDoctor == null) {
            throw new RuntimeException("Doctor not found");
        }

        Doctor duplicateDoctor =
                doctorRepository.findByEmail(doctor.getEmail());

        if (duplicateDoctor != null &&
                duplicateDoctor.getDoctorId() != doctor.getDoctorId()) {
            throw new DoctorAlreadyExistsException(
                    "Doctor already exists");
        }

        existingDoctor.setFullName(doctor.getFullName());
        existingDoctor.setSpecialty(doctor.getSpecialty());
        existingDoctor.setContactNumber(doctor.getContactNumber());
        existingDoctor.setEmail(doctor.getEmail());
        existingDoctor.setYearsOfExperience(
                doctor.getYearsOfExperience());

        doctorRepository.save(existingDoctor);
    }

    @Override
    @Transactional
    public void deleteDoctor(int doctorId) {

        if (clinicRepository != null) {
            clinicRepository.deleteByDoctorId(doctorId);
        }

        doctorRepository.deleteById(doctorId);
    }

    @Override
    public List<Doctor> getDoctorSortedByExperience() {

        List<Doctor> doctors = doctorRepository.findAll();
        Collections.sort(doctors);
        return doctors;
    }

    @Override
    @Transactional
    public void modifyDoctorDetails(DoctorDTO doctorDTO)
            throws Exception {

        Doctor doctor =
                doctorRepository.findByDoctorId(
                        doctorDTO.getDoctorId());

        if (doctor == null) {
            throw new RuntimeException("Doctor not found");
        }

        if (doctorDTO.getEmail() != null) {
            Doctor duplicate =
                    doctorRepository.findByEmail(
                            doctorDTO.getEmail());

            if (duplicate != null &&
                    duplicate.getDoctorId() != doctor.getDoctorId()) {
                throw new DoctorAlreadyExistsException(
                        "Doctor already exists");
            }

            doctor.setEmail(doctorDTO.getEmail());
        }

        if (doctorDTO.getFullName() != null) {
            doctor.setFullName(doctorDTO.getFullName());
        }

        if (doctorDTO.getContactNumber() != null) {
            doctor.setContactNumber(
                    doctorDTO.getContactNumber());
        }

        if (doctorDTO.getSpecialty() != null) {
            doctor.setSpecialty(doctorDTO.getSpecialty());
        }

        if (doctorDTO.getYearsOfExperience() != null) {
            doctor.setYearsOfExperience(
                    doctorDTO.getYearsOfExperience());
        }

        doctorRepository.save(doctor);

        if (userRepository != null) {

            User user = userRepository.findAll().stream()
                    .filter(u -> u.getDoctor() != null &&
                            u.getDoctor().getDoctorId()
                                    == doctor.getDoctorId())
                    .findFirst()
                    .orElse(null);

            if (user != null) {

                if (doctorDTO.getUsername() != null) {
                    user.setUsername(doctorDTO.getUsername());
                }

                if (doctorDTO.getPassword() != null &&
                        !doctorDTO.getPassword().isEmpty()) {

                    if (passwordEncoder == null) {
                        throw new IllegalStateException(
                                "Password encoder unavailable");
                    }

                    user.setPassword(
                            passwordEncoder.encode(
                                    doctorDTO.getPassword()));
                }

                userRepository.save(user);
            }
        }
    }
}