package skryabina.aa.task.dao.medicine.medicalStaff;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import skryabina.aa.task.entity.medicine.medicalStaff.MedicalStaff;

@Repository
public interface MedicalStaffRepository extends JpaRepository<MedicalStaff, Integer> {
}
