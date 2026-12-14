package com.skryabina.aa.medicine.service.med;

import com.skryabina.aa.medicine.entity.Hospital;


import java.util.Set;

public interface HospitalService {
    public Set<Hospital> getAllHospitals();
    public Set<Hospital> getAllHospitalsMoskva();
    public Set<Hospital> getAllHospitalsStPetersburg();
    public Set<Hospital> getAllHospitalsSamara();
    public Set<Hospital> getAllHospitalsNizhnyNovgorod();
    public void deleteHospital(int id);
    public Hospital getHospital(int id);
    public void save(Hospital hospital);
    public int getHospitalIdByName(String name);
}


