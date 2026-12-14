package com.skryabina.aa.medicine.controller.patient;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import com.skryabina.aa.medicine.entity.Hospital;
import com.skryabina.aa.medicine.entity.patient.Normal;
import com.skryabina.aa.medicine.service.med.medicalStaff.HospitalService;
import com.skryabina.aa.medicine.service.med.medicalStaff.HospitalServiceImpl;
import com.skryabina.aa.medicine.service.medicalStaff.patient.NormalService;
import com.skryabina.aa.medicine.supplementary.Supplementary;

import java.util.Set;

@Controller

public class NormalController {
    @Autowired
    private Supplementary supplementary;
    @Autowired
    private NormalService normalService;

    @Autowired
    private HospitalServiceImpl hospitalServiceImpl;

    @Autowired
    private HospitalService hospitalService;

    @RequestMapping(value = "/register/normal/patient", method = RequestMethod.GET)
    public String registerNormalPatient(Model model) {
        System.out.println("REGISTER");
        Normal normalPatient = new Normal();
        supplementary.fillInModel(model, "normalPatient", normalPatient);
        return "/med/llm/patient/register_normal_patient";
    }

    @RequestMapping(value = "/save/new/normal/patient", method = RequestMethod.POST)
    public String saveNewNormalPatient( Model model,Normal normalPatient) {
        System.out.println("SAVE");
        System.out.println("DATE_OF_BIRTH:: "+normalPatient.getDateOfBirth());
        normalService.savePatient(normalPatient);
        listNormalPatients(model);
        return "/med/llm/administrator/normal_patient/set_of_normal_patients";
    }
    @RequestMapping(value = "/save/updated/normal/patient")
    public String saveUpdatedNormalPatient(Model model, Normal normalPatient) {
        normalService.savePatient(normalPatient);
        return listNormalPatients(model);
    }

    @RequestMapping(value = "/login/normal/patient", method = RequestMethod.GET)
    public String loginNormalPatient(Model model) {
        String snils= "";
        supplementary.fillInModel(model, "snils",snils);
        return "/med/llm/patient/login_normal_patient";

    }

    @RequestMapping(value = "/verify/normal/patient", method = RequestMethod.POST)
    public String verifyNormalPatient(Model model, @RequestParam("snils") String snils) {
        Normal normalPatient = normalService.findBySnils(Integer.parseInt(snils));
        System.out.println("SNILS"+snils);
        System.out.println("SNILS"+ model.getAttribute("snils"));
        supplementary.fillInModel(model, "snils",snils);
        Set<Hospital> setOfHospitalsMoskva=hospitalServiceImpl.getAllHospitalsMoskva();
        System.out.println("Москва БОЛЬНИЦЫ");
        System.out.println(setOfHospitalsMoskva);
        Set<Hospital> setOfHospitalsStPeterburg=hospitalServiceImpl.getAllHospitalsStPetersburg();
        System.out.println(setOfHospitalsStPeterburg);
        Set<Hospital> setOfHospitalsSamara=hospitalServiceImpl.getAllHospitalsSamara();
        System.out.println(setOfHospitalsSamara);
        Set<Hospital> setOfHospitalsNizhnyNovgorod=hospitalServiceImpl.getAllHospitalsNizhnyNovgorod();
        System.out.println(setOfHospitalsNizhnyNovgorod);
        supplementary.fillInModel(model, "setOfHospitalsMoskva",setOfHospitalsMoskva);
        supplementary.fillInModel(model, "setOfHospitalsStPeterburg",setOfHospitalsStPeterburg);
        supplementary.fillInModel(model, "setOfHospitalsSamara",setOfHospitalsSamara);
        supplementary.fillInModel(model, "setOfHospitalsNizhnyNovgorod",setOfHospitalsNizhnyNovgorod);
        if (normalPatient == null)
            return "/med/llm/patient/login_normal_patient_with_message";
        else return "/med/llm/patient/dialog";
    }


    @RequestMapping(value = "/list/patients", method = RequestMethod.GET)
    public String listNormalPatients(Model model) {
        System.out.println("BEFORE_SET");
        Set<Normal> setOfNormalPatients = normalService.findAll();
        System.out.println("AFTER_SET");
        System.out.println(setOfNormalPatients);
       supplementary.fillInModel(model,"setOfNormalPatients",setOfNormalPatients);
        return "/med/llm/administrator/normal_patient/set_of_normal_patients";
    }

    @Transactional
    @RequestMapping(value = "/update/normal/patient/{id}", method = RequestMethod.GET)
    public ModelAndView updateNormalPatient(Model model, @PathVariable(name = "id") String id) {
        ModelAndView mav = new ModelAndView("/med/llm/administrator/normal_patient/update_normal_patient");
       Normal normal = normalService.findById(Integer.valueOf(id));
        mav.addObject("normalPatient", normal);
        return mav;
    }

    @RequestMapping(value = "/delete/normal/patient/{id}", method = RequestMethod.GET)
    public String deleteNormalPatient(Model model, @PathVariable(name = "id") String id) {
        normalService.delete(Integer.parseInt(id));
        Set<Hospital> setOfHospitals = hospitalService.getAllHospitals();
        supplementary.fillInModel(model, "setOfHospitals", setOfHospitals);
        return "/med/llm/administrator/hospital/set_of_hospitals";
    }
}
