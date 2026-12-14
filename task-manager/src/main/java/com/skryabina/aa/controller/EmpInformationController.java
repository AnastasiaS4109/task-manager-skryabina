package com.skryabina.aa.taskmanager
.controller;

import com.skryabina.aa.taskmanager
.controller.EmployeeController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import com.skryabina.aa.controller.Department;
import com.skryabina.aa.controller.EmpInformation;
import com.skryabina.aa.controller.Employee;
import com.skryabina.aa.controller.DepartmentService;
import com.skryabina.aa.controller.EmpInformationService;
import com.skryabina.aa.controller.EmployeeService;
import com.skryabina.aa.taskmanager
supplementary.ATTR;
import com.skryabina.aa.taskmanager
supplementary.SETS;
import com.skryabina.aa.taskmanager
supplementary.Supplementary;

import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

@Controller
public class EmpInformationController {
    @Autowired
    private EmpInformationService emplInformationService;
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private EmployeeController employeeController;
    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private Supplementary supplementary;


    @RequestMapping(value = "/empinformation/add", method = RequestMethod.POST)
    public String addEmployee(Employee employee, Model model) {
        supplementary.fillInModelWithEntityObject(model, employee);
        supplementary.fillInModelAndView("employee",employee);
        System.out.println(employee);
        EmpInformation empinformation = new EmpInformation(); // Инициализация бина
        supplementary.fillInModelWithEntityObject(model, empinformation);
        System.out.println("HERE");
        return "empinformation/add_empinformation";
    }

    @RequestMapping(value = "/empinformation/update", method = RequestMethod.POST)
    public String updateEmpinformation(EmpInformation empinformation, Model model) {

        System.out.println("CONTROLLER: " + empinformation);
        supplementary.fillInModelWithEntityObject(model, empinformation);
        supplementary.getModelAndView().getModelMap().addAttribute("empinformation", empinformation);
        return "empinformation/update_empinformation";
    }

    @RequestMapping(value = "/empinformation/updated/save", method = RequestMethod.POST)
    public String saveUpdatedEmpinformation(EmpInformation empinformation, Model model) {;
        System.out.println("NEW-EI" + empinformation);
        emplInformationService.saveEmpInformation(empinformation);
        TreeSet<Department> setOfDepartments = new TreeSet(Comparator.comparing(Department::getId));
        List<Department> listDepartments = departmentService.getDepartments();
        setOfDepartments.addAll(listDepartments);
        model.addAttribute(SETS.SET_OF_DEPARTMENTS.getValue(), setOfDepartments);
        supplementary.getModelAndView().getModelMap().addAttribute(SETS.SET_OF_DEPARTMENTS.getValue(), setOfDepartments);
        return "department/departments";
    }


    @RequestMapping(value = "/empinformation/delete", method = RequestMethod.POST)
    public String deleteEmpinformation(EmpInformation empinformation, Model model) {
        System.out.println("DELETE" + empinformation);
        EmpInformation empInformation = (EmpInformation) supplementary.getModelAndView().getModelMap().getAttribute(ATTR.EMPINFORMATION.getValue());
        System.out.println(empInformation);
        emplInformationService.deleteEmpInformation(empInformation.getId());
        System.out.println("HERE");
        TreeSet<Department> setOfDepartments = new TreeSet<Department>(Comparator.comparing(Department::getId));
        setOfDepartments.addAll(departmentService.getDepartments());
        model.addAttribute(SETS.SET_OF_DEPARTMENTS.getValue(), setOfDepartments);
        return "department/departments";
    }

    @RequestMapping(value = "/employee/save", method = RequestMethod.POST)
    public String saveEmployee(EmpInformation empInformation, Model model) {
        Employee employee = (Employee) supplementary.getModelAndView().getModelMap().getAttribute("employee");
        System.out.println("ОШИБКА0");
        supplementary.getModelAndView().getModelMap().addAttribute(ATTR.EMPINFORMATION.getValue(), empInformation);
        System.out.println("ОШИБКА1" + empInformation);
        employee.setEmpInformation(empInformation);
        int departmentId = ((Department) supplementary.getModelAndView().getModelMap().get("department")).getId();
        employee.setDepartmentId(departmentId);
        employeeService.saveEmployee(employee);
        System.out.println("ОШИБКА2");

        System.out.println("ОШИБКА3");
        departmentService.addEmployee(departmentId, employee);
        System.out.println("DEPART-INT");
        return employeeController.showEmployees(model, String.valueOf(departmentId));
    }

    @RequestMapping(value = "/empinformation/empinformation/{employeeId}", method = RequestMethod.GET)
    public ModelAndView openEmpInformation(Model model, @PathVariable(name = "employeeId") String employeeId) {
        System.out.println("employeeID: " + employeeId);
        ModelAndView mav = new ModelAndView("empinformation/empinformation.html");
        EmpInformation empInformation = emplInformationService.getEmpInformation(employeeService.getEmployee(Integer.parseInt(employeeId)).getEmpInformation().getId());
        System.out.println("EMP_INFM" + empInformation);
        mav.addObject("empinformation", empInformation);
        supplementary.fillInModelWithEntityObject(model, empInformation);
        supplementary.getModelAndView().getModelMap().addAttribute(ATTR.EMPINFORMATION.getValue(), empInformation);
        System.out.println("MODEL: " + model.getAttribute("empinformation"));
        return mav;
    }
}
