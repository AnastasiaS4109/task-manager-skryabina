package com.skryabina.aa.medicine.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import com.skryabina.aa.medicine.entity.MedicalDepartment;
import com.skryabina.aa.medicine.service.medicalDepartmentService;
import com.skryabina.aa.medicine.supplementary.Supplementary;

import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class MedicalDepartmentController {

    private final Supplementary supplementary;

    private final MedicalDepartmentService medicalDepartmentService;


    @RequestMapping(value = "/add/medical/department")
    public String addNewMedicalDepartment(Model model) {
        MedicalDepartment medicalDepartment = new MedicalDepartment();
        supplementary.fillInModel(model, "medicalDepartment", medicalDepartment);
        return "/med/llm/administrator/medical_department/add_medical_department";
    }

    @RequestMapping(value = "/save/new/medical/department")
    public String saveNewMedicalDepartment(Model model, MedicalDepartment medicalDepartment) {
        medicalDepartmentService.save(medicalDepartment);
        Set<MedicalDepartment> setOfMedicalDepartments = medicalDepartmentService.getAllMedicalDepartments();
        supplementary.fillInModel(model, "setOfMedicalDepartments", setOfMedicalDepartments);
        System.out.println("SET-OF_MD");
        System.out.println(setOfMedicalDepartments);
        return "/med/llm/administrator/medical_department/set_of_medical_departments";
    }

    @RequestMapping(value = "/list/medical/departments")
    public String listMedicalDepartments(Model model) {
        Set<MedicalDepartment> setOfMedicalDepartments = medicalDepartmentService.getAllMedicalDepartments();
        supplementary.fillInModel(model, "setOfMedicalDepartments", setOfMedicalDepartments);
        System.out.println("LIST_MD");
        System.out.println(setOfMedicalDepartments);
        return "/med/llm/administrator/medical_department/set_of_medical_departments";
    }

    @RequestMapping(value = "/delete/medical/department/{id}", method = RequestMethod.GET)
    public String deleteMedicalDepartment(Model model, @PathVariable(name = "id") String id) {
        medicalDepartmentService.deleteMedicalDepartment(Integer.valueOf(id));
        Set<MedicalDepartment> setOfMedicalDepartments = medicalDepartmentService.getAllMedicalDepartments();
        supplementary.fillInModel(model, "setOfMedicalDepartments", setOfMedicalDepartments);
        return "/med/llm/administrator/medical_department/set_of_medical_departments";
    }

    @RequestMapping(value = "/save/updated/medical/department")
    public String saveUpdatedMedicalDepartment(Model model, MedicalDepartment medicalDepartment) {
        medicalDepartmentService.save(medicalDepartment);
        Set<MedicalDepartment> setOfMedicalDepartments = medicalDepartmentService.getAllMedicalDepartments();
        supplementary.fillInModel(model, "setOfMedicalDepartments", setOfMedicalDepartments);
        return "/med/llm/administrator/medical_department/set_of_medical_departments";
    }

    @Transactional
    @RequestMapping(value = "/update/medical/department/{id}", method = RequestMethod.GET)
    public ModelAndView updateMedicalDepartment(Model model, @PathVariable(name = "id") String id) {
        ModelAndView mav = new ModelAndView("/med/llm/administrator/medical_department/update_medical_department");
        Set<MedicalDepartment> setOfMedicalDepartments = medicalDepartmentService.getAllMedicalDepartments();
        MedicalDepartment medicalDepartment = medicalDepartmentService.getMedicalDepartmentById(Integer.parseInt(id));
        mav.addObject("medicalDepartment", medicalDepartment);
        supplementary.fillInModel(model, "namesOfMedicalDepartments", setOfMedicalDepartments.stream().map(md->md.getName()+ " "+md.getService()).collect(Collectors.toSet()));
        return mav;
    }


}
