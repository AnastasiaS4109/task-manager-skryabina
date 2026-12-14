package com.skryabina.aa.taskmanager.supplementary;


import org.springframework.stereotype.Component;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.ModelAndView;
import com.skryabina.aa.taskmanager.controller.TaskController;
import com.skryabina.aa.taskmanager.entity.Department;
import com.skryabina.aa.taskmanager.entity.Employee;
import com.skryabina.aa.taskmanager.entity.Task;
import com.skryabina.aa.taskmanager.service.TaskService;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

@Component
public class Supplementary {
    private ModelAndView modelAndView = new ModelAndView();

    public ModelAndView getModelAndView() {
        return modelAndView;
    }

    public void setModelAndView(ModelAndView modelAndView) {
        this.modelAndView = modelAndView;
    }

    public void fillInModelAndView(String attribute, Object object) {
        modelAndView.addObject(attribute, object);
    }


//    public void fillInLlmObjectTable(LlmObjectService llmObjectService) {
//        LlmObject llmObject1 = new LlmObject(1, "Здравствуйте! Что у Вас за вопрос?", "(Controller&Service&Dao&Entity)|CRUD", "Entity, Controller, Service,Dao - бизнес слои Hibernate для взаимодейсвия вэб-клиента и базы данных. CRUD-операции", "Controller получает HTTP-запрос с данными (имя, email), валидирует их и вызывает UserService для создания пользователя.\\n\n" +
//                " UserService - содержит бизнес-логику, использует UserDAO для обращения к БД.\n" +
//                "UserDAO выполняет CRUD-операции непосредственно  к БД.\n" +
//                "UserService возвращает результат операции.\n" +
//                "Controller возвращает пользователю результат CRUD-операций.");
//        LlmObject llmObject2 = new LlmObject(2, "Здравствуйте! Что у Вас за вопрос?", "(Controller&Service&Dao&Entity&(Возможность&((сокращения&кода)|оптимизации)))|CRUD", "Возможность сокращения кода в реализации бизнес-слоев Hibernate", "Стандартная реализация JPA - в каждом из четрех бизнес-слоев интерфейс и его имплементация. При использовании интерфейса JpaRepository/CrudRepository в Dao-слое достаточно только интерфейса-наследника");
//        LlmObject llmObject3 = new LlmObject(3, "Здравствуйте! Что у Вас за вопрос?", "GET|POST|PUT|DELETE|Endpoint|REST", "REST Api.Http-методы: GET, POST, PUT, DELETE, Endpoint", "GET — получение данных.POST — создание нового ресурса.PUT — полное обновление существующего ресурса.DELETE — удаление ресурса.Endpoint (эндпоинт). Это адрес, к которому вы обращаетесь из вэб-клиента к Контроллеру.");
//        LlmObject llmObject4 = new LlmObject(4, "Здравствуйте! Что у Вас за вопрос?", "(способы&тестирован&REST)|Rest|Api", "Способы тестирования Http-методов REST Api ", "Postman — популярный инструмент с графическим интерфейсом, позволяет создавать коллекции запросов, писать скрипты на JavaScript для автоматизации, генерировать документацию.\n");
//        LlmObject llmObject5 = new LlmObject(5, "Здравствуйте! Что у Вас за вопрос?", "(распростаняют&классы&слоя&нижестоящего&слоя)|CRUD", "Распростаняют ли классы и интерфейсы вышестояшщего бизнес-слоя интерфейсы и классы нижестоящего бизнес слоя? Например, распростаняет ли интерфейс EmployeeService интерфейс EmployeeDao и EmployeeServiceImpl интерфейс EmployeeDaoImpl? ", "Нет. Последующий бизнес-слои содержат лишь бин предыдущего бизнес-слоя: например, Controller содержит бин Service.");
//        llmObjectService.save(llmObject1);
//        llmObjectService.save(llmObject2);
//        llmObjectService.save(llmObject3);
//        llmObjectService.save(llmObject4);
//        llmObjectService.save(llmObject5);
//    }

    public List<String> getNamesOfExistingTasks(TaskService taskService) {
        return taskService.getAllTasks().stream().map(Task::getName).toList();
    }

    public List<String> getDescriptionsOfExistingTasks(TaskService taskService) {
        return taskService.getAllTasks().stream().map(Task::getDescription).toList();
    }

