package com.skryabina.aa.taskmanager
.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;
import com.skryabina.aa.controller.EmpInformation;

@Repository
public interface EmpInformationRepository extends JpaRepository<EmpInformation, Integer> {

    @Query(value = "SELECT  empinformation.id, empinformation.employee_id, empinformation.date_of_birth, empinformation.citizenship,empinformation.address, empinformation.salary FROM empinformation join employee on empinformation.id = employee.information_id where employee.id= :employee_id", nativeQuery = true)
    public EmpInformation getEmpInformationOfEmployee(@RequestParam("employee_id") int employee_id);
    @Query(value = "SELECT * FROM empinformation where employee_id=?", nativeQuery = true)
    public EmpInformation getEmpInformationOfEmployee1(@RequestParam("employeeId") String employeeId);

}



