package com.skryabina.aa.taskmanager
.controller;

import jakarta.validation.Valid;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import com.skryabina.aa.controller.Employee;
import com.skryabina.aa.controller.Task;
import com.skryabina.aa.taskmanager
exception_handling.DuplicateNameException;
import com.skryabina.aa.controller.EmployeeService;
import com.skryabina.aa.controller.TaskService;
import com.skryabina.aa.taskmanager
supplementary.Supplementary;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.*;


@Controller
public class TaskController {
    @Autowired
    private TaskService taskService;
    @Autowired
    private Supplementary supplementary;
    @Autowired
    private EmployeeService employeeService;



    public TaskService getTaskService() {
        return taskService;
    }


    @RequestMapping(value = "/start", method = RequestMethod.GET)
    public String openStartPage() {
        return "start";
    }


    @RequestMapping(value = "/tasks", method = RequestMethod.GET)
    public String showAllTasks(Model model) {
        System.out.println("MISTAKE");
        List<Task> listOfTasks = taskService.getAllTasks();
        Set<Task> setOfTasks= new HashSet<>();
        setOfTasks.addAll(listOfTasks);
        System.out.println("LIST: "+listOfTasks);
        System.out.println("SET: "+setOfTasks);
        supplementary.fillInModelWithTasks(model, "setOfTasks", setOfTasks);
        supplementary.fillInCollections(model);
        return "all_tasks";
    }

    @RequestMapping(value = "/tasks/filter", method = RequestMethod.GET)
    public String showAllTasksWithParameters(Model model, @RequestParam("nameInput") String nameInput, @RequestParam("descriptionInput") String descriptionInput, @RequestParam("priority") String prioritySel, @RequestParam("status") String statusSel) {
        Set<Task> setOfTasks= new HashSet<>();
        List<String> names;
        List<String> descriptions;
        List<String> priorities = Task.getPrioritiesForDao();
        List<String> states = Task.getStatesForDao();
        if (!nameInput.equals("") || !descriptionInput.equals("") || !prioritySel.equals("") || !statusSel.equals("")) {
            names = supplementary.getNamesOfExistingTasks(taskService);
            descriptions = supplementary.getDescriptionsOfExistingTasks(taskService);
            setOfTasks.addAll(taskService.findAllTasksByNameDescPriorityStatus(nameInput, descriptionInput, prioritySel, statusSel, names, descriptions, priorities, states));
        } else {
            List<Task> tasks = taskService.getAllTasks();
            setOfTasks.addAll(tasks);

        }
        supplementary.fillInModelWithTasks(model,"setOfTasks", setOfTasks);
        return "all_tasks";
    }


    @RequestMapping(value = "/open/priority")
    public String openPriority() {
        return "new_task/priority_llm";
    }


    @RequestMapping(value = "/open/priority/answer", method = RequestMethod.GET)
    public String openPriorityAnswer() {
        return "new_task/priority_answer";
    }

    @RequestMapping(value = "/tasks/new")
    public String fillNewTaskPage(Model model) {
        Task task = new Task();
        supplementary.fillInModelWithEntityObject(model, task);
        supplementary.fillInCollections(model);
        model.addAttribute("names", supplementary.getNamesOfExistingTasks(taskService));
        return "new_task/new_task";
    }


    @RequestMapping(value = "/tasks/new/define/priority")
    public String fillNewTaskPageDefinePriority(Model model) {
        System.out.println("FILL_NEW_TASK");
        Task task = new Task();
        supplementary.fillInModelWithEntityObject(model, task);
        supplementary.fillInCollections(model);
        model.addAttribute("names", supplementary.getNamesOfExistingTasks(taskService));
        return "new_task/new_task_with_priority";
    }


    @RequestMapping(value = "/tasks/save", method = RequestMethod.POST)
    public String saveTask(Task task, Model model) {
        System.out.println("TASKS_SAVE_NAME: " + task.getName() + "  " + task);
        if (task.getName() == null)
            task = (Task) supplementary.getModelAndView().getModelMap().get("new_task");
        System.out.println("TASK_NEW " + task);
        System.out.println("TASK_PRIORITY " + task.getPriority());
        if (!task.getCategory().equals(Task.CATEGORIES.SPRING_BOOT.toString()))
            task.setCode("*");
        taskService.saveTask(task);
        System.out.println("SAVED");
        return showAllTasks(model);
    }


