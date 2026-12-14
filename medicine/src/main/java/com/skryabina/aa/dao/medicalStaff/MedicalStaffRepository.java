package com.skryabina.aa.medicine.dao.medicalStaff;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.skryabina.aa.medicine.entity.medicalStaff.MedicalStaff;

@Repository
public interface MedicalStaffRepository extends JpaRepository<MedicalStaff, Integer> {
}
