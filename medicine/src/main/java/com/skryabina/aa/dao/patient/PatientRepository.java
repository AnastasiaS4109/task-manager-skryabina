package com.skryabina.aa.medicine.dao.patient;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.skryabina.aa.medicine.entity.patient.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {

}