    @RequestMapping(value = "/set/category")
    public String setCategory(Model model) {
        System.out.println("SETCAT");
        Task new_task = (Task) supplementary.getModelAndView().getModelMap().get("new_task");
        Task.CATEGORIES category = Task.CATEGORIES.NOT_CHOSEN;
        System.out.println("SET_CATEGORY" + new_task + "____" + new_task.getName() + "   " + new_task.getDescription() + "   " + new_task.getPriority());
        String name = new_task.getName();
        String description = new_task.getDescription();
        System.out.println("NAME3_____" + name + "____DESCRIPTION3" + description);
        category = supplementary.setCategory(name, description, category);
        new_task.setCategory(category.toString());
        System.out.println("CATEGORY: " + category + " " + category.equals(Task.CATEGORIES.SPRING_BOOT));
        if (category.equals(Task.CATEGORIES.SPRING_BOOT)) {
            supplementary.fillInModelWithEntityObject(model, new_task);
            return "new_task/new_task_split_task_llm";
        } else {
            System.out.println("SOUT___set/category   " + category.name());
            new_task.setCategory(category.name());
            supplementary.fillInModelWithEntityObject(model, new_task);
            model.addAttribute("states", Task.getStatesForDao());
            return "new_task/new_task_with_category";
        }
    }

    @RequestMapping(value = "/split/task")
    public String splitTask(Model model) {
        Task task = (Task) supplementary.getModelAndView().getModelMap().getAttribute("new_task");
        Date date = task.getDate();
        Date term = task.getTerm();
        LocalDate dateLocal = date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
        LocalDate termLocal = term.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        int days = (int) ChronoUnit.DAYS.between(dateLocal, termLocal);
        int interval = days / 5;
        System.out.println("INTERVAL: " + interval);
        Date endDate1 = Date.from(date.toInstant().atZone(ZoneId.systemDefault()).plusDays(interval).toInstant());
        Date endDate2 = Date.from(endDate1.toInstant().atZone(ZoneId.systemDefault()).plusDays(interval).toInstant());
        Date endDate3 = Date.from(endDate2.toInstant().atZone(ZoneId.systemDefault()).plusDays(interval).toInstant());
        Date endDate4 = Date.from(endDate3.toInstant().atZone(ZoneId.systemDefault()).plusDays(interval).toInstant());
        Date endDate5 = Date.from(endDate4.toInstant().atZone(ZoneId.systemDefault()).plusDays(interval).toInstant());
        String status = task.getStatus();
        String priority = task.getPriority();
        String category = task.getCategory();
        System.out.println("SEND: " + category);
        String randomNumeric = RandomStringUtils.randomNumeric(5);
        task.setCode(randomNumeric);

        Task task1 = new Task(null, randomNumeric + ".1 ", " UML Проектирование.Создание БД", status, priority, date, endDate1, "Проектирование UML.Создание БД PostgreSql: сущности, аттрибуты,таблицы, взаимосвязи", category);
        Task task2 = new Task(null, randomNumeric + ".2 ", " Создание бизнес-слоев", status, priority, endDate1, endDate2, "Создание бизнес-слоев: Entity, Dao, Service, Controller и использованием REST API, Jpa Repositories, Hibernate. Интеграция БД", category);
        Task task3 = new Task(null, randomNumeric + ".3 ", "Тестирование", status, priority, endDate2, endDate3, "Тестирование основного функционала", category);
        Task task4 = new Task(null, randomNumeric + ".4 ", " Spring AOP и логирование ", status, priority, endDate3, endDate4, "Интергация Spring AOP и логирование", category);
        Task task5 = new Task(null, randomNumeric + ".5 ", " Spring Security", status, priority, endDate4, endDate5, "Добавление и тестирование Spring Security", category);

        ArrayList<Task> tasks = new ArrayList<>(List.of(task, task1, task2, task3, task4, task5));
        for (Task taskToSave : tasks) {
            taskService.saveTask(taskToSave);
        }
        return showAllTasks(model);
    }

    @RequestMapping(value = "/set/priority")
    public String setPriority(@Valid Task task, BindingResult result, Model model) {
        if (result.hasErrors()) {
            result.getAllErrors().forEach(e -> System.out.println(e));
            supplementary.fillInCollections(model);
            return "new_task/new_task_with_priority";
        }
        System.out.println("SET_PRIORITY");
        String priority = "";
        LocalDate now = LocalDate.now();
        Date term = task.getTerm();
        LocalDate dateLocal = term.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
        int days = (int) ChronoUnit.DAYS.between(now, dateLocal);
        System.out.println("DAYS: " + days);
        String description = task.getDescription();
        if (days < 7 || (description.contains("Hibernate") && description.contains("REST") && description.contains("Spring")))
            priority = "Высокий";
        else if (days >= 7 && days < 15) priority = "Средний";
        else priority = "Низкий";
        task.setPriority(priority);
        model.addAttribute("task", task);
        model.addAttribute("states", Task.getStatesForDao());
        return checkErrors(task, result, model);
    }

