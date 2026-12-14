package com.skryabina.aa.medicine.service.med.medicalStaff;


import com.skryabina.aa.medicine.entity.medicalStaff.MedicalSupervisor;
import com.skryabina.aa.task.model.MedicalSupervisorDTO;

import java.util.Set;


public interface MedicalSupervisorService {
    public void saveMedicalSupervisor(MedicalSupervisor medicalSupervisor);
    Set<MedicalSupervisorDTO> getAllMedicalSupervisors();
    public MedicalSupervisor findMedicalSupervisorById(int id);
    public void deleteMedicalSupervisor(int id);
}
