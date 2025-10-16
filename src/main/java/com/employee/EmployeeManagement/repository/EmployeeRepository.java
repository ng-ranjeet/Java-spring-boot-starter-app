package com.employee.EmployeeManagement.repository;
import com.employee.EmployeeManagement.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Repository interface for database operations
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
