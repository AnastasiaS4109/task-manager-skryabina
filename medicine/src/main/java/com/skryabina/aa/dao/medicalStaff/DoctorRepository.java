package com.skryabina.aa.medicine.dao.medicalStaff;

import com.skryabina.aa.medicine.entity.medicalStaff.Doctor;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.skryabina.aa.medicine.dao.medicalStaff.DoctorRepository;
import com.skryabina.aa.medicine.model.DoctorDTO;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
    @Query(value = "SELECT doctor.id, hospital.name, doctor.surname, doctor.name,doctor.middle_name,medical_department.name, doctor.position,doctor.rating, doctor.special_position FROM doctor inner join hospital on hospital.id=doctor.hospital_id inner join medical_department on medical_department.id=doctor.medical_department_id", nativeQuery = true)
    public List<DoctorDTO> findAllDoctors();
    @Modifying
    @Query(value = "INSERT into medical_staff (hospital_id, surname, name,middle_name,medical_department_id,position, rating) values (:hospitalId,:surname,:name,:middleName,:medicalDepartmentId,:position,:rating)", nativeQuery = true)
    public void saveMedStaff(int hospitalId, String surname, String name, String middleName, int medicalDepartmentId, String position, int rating);

    @Modifying
    @Query(value = "INSERT into doctor (hospital_id, surname, name,middle_name,medical_department_id,position, rating, special_position) values (?,?,?,?,?,?,?,?)", nativeQuery = true)
    public int saveDoctor(int hospitalId, String surname, String name, String middleName, int medicalDepartmentId, String position, int rating, String specialPosition);




}

