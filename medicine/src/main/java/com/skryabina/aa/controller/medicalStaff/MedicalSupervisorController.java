package com.skryabina.aa.medicine.controller.medicalStaff;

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
import com.skryabina.aa.medicine.entity.medicalStaff.MedicalSupervisor;
import com.skryabina.aa.task.model.DtoEntityConverter;
import com.skryabina.aa.task.model.MedicalSupervisorDTO;
import com.skryabina.aa.medicine.service.med.medicalStaff.HospitalService;
import com.skryabina.aa.medicine.service.medicalDepartmentService;
import com.skryabina.aa.medicine.service.medicalStaff.MedicalSupervisorService;
import com.skryabina.aa.medicine.supplementary.POSITION;
import com.skryabina.aa.medicine.supplementary.Supplementary;

import java.util.Set;
import java.util.TreeSet;

@Controller
@RequiredArgsConstructor
public class MedicalSupervisorController {

    private final Supplementary supplementary;
    @Autowired
    private final HospitalService hospitalService;
    @Autowired
    private final MedicalDepartmentService medicalDepartmentService;
    @Autowired
    private MedicalSupervisorService medicalSupervisorService;
    @Autowired
    private final DtoEntityConverter dtoToEntityConverter;

    @RequestMapping(value = "/add/medical/supervisor")
    public String addNewMedicalSupervisor(Model model) {
        MedicalSupervisorDTO medicalSupervisorDto = new MedicalSupervisorDTO();

        supplementary.fillInModel(model, "medicalSupervisorDto", medicalSupervisorDto);
        Set<Hospital> setOfHospitals = hospitalService.getAllHospitals();
        Set<MedicalDepartment> setOfMedicalDepartments = medicalDepartmentService.getAllMedicalDepartments();
        supplementary.fillInModel(model, "setOfHospitals", new TreeSet<>(setOfHospitals.stream().map(Hospital::getName).toList()));
        supplementary.fillInModel(model, "setOfMedicalDepartments", new TreeSet<>(setOfMedicalDepartments.stream().map(MedicalDepartment::getName).toList()));
        return "/med/llm/administrator/medical_staff/add_medical_supervisor";
    }

    @RequestMapping(value = "/list/medical/supervisors")
    public String listDoctors(Model model) {
        Set<MedicalSupervisorDTO> setOfMedicalSupervisors = medicalSupervisorService.getAllMedicalSupervisors();
        supplementary.fillInModel(model, "setOfMedicalSupervisors", setOfMedicalSupervisors);
        System.out.println("LIST_MS");
        System.out.println(setOfMedicalSupervisors);
        return "/med/llm/administrator/medical_staff/set_of_medical_supervisors";
    }


    @Transactional
    @RequestMapping(value = "/update/medical/supervisor/{id}", method = RequestMethod.GET)
    public ModelAndView updateMedicalSupervisor(Model model, @PathVariable(name = "id") String id) {
        ModelAndView mav = new ModelAndView("/med/llm/administrator/medical_staff/update_medical_supervisor");
       MedicalSupervisor medicalSupervisor= medicalSupervisorService.findMedicalSupervisorById(Integer.parseInt(id));
        MedicalSupervisorDTO medicalSupervisorDto=dtoToEntityConverter.convert(medicalSupervisor);
        System.out.println("RATING: "+medicalSupervisorDto.getRating() );
        System.out.println("POSITION: "+medicalSupervisorDto.getPosition() );
        mav.addObject("medicalSupervisorDto", medicalSupervisorDto);
        Set<Hospital> setOfHospitals = hospitalService.getAllHospitals();
        Set<MedicalDepartment> setOfMedicalDepartments = medicalDepartmentService.getAllMedicalDepartments();
        supplementary.fillInModel(model, "setOfHospitals", new TreeSet<>(setOfHospitals.stream().map(Hospital::getName).toList()));
        supplementary.fillInModel(model, "setOfMedicalDepartments", new TreeSet<>(setOfMedicalDepartments.stream().map(MedicalDepartment::getName).filter(name->!name.startsWith("Инв")).toList()));
        return mav;
    }

    @RequestMapping(value = "/save/medical/supervisor")
    public String saveMedicalSupervisor(Model model, MedicalSupervisorDTO medicalSupervisorDto) {
        medicalSupervisorDto.setPosition(POSITION.MEDICAL_SUPERVISOR.getValue());
        medicalSupervisorDto.setMedicalDepartmentName("Инвалиды и пенсионеры");
        System.out.println("DCT_DTO:  "+medicalSupervisorDto);
       MedicalSupervisor medicalSupervisor = dtoToEntityConverter.convert(medicalSupervisorDto);
        System.out.println("DCT:  "+medicalSupervisor);
        medicalSupervisorService.saveMedicalSupervisor(medicalSupervisor);
        System.out.println("CONTR_D: " + medicalSupervisorDto+ "  RATING: "+medicalSupervisorDto.getRating());
        Set<MedicalSupervisorDTO> setOfMedicalSupervisors = medicalSupervisorService.getAllMedicalSupervisors();
        supplementary.fillInModel(model, "setOfMedicalSupervisors", setOfMedicalSupervisors);
        return "/med/llm/administrator/medical_staff/set_of_medical_supervisors";
    }


    @RequestMapping(value = "/delete/medical/supervisor/{id}", method = RequestMethod.GET)
    public String deleteMedicalSupervisor(Model model, MedicalSupervisorDTO medicalSupervisorDto,
                                @PathVariable("id") String id) {
        medicalSupervisorService.deleteMedicalSupervisor(medicalSupervisorDto.getId());
        Set<MedicalSupervisorDTO> setOfMedicalSupervisors = medicalSupervisorService.getAllMedicalSupervisors();
        supplementary.fillInModel(model, "setOfMedicalSupervisors", setOfMedicalSupervisors);
        return "/med/llm/administrator/medical_staff/set_of_medical_supervisors";
    }





}
