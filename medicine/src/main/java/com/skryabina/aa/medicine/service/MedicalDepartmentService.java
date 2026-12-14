package com.skryabina.aa.medicine.service.med;


import com.skryabina.aa.medicine.entity.MedicalDepartment;

import java.util.Set;


public interface MedicalDepartmentService {
    public void deleteMedicalDepartment(int id);
    public Set<MedicalDepartment> getAllMedicalDepartments();
    public void save(MedicalDepartment medicalDepartment);
    public MedicalDepartment getMedicalDepartmentById(int id);
    public boolean checkMatching(String valueFromView, String wordsForQuery);
    public int getMedicalDepartmentIdByMedicalDepartmentName(String medicalDepartmentName);


}
