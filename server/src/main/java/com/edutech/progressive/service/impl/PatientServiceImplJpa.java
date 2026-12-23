package com.edutech.progressive.service.impl;

import com.edutech.progressive.dto.PatientDTO;
import com.edutech.progressive.entity.Patient;
import com.edutech.progressive.entity.User;
import com.edutech.progressive.repository.PatientRepository;
import com.edutech.progressive.repository.BillingRepository;
import com.edutech.progressive.repository.UserRepository;
import com.edutech.progressive.service.PatientService;
import com.edutech.progressive.exception.PatientNotFoundException;
import com.edutech.progressive.exception.PatientAlreadyExistsException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Primary
@Service
public class PatientServiceImplJpa implements PatientService {

    private final PatientRepository patientRepository;
    private final BillingRepository billingRepository;

    @Autowired(required = false)
    private UserRepository userRepository;

    @Autowired(required = false)
    private PasswordEncoder passwordEncoder;

    public PatientServiceImplJpa(
            PatientRepository patientRepository) {

        this.patientRepository = patientRepository;
        this.billingRepository = null;
    }

    @Autowired
    public PatientServiceImplJpa(
            PatientRepository patientRepository,
            BillingRepository billingRepository) {

        this.patientRepository = patientRepository;
        this.billingRepository = billingRepository;
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @Override
    public Integer addPatient(Patient patient) {

        Patient existingPatient =
                patientRepository.findByEmail(patient.getEmail());

        if (existingPatient != null) {
            throw new PatientAlreadyExistsException(
                    "Patient already exists");
        }

        Patient savedPatient = patientRepository.save(patient);
        return savedPatient.getPatientId();
    }

    @Override
    public List<Patient> getAllPatientSortedByName() {

        return patientRepository.findAll(
                Sort.by(Sort.Direction.ASC, "fullName"));
    }

    @Override
    public Patient getPatientById(int patientId) {

        Patient patient =
                patientRepository.findByPatientId(patientId);

        if (patient == null) {
            throw new PatientNotFoundException(
                    "Patient not found");
        }

        return patient;
    }

    @Override
    public void updatePatient(Patient patient) {

        Patient existingPatient =
                patientRepository.findByPatientId(
                        patient.getPatientId());

        if (existingPatient == null) {
            throw new PatientNotFoundException(
                    "Patient not found");
        }

        Patient duplicatePatient =
                patientRepository.findByEmail(patient.getEmail());

        if (duplicatePatient != null &&
                duplicatePatient.getPatientId()
                        != patient.getPatientId()) {

            throw new PatientAlreadyExistsException(
                    "Patient already exists");
        }

        patientRepository.save(patient);
    }

    @Override
    @Transactional
    public void deletePatient(int patientId) {

        if (billingRepository != null) {
            billingRepository.deleteByPatientId(patientId);
        }

        patientRepository.deleteById(patientId);
    }

    @Override
    public void emptyArrayList() {
    }

    @Override
    @Transactional
    public void modifyPatientDetails(PatientDTO patientDTO) {

        Patient patient =
                patientRepository.findByPatientId(
                        patientDTO.getPatientId());

        if (patient == null) {
            throw new PatientNotFoundException(
                    "Patient not found");
        }

        if (patientDTO.getEmail() != null) {

            Patient duplicate =
                    patientRepository.findByEmail(
                            patientDTO.getEmail());

            if (duplicate != null &&
                    duplicate.getPatientId()
                            != patient.getPatientId()) {

                throw new PatientAlreadyExistsException(
                        "Patient already exists");
            }

            patient.setEmail(patientDTO.getEmail());
        }

        if (patientDTO.getFullName() != null) {
            patient.setFullName(patientDTO.getFullName());
        }

        if (patientDTO.getDateOfBirth() != null) {
            patient.setDateOfBirth(patientDTO.getDateOfBirth());
        }

        if (patientDTO.getContactNumber() != null) {
            patient.setContactNumber(
                    patientDTO.getContactNumber());
        }

        if (patientDTO.getAddress() != null) {
            patient.setAddress(patientDTO.getAddress());
        }

        patientRepository.save(patient);

        if (userRepository != null) {

            User user = userRepository.findAll().stream()
                    .filter(u -> u.getPatient() != null &&
                            u.getPatient().getPatientId()
                                    == patient.getPatientId())
                    .findFirst()
                    .orElse(null);

            if (user != null) {

                if (patientDTO.getUsername() != null) {
                    user.setUsername(patientDTO.getUsername());
                }

                if (patientDTO.getPassword() != null &&
                        !patientDTO.getPassword().isEmpty()) {

                    if (passwordEncoder == null) {
                        throw new IllegalStateException(
                                "Password encoder unavailable");
                    }

                    user.setPassword(
                            passwordEncoder.encode(
                                    patientDTO.getPassword()));
                }

                userRepository.save(user);
            }
        }
    }
}