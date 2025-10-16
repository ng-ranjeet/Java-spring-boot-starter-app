package com.employee.EmployeeManagement.repository;

import com.employee.EmployeeManagement.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartMentRepository extends JpaRepository<Department, Long> {
}