    @RequestMapping(value = "/info/tasks/llm")
    public String setTasksInfoInModel(Model model) {
        List<Task> fulfilledTasks = taskService.findFulfilledTasksByStatus();
        List<Task> urgentTasks = taskService.findUrgentTasksByDate();
        List<Task> overdueTasks = taskService.findOverdueTasksByDate();
        model.addAttribute("fulfilledTasksSize", fulfilledTasks.size());
        model.addAttribute("urgentTasksSize", urgentTasks.size());
        model.addAttribute("overdueTasksSize", overdueTasks.size());
        return "llm/general_info/info_tasks_llm";
    }

    @RequestMapping(value = "/info/fulfilled/tasks/llm", method = RequestMethod.POST)
    public String setFulfilledTasksInfoInModel(Model model) {
        System.out.println("IN FUNCTION");
        List<Task> fulfilledTasks = taskService.findFulfilledTasksByStatus();
        model.addAttribute("fulfilledTasksSize", fulfilledTasks.size());
        model.addAttribute("fulfilledTasks", fulfilledTasks);
        System.out.println(model.getAttribute("fulfilledTasks"));
        return "llm/general_info/info_tasks_fulfilled_llm";
    }


    @RequestMapping(value = "/info/urgent/tasks/llm", method = RequestMethod.POST)
    public String setUrgentTasksInfoInModel(Model model) {
        System.out.println("IN FUNCTION-1");
        model.addAttribute("urgentTasks", taskService.findUrgentTasksByDate());
        List<Task> urgentTasks = taskService.findUrgentTasksByDate();
        model.addAttribute("urgentTasksSize", urgentTasks.size());
        System.out.println(model.getAttribute("urgentTasks"));
        return "llm/general_info/info_tasks_urgent_llm";
    }

    @RequestMapping(value = "/info/overdue/tasks/llm", method = RequestMethod.POST)
    public String setOverdueTasksInfoInModel(Model model) {
        System.out.println("IN FUNCTION-2");
        model.addAttribute("overdueTasks", taskService.findOverdueTasksByDate());
        List<Task> overdueTasks = taskService.findOverdueTasksByDate();
        model.addAttribute("overdueTasksSize", overdueTasks.size());
        return "llm/general_info/info_tasks_overdue_llm";
    }


    @RequestMapping(value = "/check/exception")
    public String checkErrors(@Valid Task task, BindingResult result, Model model) {
        List<String> names = supplementary.getNamesOfExistingTasks(taskService);
        supplementary.fillInCollections(model);
        String name = task.getName();
        System.out.println("NAME: " + " " + task.getName() + "PRIORITY: " + task.getPriority());
        String message = "Имя уже существует в базе";
        if (name != null) {
            for (String nameOfTheTask : names) {
                if (name.equals(nameOfTheTask)) {
                    throw new DuplicateNameException(message);
                }
            }
        }
        if (result.hasErrors()) {
            result.getAllErrors().forEach(e -> System.out.println(e));
            return "new_task/new_task";
        }
        supplementary.fillInModelAndView("name_new_task", name);
        supplementary.fillInModelAndView("description_new_task", task.getDescription());
        supplementary.fillInModelAndView("new_task", task);

        System.out.println("PRIORITY_IN_CHECK: " + task.getPriority());
        return "new_task/category_llm";
    }

    @RequestMapping(value = "/check/exception/updated")
    public String checkErrorsUpdated(@Valid Task task, BindingResult result, Model model) {
        List<String> names = supplementary.getNamesOfExistingTasks(taskService);
        supplementary.fillInCollections(model);

        String name = task.getName();
        System.out.println("NAME: " + " " + task.getName() + "PRIORITY: " + task.getPriority());

        if (result.hasErrors()) {
            result.getAllErrors().forEach(e -> System.out.println(e));
            return "update_task/update_task";
        }

        System.out.println("PRIORITY_IN_CHECK: " + task.getPriority());

        supplementary.saveUpdatedTask(task, model, result, taskService, this);
        return showAllTasks(model);
    }


