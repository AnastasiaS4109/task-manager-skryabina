package com.skryabina.aa.medicine.service.med;

import com.skryabina.aa.medicine.service.med.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.skryabina.aa.medicine.dao.HospitalRepository;
import com.skryabina.aa.medicine.entity.Hospital;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

@Service
public class HospitalServiceImpl implements HospitalService {
    @Autowired
    private HospitalRepository hospitalRepositoryDao;


    public void save(Hospital hospital) {
        hospitalRepositoryDao.save(hospital);
    }

    @Override
    public int getHospitalIdByName(String name) {
        return hospitalRepositoryDao.getHospitalIdByHospitalName(name);
    }

    public Hospital getHospital(int id) {
        return hospitalRepositoryDao.findById(id).get();
    }

    public Set<Hospital> getAllHospitals(){
        TreeSet <Hospital> setOfHospitals = new TreeSet<>(Comparator.comparing(Hospital::getId));
       setOfHospitals.addAll(hospitalRepositoryDao.findAll());
        return setOfHospitals;
    }

    @Override
    public Set<Hospital> getAllHospitalsMoskva() {
        TreeSet <Hospital> setOfHospitalsMoskva = new TreeSet<>(Comparator.comparing(Hospital::getId));
        setOfHospitalsMoskva.addAll(hospitalRepositoryDao.getAllHospitalsMoskva());
        return setOfHospitalsMoskva;

    }

    @Override
    public Set<Hospital> getAllHospitalsStPetersburg() {
        TreeSet <Hospital> setOfHospitalsStPetersburg = new TreeSet<>(Comparator.comparing(Hospital::getId));
        setOfHospitalsStPetersburg.addAll(hospitalRepositoryDao.getAllHospitalsStPetersburg());
        return setOfHospitalsStPetersburg;
    }

    @Override
    public Set<Hospital> getAllHospitalsSamara() {
        TreeSet <Hospital> setOfHospitalsSamara = new TreeSet<>(Comparator.comparing(Hospital::getId));
        setOfHospitalsSamara.addAll(hospitalRepositoryDao.getAllHospitalsSamara());
        return setOfHospitalsSamara;
    }

    @Override
    public Set<Hospital> getAllHospitalsNizhnyNovgorod() {
        TreeSet <Hospital> setOfHospitalsNizhnyNovgorod = new TreeSet<>(Comparator.comparing(Hospital::getId));
        setOfHospitalsNizhnyNovgorod.addAll(hospitalRepositoryDao.getAllHospitalsNizhnyNovgorod());
        return setOfHospitalsNizhnyNovgorod;
    }


    public void deleteHospital(int id){
         hospitalRepositoryDao.deleteById(id);
    }
}


