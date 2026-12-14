package com.skryabina.aa.medicine.service.med.medicalStaff.patient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.skryabina.aa.medicine.dao.patient.NormalRepository;
import com.skryabina.aa.medicine.entity.patient.Normal;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
@Service
public class NormalServiceImpl implements NormalService {
    @Autowired
    NormalRepository normalRepositoryDao;

    public void savePatient(Normal normalPatient) {
        System.out.println("DATE_OF_BIRTH:: "+normalPatient.getDateOfBirth());
        normalRepositoryDao.save(normalPatient);
    }

//    public void saveNormal(Normal normalPatient) {
//        normalRepositoryDao.saveNormalPatient(normalPatient.getSurname(),normalPatient.getName(),normalPatient.getMiddle_name(),normalPatient.getSnils(), normalPatient.getDate_of_birth(), normalPatient.getAddress());
//    }

    public Normal findBySnils(int snils) {
        return normalRepositoryDao.findNormalPatientBySnils(snils);
    }
    public Normal findById(int id) {
        return normalRepositoryDao.findById(id).get();
    }
    public Set<Normal> findAll() {
        TreeSet <Normal> setOfNormalPatients = new TreeSet<>(Comparator.comparing(Normal::getId));
        setOfNormalPatients.addAll(normalRepositoryDao.findAll());
        return setOfNormalPatients;
    }

    public void delete(int id) {
        normalRepositoryDao.deleteById(id);
    }


}
