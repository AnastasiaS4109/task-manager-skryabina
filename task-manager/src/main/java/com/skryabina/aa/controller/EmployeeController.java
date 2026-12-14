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
import com.skryabina.aa.entity.EmpInformation;
import com.skryabina.aa.entity.Employee;
import com.skryabina.aa.entity.Task;
import com.skryabina.aa.controller.DepartmentService;
import com.skryabina.aa.controller.EmployeeService;
import com.skryabina.aa.controller.TaskService;
import com.skryabina.aa.taskmanager
supplementary.ATTR;
import com.skryabina.aa.taskmanager
supplementary.SETS;
import com.skryabina.aa.taskmanager
supplementary.Supplementary;

import java.util.*;

@Controller
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private TaskService taskService;
    @Autowired
    private DepartmentService departmentService;
    @Autowired
    private Supplementary supplementary;


    @RequestMapping(value = "/department/{id}/employees", method = RequestMethod.GET)
    public String showEmployees(Model model, @PathVariable(name = "id") String id) {
        int dep_id = Integer.parseInt(id);
        Department department = departmentService.getDepartment(dep_id);
        model.addAttribute(ATTR.DEPARTMENT_NAME.getValue(), department.getName());
        model.addAttribute(ATTR.DEPARTMENT_ID.getValue(), id);
        supplementary.getModelAndView().getModelMap().addAttribute(ATTR.DEPARTMENT_NAME.getValue(), department.getName());
        supplementary.getModelAndView().getModelMap().addAttribute(ATTR.DEPARTMENT_ID.getValue(), id);
        model.addAttribute(ATTR.DEPARTMENT.getValue(), department);
        System.out.println("DEP_NAME: " + department.getName());
        supplementary.getModelAndView().getModelMap().addAttribute(ATTR.DEPARTMENT.getValue(), department);
        Set<Employee> setOfEmployeesOfDepartment = new TreeSet<>(Comparator.comparing(Employee::getId));
        setOfEmployeesOfDepartment.addAll(employeeService.getEmployees(dep_id));
        System.out.println("SET_EMP: " + setOfEmployeesOfDepartment);
        System.out.println("ЦИКЛ");
        model.addAttribute(SETS.SET_OF_EMPLOYEES_OF_DEPARTMENT.getValue(), setOfEmployeesOfDepartment);
        return "department/employees";
    }

     @RequestMapping(value = "/employee/update", method = RequestMethod.POST)
    public String updateEmployee(Employee employee, Model model) {
        System.out.println("NEW-E employee");
        employeeService.updateEmployee(employee.getId(), employee.getName(), employee.getMiddleName(), employee.getSurname(), employee.getPosition(), employee.getDepartment());
        TreeSet<Department> setOfDepartments = new TreeSet<>(Comparator.comparing(Department::getId));
        setOfDepartments.addAll(departmentService.getDepartments());
        model.addAttribute(SETS.SET_OF_DEPARTMENTS.getValue(), setOfDepartments);
        return "department/departments";
    }

    @RequestMapping(value = "/employee/add", method = RequestMethod.POST)
    public String addEmployee(Model model,Employee employee) {
        supplementary.fillInModelWithEntityObject(model, employee);
        return "employee/add_employee";
    }

    @RequestMapping(value = "/employee/add/empinformation", method = RequestMethod.POST)
    public String addEmpinformation(Model model,Employee employee) {
        EmpInformation empInformation = new EmpInformation();
        supplementary.fillInModelWithEntityObject(model, empInformation);
        return "empinformation/add_empinformation";
    }

    @RequestMapping(value = "/employee/add/new/task", method = RequestMethod.POST)
    public String addNewTask(Model model) {

        List<Task> listOfTasksOfEmployee = taskService.getAllTasks();
        Set<Task> setOfTasksOfEmployee = new HashSet<>(listOfTasksOfEmployee);
        model.addAttribute(SETS.SET_OF_TASKS_OF_EMPLOYEE.getValue(), setOfTasksOfEmployee);
        return "employee/tasks";
    }

    @RequestMapping(value = "/employee/info", method = RequestMethod.GET)
    public String openEmpInfo() {
        return "employee/empinfo";
    }


    @RequestMapping(value = "/employee/{employeeId}/change/department", method = RequestMethod.GET)
    public String changeDepartment(Model model, @PathVariable(name = "employeeId") int employeeId) {
        System.out.println("ModelAndView");
        TreeSet<Department> setOfDepartments = new TreeSet<>(Comparator.comparing(Department::getId));
        setOfDepartments.addAll(departmentService.getDepartments());
        model.addAttribute(SETS.SET_OF_DEPARTMENTS.getValue(), setOfDepartments);
        Employee employee = employeeService.getEmployee(employeeId);
        supplementary.getModelAndView().getModelMap().addAttribute("employee", employee);
        return "employee/change_department";
    }

    @RequestMapping(value = "/employee/{employeeId}/update", method = RequestMethod.GET)
    public ModelAndView openEmployeeInformation(Model model, @PathVariable(name = "employeeId") String employeeId) {
        System.out.println("employeeID: " + employeeId);
        ModelAndView mav = new ModelAndView("employee/update_employee");
        Employee employee = employeeService.getEmployee(Integer.parseInt(employeeId));
        mav.addObject(employee);
        return mav;
    }

    @RequestMapping(value = "/employee/change/department/{departmentId}", method = RequestMethod.GET)
    public String changeDepartmentDb(Model model, @PathVariable(name = "departmentId") String departmentId) {
        Employee employee = (Employee) supplementary.getModelAndView().getModelMap().getAttribute("employee");
        int department_id = employee.getDepartmentId();
        Department department_old = departmentService.getDepartment(department_id);
        Department department_new = departmentService.getDepartment(Integer.parseInt(departmentId));
        Set<Employee> setOfEmployees_old = department_old.getEmps();
        setOfEmployees_old.remove(employee);
        department_old.setEmps(setOfEmployees_old);
        departmentService.saveDepartment(department_old);
        Set<Employee> setOfEmployees_new = department_new.getEmps();
        setOfEmployees_new.add(employee);
        department_new.setEmps(setOfEmployees_new);
        departmentService.saveDepartment(department_new);
        TreeSet<Department> setOfDepartments = new TreeSet<>(Comparator.comparing(Department::getId));
        setOfDepartments.addAll(departmentService.getDepartments());
        model.addAttribute(SETS.SET_OF_DEPARTMENTS.getValue(), setOfDepartments);
        return "department/departments";
    }


    @RequestMapping(value = "/employee/{id}/tasks", method = RequestMethod.GET)
    public String showTasks(Model model, @PathVariable(name = "id") String id) {
        Employee empl = employeeService.getEmployee(Integer.valueOf(id));
        System.out.println("EMPLOYEE");
        System.out.println(empl);
        supplementary.getModelAndView().getModelMap().addAttribute(ATTR.EMPLOYEE.getValue(), empl);
        Set<Task> setOfTasksOfEmployee = empl.getTaskSet();
        System.out.println("LIST_T" + setOfTasksOfEmployee);
        model.addAttribute(SETS.SET_OF_TASKS_OF_EMPLOYEE.getValue(), setOfTasksOfEmployee);
        return "employee/employee_tasks";
    }



    @RequestMapping(value = "/employee/save/new/task/{uuid}", method = RequestMethod.GET)
    public String addTaskToTaskListOfEmployee(Model model, Task task, @PathVariable(name = "uuid") UUID uuid) {
        System.out.println("ADD-TASK" + task);
        Employee employee = employeeService.getEmployee(((Employee) supplementary.getModelAndView().getModelMap().getAttribute("employee")).getId());
        task = taskService.getTask(uuid);
        System.out.println("TASK12" + task);
        Set<Task> tasks = employee.getTaskSet();
        tasks.add(task);
        employee.setTaskSet(tasks);
        System.out.println("EMPLOYEE12" + employee);
        employeeService.saveEmployee(employee);
        supplementary.getModelAndView().getModelMap().addAttribute(ATTR.EMPLOYEE.getValue(), employee);
      model.addAttribute( SETS.SET_OF_TASKS_OF_EMPLOYEE.getValue(), tasks);
        return "employee/employee_tasks";
    }

    @RequestMapping(value = "/employee/{uuid}/remove/task/from/tasklist", method = RequestMethod.GET)
    public String removeTaskFromTaskListOfEmployee(Model model, Task task, @PathVariable(name = "uuid") UUID uuid) {
        System.out.println("ADD-TASK" + task);
        Employee employee = employeeService.getEmployee(((Employee) supplementary.getModelAndView().getModelMap().getAttribute("employee")).getId());
        task = taskService.getTask(uuid);
        System.out.println("TASK12" + task);
        Set<Task> tasks = employee.getTaskSet();
        System.out.println("TRUE-OR-FALSE" + tasks.remove(task));
        employee.setTaskSet(tasks);
        System.out.println("EMPLOYEE12" + employee);
        employeeService.saveEmployee(employee);
        supplementary.getModelAndView().getModelMap().addAttribute(ATTR.EMPLOYEE.getValue(), employee);
        model.addAttribute(SETS.SET_OF_TASKS_OF_EMPLOYEE.getValue(), tasks);
        return "employee/employee_tasks";
    }

    @RequestMapping(value = "/employee/{employeeId}/delete", method = RequestMethod.GET)
    public String deleteEmployee(Model model, @PathVariable(name = "employeeId") int employeeId, String department_name) {
        System.out.println("DELETE");
        System.out.println(department_name);
        employeeService.deleteEmployee(employeeId);
        String departmentName = (String) supplementary.getModelAndView().getModelMap().getAttribute(ATTR.DEPARTMENT_NAME.getValue());
        String departmentId = (String) supplementary.getModelAndView().getModelMap().getAttribute(ATTR.DEPARTMENT_ID.getValue());
        Department department = departmentService.getDepartment(Integer.valueOf(departmentId));
        Set<Employee> employeesOfDepartment = employeeService.getEmployees(Integer.parseInt(departmentId));
        model.addAttribute(SETS.SET_OF_EMPLOYEES_OF_DEPARTMENT.getValue(), employeesOfDepartment);
        model.addAttribute(ATTR.DEPARTMENT_NAME.getValue(), departmentName);
        supplementary.fillInModelWithEntityObject(model, department);
        return "department/employees";


    }
}

