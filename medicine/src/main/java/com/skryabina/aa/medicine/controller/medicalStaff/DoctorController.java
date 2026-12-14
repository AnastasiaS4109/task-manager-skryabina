package com.skryabina.aa.medicine.controller;

import com.skryabina.aa.medicine.entity.medicalStaff.Doctor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import com.skryabina.aa.medicine.entity.Hospital;
import com.skryabina.aa.medicine.entity.MedicalDepartment;
import com.skryabina.aa.medicine.entity.medicalStaff.Doctor;
import com.skryabina.aa.medicine.model.DtoEntityConverter;
import com.skryabina.aa.medicine.service.med.HospitalService;
import com.skryabina.aa.medicine.service.med.MedicalDepartmentService;
import com.skryabina.aa.medicine.service.med.medicalStaff.DoctorService;
import com.skryabina.aa.medicine.supplementary.Supplementary;


import java.util.Set;
import java.util.TreeSet;

@Controller
@RequiredArgsConstructor
public class DoctorController {

    private final Supplementary supplementary;
    @Autowired
    private final com.skryabina.aa.medicine.service.med.HospitalService hospitalService;
    @Autowired
    private final MedicalDepartmentService medicalDepartmentService;
    @Autowired
    private com.skryabina.aa.medicine.service.med.medicalStaff.DoctorService doctorService;
    @Autowired
    private final DtoEntityConverter dtoToEntityConverter;

    @RequestMapping(value = "/add/doctor")
    public String addNewDoctor(Model model) {
        com.skryabina.aa.medicine.model.DoctorDTO doctor = new com.skryabina.aa.medicine.model.DoctorDTO();
        doctor.setPosition(com.skryabina.aa.medicine.supplementary.POSITION.DOCTOR.getValue());
        supplementary.fillInModel(model, "doctor", doctor);
        Set<Hospital> setOfHospitals = hospitalService.getAllHospitals();
        Set<MedicalDepartment> setOfMedicalDepartments = medicalDepartmentService.getAllMedicalDepartments();
        supplementary.fillInModel(model, "setOfHospitals", new TreeSet<>(setOfHospitals.stream().map(Hospital::getName).toList()));
        supplementary.fillInModel(model, "setOfMedicalDepartments", new TreeSet<>(setOfMedicalDepartments.stream().map(MedicalDepartment::getName).toList()));
        return "/med/llm/administrator/medical_staff/add_doctor";
    }

    @RequestMapping(value = "/list/doctors")
    public String listDoctors(Model model) {
        Set<com.skryabina.aa.medicine.model.DoctorDTO> setOfDoctors = doctorService.getAllDoctors();
        supplementary.fillInModel(model, "setOfDoctors", setOfDoctors);
        System.out.println("LIST_DOCTORS");
        System.out.println(setOfDoctors);
        return "/med/llm/administrator/medical_staff/set_of_doctors";
    }


    @Transactional
    @RequestMapping(value = "/update/doctor/{id}", method = RequestMethod.GET)
    public ModelAndView updateDoctor(Model model, @PathVariable(name = "id") String id) {
        ModelAndView mav = new ModelAndView("/med/llm/administrator/medical_staff/update_doctor");
        Doctor d= doctorService.getDoctorById(Integer.parseInt(id));
        com.skryabina.aa.medicine.model.DoctorDTO doctorDto=dtoToEntityConverter.convert(d);
        System.out.println("RATING: "+doctorDto.getRating() );
        System.out.println("POSITION: "+doctorDto.getPosition() );
        mav.addObject("doctor", doctorDto);
        Set<Hospital> setOfHospitals = hospitalService.getAllHospitals();
        Set<MedicalDepartment> setOfMedicalDepartments = medicalDepartmentService.getAllMedicalDepartments();
        supplementary.fillInModel(model, "setOfHospitals", new TreeSet<>(setOfHospitals.stream().map(Hospital::getName).toList()));
        supplementary.fillInModel(model, "setOfMedicalDepartments", new TreeSet<>(setOfMedicalDepartments.stream().map(MedicalDepartment::getName).filter(name->!name.startsWith("Инв")).toList()));
        return mav;
    }

    @RequestMapping(value = "/save/doctor")
    public String saveDoctor(Model model, com.skryabina.aa.medicine.model.DoctorDTO doctor) {
        System.out.println("DCT_DTO:  "+doctor);
        Doctor d = dtoToEntityConverter.convert(doctor);
        System.out.println("DCT:  "+d);
        doctorService.saveDoctor(d);
        System.out.println("CONTR_D: " + doctor+ "  RATING: "+doctor.getRating());
        Set<com.skryabina.aa.medicine.model.DoctorDTO> setOfDoctors = doctorService.getAllDoctors();
        supplementary.fillInModel(model, "setOfDoctors", setOfDoctors);
        return "/med/llm/administrator/medical_staff/set_of_doctors";
    }


    @RequestMapping(value = "/delete/doctor/{id}", method = RequestMethod.GET)
    public String deleteDoctor(Model model, com.skryabina.aa.medicine.model.DoctorDTO doctor,
                                @PathVariable("id") String id) {
        doctorService.deleteDoctor(doctor.getId());
        Set<com.skryabina.aa.medicine.model.DoctorDTO> setOfDoctors = doctorService.getAllDoctors();
        supplementary.fillInModel(model, "setOfDoctors", setOfDoctors);
        return "/med/llm/administrator/medical_staff/set_of_doctors";
    }
}
