package com.skryabina.aa.medicine.service.med.medicalStaff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.skryabina.aa.medicine.dao.medicalStaff.DoctorRepository;
import com.skryabina.aa.medicine.entity.medicalStaff.Doctor;
import com.skryabina.aa.task.model.DoctorDTO;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

@Service
public class DoctorServiceImpl implements DoctorService {
    @Autowired
    DoctorRepository doctorRepositoryDao;


    public Set<DoctorDTO> getAllDoctors() {
        TreeSet<DoctorDTO> setOfDoctorsDTO = new TreeSet<>(Comparator.comparing(DoctorDTO::getId));
        setOfDoctorsDTO.addAll(doctorRepositoryDao.findAllDoctors());
        return setOfDoctorsDTO;
    }


    @Transactional
    public void saveDoctor(Doctor doctor) {
        System.out.println("DOCTOR-START");
        doctorRepositoryDao.save(doctor);
        System.out.println("DOCTOR-END");
    }

    @Transactional
    public Doctor getDoctorById(int id) {
        System.out.println("DOCTOR-START");
        return doctorRepositoryDao.findById(id).get();

    }

    @Transactional
    public void deleteDoctor(int id) {
        System.out.println("DOCTOR-START");
        doctorRepositoryDao.deleteById(id);
    }
}
