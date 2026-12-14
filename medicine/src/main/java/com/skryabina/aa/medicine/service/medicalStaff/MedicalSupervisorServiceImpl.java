package com.skryabina.aa.medicine.service.med.medicalStaff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.skryabina.aa.medicine.dao.medicalStaff.DoctorRepository;
import com.skryabina.aa.medicine.dao.medicalStaff.MedicalSupervisorRepository;
import com.skryabina.aa.medicine.entity.medicalStaff.MedicalSupervisor;
import com.skryabina.aa.task.model.MedicalSupervisorDTO;

import java.util.Set;

@Service
public class MedicalSupervisorServiceImpl implements MedicalSupervisorService {
    @Autowired
    MedicalSupervisorRepository medicalSupervisorRepository;

    @Autowired
    private DoctorRepository doctorRepositoryDao;


    public Set<MedicalSupervisorDTO> getAllMedicalSupervisors() {
        return medicalSupervisorRepository.findAllMedSupervisors();
    }

    public MedicalSupervisor findMedicalSupervisorById(int id) {
        return medicalSupervisorRepository.findById(id).get();
    }

    @Transactional
    public void saveMedicalSupervisor(MedicalSupervisor medicalSupervisor) {
        System.out.println("SAVE_D_" + medicalSupervisor);
        medicalSupervisorRepository.save(medicalSupervisor);
        System.out.println("DOCTOR-END");
    }
    public void deleteMedicalSupervisor(int id) {
        medicalSupervisorRepository.deleteById(id);
    }


}
