package com.edutech.progressive.service.impl;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Patient;
import com.edutech.progressive.service.PatientService;

@Service 
public class PatientServiceImplArraylist implements PatientService {
    
    private List<Patient> patientList = new ArrayList<>();

    public List<Patient> getAllPatients(){
        return patientList;
    }

    public Integer addPatient(Patient patient){
        patientList.add(patient);
        return patientList.size();
    }

    public void emptyArrayList(){
        patientList.clear();
        List<Patient> patientList = new ArrayList<Patient>();
    }

    public Patient getPatientById(int patientId){
        return null;
    }

    public void updatePatient(Patient patient){
    }
    public void deletePatient(int patientId){
    }

    @Override
    public List<Patient> getAllPatientSortedByName() {
       List<Patient> patients = getAllPatients();
       patients.sort(Comparator.comparing(Patient::getFullName));
       return patients;
    }
}