    public Task.CATEGORIES setCategory(String name, String description, Task.CATEGORIES category) {
        if (name != null && description != null)
            if ((name.contains("Hibernate") || description.contains("Hibernate")) && (name.contains("AOP") || description.contains("AOP")) && (name.contains("REST") || description.contains("REST")) || (name.contains("Spring Security") || description.contains("Spring Security")) || (name.contains("JPA") || description.contains("JPA")) && (name.contains("Actuator") || description.contains("Actuator"))) {
                category = Task.CATEGORIES.SPRING_BOOT;
                System.out.println("SPRING_BOOT");
            } else if ((name.contains("View") || description.contains("View")) || (name.contains("Model") || description.contains("Model")) || (name.contains("Container") || description.contains("Container"))) {
                category = Task.CATEGORIES.MVC;
            } else if ((name.contains("Session") || description.contains("Session")) || (name.contains("Transaction") || description.contains("Transaction")) || (name.contains("One_To_Many") || description.contains("One_To_Many")) || (name.contains("CASCADE") || description.contains("CASCADE"))) {
                category = Task.CATEGORIES.HIBERNATE;
            } else if ((name.contains("Indexes") || description.contains("Indexes")) || (name.contains("JSON") || description.contains("JSON")) || (name.contains("triggers") || description.contains("triggers"))) {
                category = Task.CATEGORIES.POSTGRE_SQL;
            }
        return category;
    }


    public void fillInModelWithDepartments(Model model, Set<Department> departmentSet) {
        if (!departmentSet.isEmpty()) {
            System.out.println("SORTED: " + departmentSet);
            model.addAttribute("setOfDepartments", departmentSet);
        }
    }

    public void fillInModelWithEmployees(Model model, String attributeName, Set<Employee> employeeSet) {
        if (!employeeSet.isEmpty()) {
            model.addAttribute(attributeName, employeeSet);
        }
    }

    public void fillInModelWithTasks(Model model, String attributeName, Set<Task> taskList) {
        if (!taskList.isEmpty()) {
            System.out.println("SORTED: " + taskList);
            model.addAttribute(attributeName, taskList);
        }
    }

    public void fillInModelAndViewWithTasks(String attributeName, List<Task> taskList) {
        if (!taskList.isEmpty()) {

            modelAndView.getModelMap().addAttribute(attributeName, taskList);
        }
    }

    public void fillInModelAndViewWithDepartments(Set<Department> departmentSet) {
        if (!departmentSet.isEmpty()) {
            System.out.println("SORTED: " + departmentSet);
            modelAndView.getModelMap().addAttribute("setOfDepartments", departmentSet);
        }
    }

    public void fillInModelAndViewWithEmployees(String attributeName, Set<Employee> employeeSet) {
        if (!employeeSet.isEmpty()) {
            employeeSet = new TreeSet(Comparator.comparing((Employee::getId)));
            System.out.println("SORTED: " + employeeSet);
            modelAndView.getModelMap().addAttribute(attributeName, employeeSet);
        }
    }

    public void fillInModel(Model model, String attribute, Object object) {
        model.addAttribute(attribute, object);
    }

    public void fillInModelWithEntityObject(Model model, Object entity) {
        String[] classNameArray = entity.getClass().getName().split("\\.");
        System.out.println("LENGTH: " + classNameArray.length);
        int index = classNameArray.length - 1;
        String className = classNameArray[index];
        System.out.println("CLASSNAME___new Task" + className);
        switch (className) {
            case ("Task"): {
                model.addAttribute("task", entity);
                break;
            }
            case ("Department"): {
                model.addAttribute("department", entity);
                break;
            }
            case ("Employee"): {
                model.addAttribute("employee", entity);
                break;
            }
            case ("EmpInformation"): {
                model.addAttribute("empinformation", entity);
                break;
            }
            case ("Llm"): {
                model.addAttribute("llm", entity);
                break;
            }
        }
    }

    public void fillInCollections(Model model) {
        model.addAttribute("priorities", Task.getPrioritiesForDao());
        System.out.println(Task.getPrioritiesForDao());
        model.addAttribute("states", Task.getStatesForDao());
        model.addAttribute("categories", Task.getCategoriesForDao());
    }

    public String saveUpdatedTask(Task task, Model model, BindingResult result, TaskService taskService, TaskController taskController) {
        System.out.println("TASKS_SAVE_NAME_UPDATED: " + task.getName() + "  " + task);
        if (result.hasErrors()) {
            result.getAllErrors().forEach(e -> System.out.println(e));
            fillInCollections(model);
            return "update_task/update_task";
        }
        if (task.getName() == null)
            task = (Task) (modelAndView.getModelMap().get("new_task"));
        System.out.println("TASK_NEW " + task);
        System.out.println("TASK_PRIORITY " + task.getPriority());
        if (!task.getCategory().equals(Task.CATEGORIES.SPRING_BOOT.toString()))
            task.setCode("*");
        taskService.saveTask(task);
        System.out.println("SAVED");
        return taskController.showAllTasks(model);
    }

    public String  modifyMedicalDepartment(String medicalDepartment){
return null;
    }


}

