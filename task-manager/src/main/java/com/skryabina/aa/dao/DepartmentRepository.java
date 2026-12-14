package com.skryabina.aa.taskmanager
.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.skryabina.aa.controller.Department;
@Repository
public interface DepartmentRepository  extends JpaRepository<Department, Integer> {
}
