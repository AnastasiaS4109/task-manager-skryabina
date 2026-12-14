package com.skryabina.aa.taskmanager
.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Around("execution(* com.com.skryabina.aa.taskmanager
*.*.*(..))")
    public Object allMethods(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        String methodName = proceedingJoinPoint.getSignature().toString();
        System.out.println("**Логируется метод " + methodName + ". Начало: ");
        Object result;
        try {
            result = proceedingJoinPoint.proceed();
        } catch (Throwable e) {
            System.out.println("**Поймано исключение " + e);
            throw e;
        }
        System.out.println( "**Залогирован метод " + methodName + ".");
        return result;
    }


    @Around("execution(public String showAllTasks(org.springframework.ui.Model))")
    public Object aroundShowAllTasksMethod(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        String methodName = proceedingJoinPoint.getSignature().toString();
        System.out.println("**Логируется составной метод " + methodName + ". Начало: ");
        Object result;
        try {
            result = proceedingJoinPoint.proceed();
        } catch (Throwable e) {
            System.out.println("**Поймано исключение " + e);
            throw e;
        }
        System.out.println("**Залогирован составной метод " + methodName + ".");
        return result;
    }


    @Around("execution(public String showAllTasksWithParameters(org.springframework.ui.Model,java.lang.String,java.lang.String,java.lang.String,java.lang.String))")
    public Object aroundShowAllTasksWithParametersMethod(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        String methodName = proceedingJoinPoint.getSignature().toString();
        System.out.println("**Логируется составной метод " + methodName + ". Начало: ");
        Object result;
        try {
            result = proceedingJoinPoint.proceed();
        } catch (Throwable e) {
            System.out.println("**Поймано исключение " + e);
            throw e;
        }
        System.out.println("**Залогирован составной метод " + methodName + ".");
        return result;
    }


    @Before("execution(public String openPriority())")
    public void beforeCreatingNewTaskMethodsChain() {
        System.out.println("**Логируется цепочка методов создания нового задания. Начало:");
    }
    @After("execution(public String saveTask(com.com.skryabina.aa.controller.Task, org.springframework.ui.Model))")
    public void afterCreatingNewTaskMethodsChain() {
        System.out.println("**Залогирована цепочка методов создания нового задания.");
    }


    @Before("execution(public String setTasksInfoInModel(org.springframework.ui.Model))")
    public void beforeSettingGeneralTaskInfo() {
        System.out.println("**Логируется получение общей информации по задачам. Начало:");
    }
    @After("execution(public String setFulfilledTasksInfoInModel(org.springframework.ui.Model))")
    public void afterSettingFulfilledTasksInfo() {
        System.out.println("**Залогировано получение информации по выполненным задачам.");
    }
    @After("execution(public String setUrgentTasksInfoInModel(org.springframework.ui.Model))")
    public void afterSettingUrgentTasksInfo() {
        System.out.println("**Залогировано получение информации по срочным задачам.");
    }
    @After("execution(public String setOverdueTasksInfoInModel(org.springframework.ui.Model))")
    public void afterSettingOverdueTasksInfo() {
        System.out.println("**Залогировано получение информации по просроченным задачам.");
    }


    @Before("execution(public org.springframework.web.servlet.ModelAndView showUpdateTaskPage(org.springframework.ui.Model, java.util.UUID))")
    public void beforeUpdatingTask() {
        System.out.println("**Логируется цепочка методов изменения задания. Начало:");
    }
    @After("execution(public String saveUpdatedTask(com.com.skryabina.aa.controller.Task, org.springframework.ui.Model, org.springframework.validation.BindingResult, org.springframework.web.servlet.ModelAndView, com.com.skryabina.aa.controller.TaskService,com.com.skryabina.aa.taskmanager
controller.Supplementary.TaskController))")
    public void afterUpdatingTask() {
        System.out.println("**Залогирована цепочка методов изменения задания.");
    }


    @Around("execution(public String deleteTask(org.springframework.ui.Model, java.util.UUID))")
    public Object deletingTask(ProceedingJoinPoint proceedingJoinPoint) throws Throwable{
        String methodName = proceedingJoinPoint.getSignature().toString();
        System.out.println("**Логируется составной метод " + methodName + ". Начало: ");
        Object result;
        try {
            result = proceedingJoinPoint.proceed();
        } catch (Throwable e) {
            System.out.println("**Поймано исключение " + e);
            throw e;
        }
        System.out.println("**Залогирован составной метод " + methodName + ".");
        return result;
    }


    @Before("execution(public String discussTask(org.springframework.ui.Model, java.util.UUID))")
    public void beforeDiscussing() {
        System.out.println("**Логируется цепочка методов обсуждения заданий. Начало:");
    }
    @After("execution(public String discussHibernateTask(org.springframework.ui.Model,java.lang.String))")
    public void afterDiscussingHibernateTask() {
        System.out.println("**Залогировано обсуждение заданий Hibernate.");
    }
    @After("execution(public String discussPgsqlTask(org.springframework.ui.Model,java.lang.String,java.lang.String,java.lang.String))")
    public void afterDiscussingPgsqlTask() {
        System.out.println("**Залогировано обсуждение заданий PGSQl.");
    }
    @After("execution(public String discussMvcTask(org.springframework.ui.Model,java.lang.String))")
    public void afterUDiscussingMvcTask() {
        System.out.println("**Залогировано обсуждение заданий MVC.");
    }

}
