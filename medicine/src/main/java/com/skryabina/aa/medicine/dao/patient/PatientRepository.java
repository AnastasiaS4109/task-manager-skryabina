package skryabina.aa.task.dao.medicine.patient;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import skryabina.aa.task.entity.medicine.patient.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {

}
