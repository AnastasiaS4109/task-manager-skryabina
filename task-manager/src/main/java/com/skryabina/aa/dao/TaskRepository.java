package com.skryabina.aa.taskmanager
.dao;


import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;
import com.skryabina.aa.controller.Task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskRepository extends CrudRepository<Task, UUID> {

     @Query(value = " SELECT uuid, code, name, description, priority, status, creation_date, term, category FROM task WHERE(:prioritySel='' OR priority = :prioritySel) AND (:statusSel='' OR status = :statusSel) AND (:nameInput='' OR name LIKE CONCAT('%', :nameInput, '%'))AND (:descriptionInput='' OR description LIKE CONCAT('%', :descriptionInput, '%'))", nativeQuery = true)
    public List<Task> findAllTasksByNameDescPriorityStatus(@RequestParam("nameInput") String nameInput, @RequestParam("descriptionInput") String descriptionInput, @RequestParam("priority") String prioritySel, @RequestParam("status") String statusSel);

    @Query(value = "SELECT * FROM task WHERE status = 'Готово' ", nativeQuery = true)
    public List<Task> findFulfilledTasksByStatus();

    @Query(value = "SELECT * FROM task WHERE ((term < CURRENT_DATE)and(status='Ожидает'or status='В работе'))", nativeQuery = true)
    public List<Task> findOverdueTasksByDate();

    @Query(value = "SELECT * FROM task WHERE (((term >= CURRENT_DATE) and (term < (CURRENT_DATE+6)))and((status='Ожидает')or(status='В работе')))", nativeQuery = true)
    public List<Task> findUrgentTasksByDate();

    @Override
    Optional<Task> findById(UUID uuid);

    @Query(value = "SELECT * FROM task WHERE (((term >= CURRENT_DATE) and (term < (CURRENT_DATE+6)))and((status='Ожидает')or(status='В работе')))", nativeQuery = true)
    public List<Task> findTasksOfAnEmployee(int id);

}
