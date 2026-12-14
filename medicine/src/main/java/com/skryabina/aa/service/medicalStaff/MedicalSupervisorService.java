package skryabina.aa.task.service.med.medicalStaff;


import skryabina.aa.task.entity.medicine.medicalStaff.MedicalSupervisor;
import skryabina.aa.task.model.MedicalSupervisorDTO;

import java.util.Set;


public interface MedicalSupervisorService {
    public void saveMedicalSupervisor(MedicalSupervisor medicalSupervisor);
    Set<MedicalSupervisorDTO> getAllMedicalSupervisors();
    public MedicalSupervisor findMedicalSupervisorById(int id);
    public void deleteMedicalSupervisor(int id);
}
