package com.edutech.progressive.service.impl;

import com.edutech.progressive.dto.UserRegistrationDTO;
import com.edutech.progressive.entity.User;
import com.edutech.progressive.entity.Patient;
import com.edutech.progressive.entity.Doctor;

import com.edutech.progressive.repository.UserRepository;
import com.edutech.progressive.repository.PatientRepository;
import com.edutech.progressive.repository.DoctorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
public class UserLoginServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserLoginServiceImpl(
            UserRepository userRepository,
            PatientRepository patientRepository,
            DoctorRepository doctorRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void registerUser(UserRegistrationDTO dto) throws Exception {

        if (!"PATIENT".equals(dto.getRole()) &&
                !"DOCTOR".equals(dto.getRole())) {

            throw new Exception(
                    "Invalid role. Only 'PATIENT' or 'DOCTOR' allowed.");
        }

        if (userRepository.findByUsername(dto.getUsername()) != null) {
            throw new Exception("Username already exists");
        }

        User user = new User();

        user.setUsername(dto.getUsername());
        user.setPassword(
                passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());

        if ("PATIENT".equals(dto.getRole())) {

            Patient patient = new Patient();

            patient.setFullName(dto.getFullName());
            patient.setContactNumber(dto.getContactNumber());
            patient.setEmail(dto.getEmail());
            patient.setAddress(dto.getAddress());
            patient.setDateOfBirth(dto.getDateOfBirth());

            patient = patientRepository.save(patient);

            user.setPatient(patient);

        } else {

            Doctor doctor = new Doctor();

            doctor.setFullName(dto.getFullName());
            doctor.setContactNumber(dto.getContactNumber());
            doctor.setEmail(dto.getEmail());
            doctor.setSpecialty(dto.getSpecialty());

            if (dto.getYearsOfExperience() != null) {
                doctor.setYearsOfExperience(
                        dto.getYearsOfExperience());
            }

            doctor = doctorRepository.save(doctor);

            user.setDoctor(doctor);
        }

        userRepository.save(user);
    }

    public User getUserByUsername(String username) {

        return userRepository.findByUsername(username);
    }

    public User getUserDetails(int userId) {

        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException(
                        "User not found with ID: " + userId));
    }

    @Override
    public UserDetails loadUserByUsername(String identifier)
            throws UsernameNotFoundException {

        User user = userRepository.findByUsername(identifier);

        if (user == null) {
            throw new UsernameNotFoundException(
                    "User not found: " + identifier);
        }

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.singletonList(
                        new SimpleGrantedAuthority(
                                "ROLE_" + user.getRole()
                        )
                )
        );
    }
}