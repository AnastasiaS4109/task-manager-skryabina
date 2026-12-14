package com.skryabina.aa.medicine.service.med.medicalStaff;

import com.skryabina.aa.medicine.entity.medicalStaff.Doctor;
import com.skryabina.aa.task.model.DoctorDTO;

import java.util.Set;

public interface DoctorService {
    public Set<DoctorDTO> getAllDoctors();

    public void saveDoctor(Doctor doctor);

    public Doctor getDoctorById(int id);
    public void deleteDoctor(int id);
}
