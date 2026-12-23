package com.edutech.progressive.service.impl;

import com.edutech.progressive.entity.Clinic;
import com.edutech.progressive.repository.ClinicRepository;
import com.edutech.progressive.service.ClinicService;
import com.edutech.progressive.exception.ClinicAlreadyExistsException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClinicServiceImplJpa implements ClinicService {

    private ClinicRepository clinicRepository;

    @Autowired
    public ClinicServiceImplJpa(ClinicRepository clinicRepository) {
        this.clinicRepository = clinicRepository;
    }

    @Override
    public List<Clinic> getAllClinics() throws Exception {
        return clinicRepository.findAll();
    }

    @Override
    public Clinic getClinicById(int clinicId) throws Exception {
        return clinicRepository.findByClinicId(clinicId);
    }

    @Override
    public Integer addClinic(Clinic clinic) throws Exception {

        Clinic existingClinic =
                clinicRepository.findByClinicName(clinic.getClinicName());

        if (existingClinic != null) {
            throw new ClinicAlreadyExistsException(
                    "Clinic already exists");
        }

        Clinic savedClinic = clinicRepository.save(clinic);

        return savedClinic.getClinicId();
    }

    @Override
    public void updateClinic(Clinic clinic) throws Exception {

        Clinic existingClinic =
                clinicRepository.findByClinicId(clinic.getClinicId());

        if (existingClinic == null) {
            throw new RuntimeException("Clinic not found");
        }

        Clinic duplicateClinic =
                clinicRepository.findByClinicName(clinic.getClinicName());

        if (duplicateClinic != null &&
                duplicateClinic.getClinicId() != clinic.getClinicId()) {
            throw new ClinicAlreadyExistsException(
                    "Clinic already exists");
        }

        existingClinic.setClinicName(clinic.getClinicName());
        existingClinic.setLocation(clinic.getLocation());
        existingClinic.setDoctorId(clinic.getDoctorId());
        existingClinic.setContactNumber(clinic.getContactNumber());
        existingClinic.setEstablishedYear(clinic.getEstablishedYear());

        clinicRepository.save(existingClinic);
    }

    @Override
    public void deleteClinic(int clinicId) throws Exception {
        clinicRepository.deleteById(clinicId);
    }

    @Override
    public List<Clinic> getAllClinicByLocation(String location) {
        return clinicRepository.findAllByLocation(location);
    }

    @Override
    public List<Clinic> getAllClinicByDoctorId(int doctorId) {
        return clinicRepository.findAllByDoctorId(doctorId);
    }
}