package com.skryabina.aa.medicine.dao;

import com.skryabina.aa.medicine.entity.MedicalDepartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.skryabina.aa.medicine.entity.MedicalDepartment;

@Repository
public interface MedicalDepartmentRepository extends JpaRepository<MedicalDepartment, Integer> {
    @Query(value = "select id from medical_department where name =:medicalDepartmentName ", nativeQuery = true)
    public int getMedicalDepartmentIdByMedicalDepartmentName(String medicalDepartmentName);}

