package skryabina.aa.task.controller.medicine;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import skryabina.aa.task.service.TaskService;
import skryabina.aa.task.supplementary.Supplementary;

@Controller
public class MedStartController {
    @Autowired
    private Supplementary supplementary;
//    @Autowired
//    private LlmObjectService llmService;

    @Autowired
    private TaskService taskService;

    @RequestMapping(value = "/start/med", method = RequestMethod.GET)
    public String openstart_dialog() {
        return "/med/llm/start/start_dialog";
    }

    @RequestMapping(value = "/choose/role", method = RequestMethod.POST)
    public String chooseRole() {
        return "/med/llm/start/choose_role";
    }

    @RequestMapping(value = "/login/administrator", method = RequestMethod.GET)
    public String loginAdministrator(Model model) {
        return "/med/llm/administrator/login_administrator";
    }

    @RequestMapping(value = "/login/register/normal/patient", method = RequestMethod.GET)
    public String loginNormalPatient(Model model) {
        return "/med/llm/patient/login_or_register_normal_patient";
    }



    @RequestMapping(value = "/verify/administrator", method = RequestMethod.GET)
    public String verifyAdministrator(@RequestParam("login") String login, @RequestParam("password") String password) {
        if (login.equals("admin") && password.equals("admin"))
            return "/med/llm/administrator/administrator_functions";
        else {
            return "/med/llm/administrator/login_administrator";
        }
    }
    @RequestMapping(value = "/administrator/functions", method = RequestMethod.GET)
    public String administratorFunctions() {
            return "/med/llm/administrator/administrator_functions";

    }

}