    @Transactional
    @RequestMapping(value = "/tasks/update/{uuid}", method = RequestMethod.GET)
    public ModelAndView showUpdateTaskPage(Model model, @PathVariable(name = "uuid") UUID uuid) {
        System.out.println("UPDATE_showUpdateTaskPage");
        ModelAndView mav = new ModelAndView("update_task/update_task");
        Task task;
        task = taskService.getTask(uuid);
        supplementary.fillInCollections(model);
        mav.addObject("task", task);
        return mav;
    }


    @RequestMapping(value = "/task/{uuid}/employees", method = RequestMethod.GET)
    public String employeesOfTask(Model model, @PathVariable(name = "uuid") UUID uuid) {
        Task task = taskService.getTask(uuid);
        Set<Employee> employeesOfTask = task.getEmpSet();
        System.out.println("LIST_E" + employeesOfTask);
        supplementary.getModelAndView().getModelMap().addAttribute("task", task);
        supplementary.fillInModelWithEmployees(model, "setOfEmployeesOfTask", employeesOfTask);
        return "task/task_employees";
    }

    @Transactional
    @RequestMapping(value = "/task/add/new/employee", method = RequestMethod.POST)
    public String addEmployeeOfTask(Model model) {
        Set<Employee> setOfEmployees = new TreeSet<>(Comparator.comparing(Employee::getId));
        setOfEmployees.addAll(employeeService.getAllEmployees());
        supplementary.fillInModelWithEmployees(model, "setOfEmployees", setOfEmployees);
        return "task/employees";
    }

    @RequestMapping(value = "/task/save/new/employee/{id}", method = RequestMethod.GET)
    public String addEmployeeToEmployeeListOfTask(Model model, Employee employee, @PathVariable(name = "id") String id) {
        System.out.println("ADD-TASK" + employee);
        Employee emp = employeeService.getEmployee(Integer.parseInt(id));
        System.out.println("EMP:__" + emp);
        Task task = ((Task) supplementary.getModelAndView().getModelMap().getAttribute("task"));
        System.out.println("THIS-TASK__" + task);
        Set<Employee> setOfEmployeesOfTask = task.getEmpSet();
        System.out.println("SET_PRINT0: "+setOfEmployeesOfTask);
        System.out.println("1111");
        if (setOfEmployeesOfTask.stream().noneMatch(e -> e.getId() == emp.getId())) setOfEmployeesOfTask.add(emp);
        System.out.println("22222");
        System.out.println("SET_PRINT1: "+setOfEmployeesOfTask);
        task.setEmpSet(setOfEmployeesOfTask);
        taskService.saveTask(task);
        System.out.println("33333_"+task);
        supplementary.fillInModelWithEntityObject(model,task);
        System.out.println("33333_"+task);
        supplementary.fillInModelWithEntityObject(model,task);
        supplementary.fillInModelWithEmployees(model, "setOfEmployeesOfTask", setOfEmployeesOfTask);
        return "task/task_employees";
    }
    // /task/'+${employee.id}+'/remove/employee/from/employeelist

    @RequestMapping(value = "/task/{id}/remove/employee/from/employeelist", method = RequestMethod.GET)
    public String removeEmployeeFromEmployeeListOfTask(Model model, Employee employee, @PathVariable(name = "id") String id) {
        System.out.println("REMOVE-TASK" + employee);
        Employee emp = employeeService.getEmployee(Integer.parseInt(id));
        System.out.println("EMP:__" + emp);
        Task task = ((Task) supplementary.getModelAndView().getModelMap().getAttribute("task"));
        System.out.println("THIS-TASK__" + task);
        Set<Employee> employeesOfTask = task.getEmpSet();
        System.out.println("TRUE-OR-FALSE_E" + employeesOfTask.removeIf(e -> e.getId() == emp.getId()));
        System.out.println(employeesOfTask);
        task.setEmpSet(employeesOfTask);
        taskService.saveTask(task);
        supplementary.getModelAndView().addObject("task", task);
        supplementary.fillInModelWithEmployees(model, "setOfEmployeesOfTask", employeesOfTask);
        return "task/task_employees";
    }

    @Transactional
    @RequestMapping(value = "/task/discuss/{uuid}")
    public String discussTask(Model model, @PathVariable(name = "uuid") UUID uuid) {
        Task task = taskService.getTask(uuid);
        System.out.println(task.getCategory());
        String openPage = "";
        if (task.getCategory().equals("SPRING_BOOT"))
            openPage = "llm/discussing/sb_llm";
        else if (task.getCategory().equals("POSTGRE_SQL"))
            openPage = "llm/discussing/pgsql_llm";
        else if (task.getCategory().equals("MVC"))
            openPage = "llm/discussing/mvc_llm";
        else if (task.getCategory().equals("HIBERNATE"))
            openPage = "llm/discussing/hibernate_llm";
        else if (task.getCategory().isEmpty())
            openPage = "llm/discussing/empty_category_llm";
        ;
        return openPage;
    }


