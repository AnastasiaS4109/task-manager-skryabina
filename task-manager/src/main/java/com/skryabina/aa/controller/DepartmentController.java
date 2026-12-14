package com.skryabina.aa.taskmanager
.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import com.skryabina.aa.entity.Department;
import com.skryabina.aa.controller.DepartmentService;
import com.skryabina.aa.taskmanager
supplementary.SETS;
import com.skryabina.aa.taskmanager
supplementary.Supplementary;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

@Controller
public class DepartmentController {
    @Autowired
    private Supplementary supplementary;
    @Autowired
    private DepartmentService departmentService;


    @RequestMapping(value = "/departments", method = RequestMethod.GET)
    public String showDepartments(Model model) {
        Set<Department> setOfDepartments = new TreeSet<>(Comparator.comparing(Department::getId));
        setOfDepartments.addAll(departmentService.getDepartments());
        supplementary.getModelAndView().getModelMap().addAttribute(SETS.SET_OF_DEPARTMENTS.getValue(), setOfDepartments);
        model.addAttribute(SETS.SET_OF_DEPARTMENTS.getValue(), setOfDepartments);
        return "department/departments";
    }


    @RequestMapping(value = "/department/add")
    public String addDepartment(Model model) {
        Department department = new Department();
        supplementary.fillInModelWithEntityObject(model, department);
        return "/department/add_department";
    }

    @RequestMapping(value = "/updated/department/save", method = RequestMethod.POST)
    public String saveUpdatedDepartment(Department department, Model model) {
        Department dep = (Department) supplementary.getModelAndView().getModelMap().get("department");
           department.setEmps(dep.getEmps());
        departmentService.saveDepartment(department);
        return showDepartments(model);
    }
    @RequestMapping(value = "/new/department/save", method = RequestMethod.POST)
    public String saveNewDepartment(Department department, Model model) {
        departmentService.saveDepartment(department);
        return showDepartments(model);
    }

    @RequestMapping(value = "/department/delete/{id}", method = RequestMethod.GET)
    public String deleteDepartment(Department department, Model model) {
        departmentService.deleteDepartment(department.getId());
        return showDepartments(model);
    }


    @RequestMapping(value = "/department/update/{id}", method = RequestMethod.GET)
    public ModelAndView updateDepartment(Model model, @PathVariable(name = "id") String id) {
        System.out.println("UPDATE_showUpdateDepPage");
        ModelAndView mav = new ModelAndView("/department/update_department");
        Department department = departmentService.getDepartment(Integer.parseInt(id));
        supplementary.fillInModelWithEntityObject(model, department);
        mav.addObject("department", department);
        supplementary.fillInModelAndView("department", department);
        return mav;
    }

}
