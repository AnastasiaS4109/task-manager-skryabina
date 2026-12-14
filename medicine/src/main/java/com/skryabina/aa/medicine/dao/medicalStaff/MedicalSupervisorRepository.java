package skryabina.aa.task.dao.medicine.medicalStaff;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import skryabina.aa.task.entity.medicine.medicalStaff.MedicalSupervisor;
import skryabina.aa.task.model.MedicalSupervisorDTO;

import java.util.Set;

@Repository
public interface MedicalSupervisorRepository extends JpaRepository<MedicalSupervisor, Integer> {
    @Query(value = "SELECT medical_supervisor.id, hospital.name, medical_department.name,medical_supervisor.surname,medical_supervisor.name, medical_supervisor.middle_name,medical_supervisor.position,medical_supervisor.rating,medical_supervisor.telephone FROM medical_supervisor inner join hospital on hospital.id=medical_supervisor.hospital_id inner join medical_department on medical_department.id=medical_supervisor.medical_department_id", nativeQuery = true)
    public Set<MedicalSupervisorDTO> findAllMedSupervisors();

}
