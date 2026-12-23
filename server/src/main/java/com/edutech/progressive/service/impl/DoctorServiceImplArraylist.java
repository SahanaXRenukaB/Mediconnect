package com.edutech.progressive.service.impl;
import com.edutech.progressive.dao.DoctorDAO;
import com.edutech.progressive.entity.Doctor;
import com.edutech.progressive.service.DoctorService;

import java.util.ArrayList;
import java.util.List;
import javax.print.Doc;
import java.util.Comparator;

public class DoctorServiceImplArraylist  implements DoctorService{

    private static List<Doctor> doctorList=new ArrayList<>();

    @Override 
    public void emptyArrayList(){
        doctorList.clear();
        doctorList=new ArrayList<Doctor>();
    }
    @Override 
    public List<Doctor>getAllDoctors(){
        return doctorList;
    }

    @Override 
    public Integer addDoctor(Doctor doctor){
        doctorList.add(doctor);
        return doctorList.size();
    }

    @Override
    public List<Doctor> getDoctorSortedByExperience(){
        List<Doctor> doctors=getAllDoctors();
        doctors.sort(Comparator.comparing(Doctor::getYearsOfExperience));
        return doctors;
    }
    }
