package com.skryabina.aa.taskmanager
.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;
import com.skryabina.aa.controller.Employee;

import java.util.Set;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    @Query(value = "SELECT * FROM employee WHERE department_id= :dep_id", nativeQuery = true)
    public Set<Employee> getEmployeesOfDepartment(@RequestParam("department_id") int dep_id);


    @Modifying
    @Query(value = "UPDATE employee SET name= :name, middle_name= :middleName,  surname= :surname,position=:position,department=:department  where id=:id", nativeQuery = true)
    public void updateEmployee(@RequestParam("id") int id, @RequestParam("name") String name,@RequestParam("middleName") String middleName,@RequestParam("surname") String surname,@RequestParam("position") String position,@RequestParam("department") String department);

}



