package com.skryabina.aa.medicine.service.med.medicalStaff.patient;

import com.skryabina.aa.medicine.entity.patient.Normal;

import java.util.Set;


public interface NormalService {


    public void savePatient(Normal normalPatient);
//    public void saveNormal(Normal normalPatient);
    public Normal findBySnils(int snils);
    public Normal findById(int id);
    public void delete(int id);
    public Set<Normal> findAll();
}


