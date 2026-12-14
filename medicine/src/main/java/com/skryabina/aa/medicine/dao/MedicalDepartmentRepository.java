package skryabina.aa.task.dao.medicine;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import skryabina.aa.task.entity.medicine.MedicalDepartment;

@Repository
public interface MedicalDepartmentRepository extends JpaRepository<MedicalDepartment, Integer> {
    @Query(value = "select id from medical_department where name =:medicalDepartmentName ", nativeQuery = true)
    public int getMedicalDepartmentIdByMedicalDepartmentName(String medicalDepartmentName);}