    @PostMapping("/task/discuss/hibernate/rest/send/to/db")
    public @ResponseBody String discussHibernateRestSendToDb(@RequestBody Map<String, String> request) {
        String message = request.get("message");
        System.out.println(message);
        return "Получено: " + message;
    }

    @Transactional
    @RequestMapping(value = "/send/hibernate/discussion/answer")
    public String discussHibernateTask(Model model, @RequestParam("jpa") String jpa) {

        String recommendation = "";
        switch (jpa) {
            case "jpaItself":
                recommendation = "Для работы с БД рекоммендуется спецификация JPA.";
                break;
            case "hibernate":
                recommendation = "Для работы с БД рекоммендуется реализация Hibernate.";
                break;
            default:
                recommendation = "";
                break;
        }
        model.addAttribute("recommendation", recommendation);
        return "llm/discussing/hibernate_llm_answer";
    }

    @Transactional
    @RequestMapping(value = "/send/pgsql/discussion/answer")
    public String discussPgsqlTask(Model model, @RequestParam("tool") String tool, @RequestParam("peculiarities") String peculiarities, @RequestParam("fk_constraint") String fk_constraint) {
        System.out.println("SERVLET");
        String toolDescription = "";
        System.out.println(tool + " " + peculiarities + " " + fk_constraint);
        switch (tool) {
            case "function":
                toolDescription = "Функции предназначены только для чтения данных. Применяются с SELECT.";
                break;
            case "trigger":
                toolDescription = "Триггеры выполняются автоматически при наступлении определенного события - INSERT, UPDATE в таблице и др. Меняют значения в таблицах.";
                break;
            case "storedProcedure":
                toolDescription = "Хранимые процедуры могут изменять значения в таблице. Применяются с CALL.";
                break;
            default:
                toolDescription = "";
                break;
        }

        String recommendation = "";
        System.out.println("PECULIARITY: " + peculiarities);
        for (String peculiarity : peculiarities.split(",")) {
            switch (peculiarity) {
                case "inheritance":
                    recommendation = "Рекоммендуется наследование - inheritance.\n";
                    break;
                case "recursive":
                    recommendation += "Возможны рекурсивные запросы - recursion.\n";
                    break;
                case "partition":
                    recommendation += "Целесообразно использовать инструмент partition by.\n";
                    break;
                case "groupby":
                    recommendation += "Целесообразно использовать group by.";
                    break;
                default:
                    recommendation = "";
                    break;
            }
        }
        System.out.println("RECOMMENDATION: " + recommendation);
        String constraintRecommendation = "";
        switch (fk_constraint) {
            case "high_level_of_dependency":
                constraintRecommendation = "Рекоммендуется ON DELETE/UPDATE  RESTRICT/CASCADE";
                break;
            case "low_level_of_dependency":
                constraintRecommendation = "Рекоммендуется ON DELETE/UPDATE  SET NULL/SET DEFAULT";
                break;
            default:
                constraintRecommendation = "";
                break;
        }

        model.addAttribute("toolDescription", toolDescription);
        model.addAttribute("recommendation", recommendation);
        model.addAttribute("constraintRecommendation", constraintRecommendation);
        return "llm/discussing/pgsql_llm_answer";
    }

    @Transactional
    @RequestMapping(value = "/send/mvc/discussion/answer")
    public String discussMvcTask(Model model, @RequestParam("view") String view) {

        String viewChoice = "";
        System.out.println(view);
        switch (view) {
            case "dynamic":
                viewChoice = "В качестве View рекомендуются jsp.";
                break;
            case "static":
                viewChoice = "В качестве View рекоммендуются html.";
                break;
            default:
                viewChoice = "";
                break;
        }
        model.addAttribute("viewChoice", viewChoice);
        return "llm/discussing/mvc_llm_answer";
    }


    @RequestMapping(value = "/tasks/delete/{uuid}", method = RequestMethod.GET)
    public String deleteTask(Model model, @PathVariable(name = "uuid") UUID uuid) {
        taskService.deleteTask(uuid);
        return showAllTasks(model);
    }

}
