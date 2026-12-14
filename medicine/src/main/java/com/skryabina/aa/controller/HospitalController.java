package skryabina.aa.task.controller.medicine;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import skryabina.aa.task.entity.medicine.Hospital;
import skryabina.aa.task.service.med.HospitalService;
import skryabina.aa.task.supplementary.Supplementary;

import java.util.Set;

@Controller
@RequiredArgsConstructor
public class HospitalController {
    @Autowired
    private HospitalService hospitalService;
    private final Supplementary supplementary;


    @RequestMapping(value = "/add/hospital")
    public String addNewHospital(Model model) {
        Hospital hospital = new Hospital();
        supplementary.fillInModel(model, "hospital", hospital);
        return "/med/llm/administrator/hospital/add_hospital";
    }

    @RequestMapping(value = "/save/new/hospital")
    public String saveNewHospital(Hospital hospital) {
        hospital.setRating(0);
        hospitalService.save(hospital);
        return "/med/llm/administrator/hospital/saved_hospital_message";
    }

    @RequestMapping(value = "/save/updated/hospital")
    public String saveUpdatedHospital(Model model, Hospital hospital) {
        hospitalService.save(hospital);
        Set<Hospital> setOfHospitals = hospitalService.getAllHospitals();
        supplementary.fillInModel(model, "setOfHospitals", setOfHospitals);

        return "/med/llm/administrator/hospital/set_of_hospitals";
    }

    @Transactional
    @RequestMapping(value = "/update/hospital/{id}", method = RequestMethod.GET)
    public ModelAndView updateHospital(Model model, @PathVariable(name = "id") String id) {
        ModelAndView mav = new ModelAndView("/med/llm/administrator/hospital/update_hospital");
       Hospital hospital = hospitalService.getHospital(Integer.valueOf(id));
        mav.addObject("hospital", hospital);
        return mav;
    }

    @RequestMapping(value = "/delete/hospital/{id}", method = RequestMethod.GET)
    public String deleteHospital(Model model, @PathVariable(name = "id") String id) {
        hospitalService.deleteHospital(Integer.valueOf(id));
        Set<Hospital> setOfHospitals = hospitalService.getAllHospitals();
        supplementary.fillInModel(model, "setOfHospitals", setOfHospitals);
        return "/med/llm/administrator/hospital/set_of_hospitals";
    }

    @RequestMapping(value = "/list/hospitals")
    public String listHospitals(Model model) {
        Set<Hospital> setOfHospitals = hospitalService.getAllHospitals();
        supplementary.fillInModel(model, "setOfHospitals", setOfHospitals);
        return "/med/llm/administrator/hospital/set_of_hospitals";
    }
}



