package com.employee.EmployeeManagement.controller;

import com.employee.EmployeeManagement.model.Employee;
import com.employee.EmployeeManagement.response.ApiResponse;
import com.employee.EmployeeManagement.service.EmployeeService;
import com.employee.EmployeeManagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    // CREATE
    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> createEmployee(@RequestBody Employee employee) {
        Employee saved = employeeRepository.save(employee);
        ApiResponse<Employee> response = new ApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                "Employee created successfully",
                saved
        );
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<ApiResponse<List<Employee>>> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        ApiResponse<List<Employee>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Employees fetched successfully",
                employees
        );
        return ResponseEntity.ok(response);
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> getEmployeeById(@PathVariable Long id) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    ApiResponse<Employee> response = new ApiResponse<>(
                            true,
                            HttpStatus.OK.value(),
                            "Employee found",
                            employee
                    );
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    ApiResponse<Employee> response = new ApiResponse<>(
                            false,
                            HttpStatus.NOT_FOUND.value(),
                            "Employee not found",
                            null
                    );
                    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
                });
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> updateEmployee(@PathVariable Long id, @RequestBody Employee employeeDetails) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    employee.setName(employeeDetails.getName());
                    employee.setDepartment(employeeDetails.getDepartment());
                    Employee updated = employeeRepository.save(employee);

                    ApiResponse<Employee> response = new ApiResponse<>(
                            true,
                            HttpStatus.OK.value(),
                            "Employee updated successfully",
                            updated
                    );
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    ApiResponse<Employee> response = new ApiResponse<>(
                            false,
                            HttpStatus.NOT_FOUND.value(),
                            "Employee not found",
                            null
                    );
                    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
                });
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(@PathVariable Long id) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    employeeRepository.delete(employee);
                    ApiResponse<Void> response = new ApiResponse<>(
                            true,
                            HttpStatus.OK.value(),
                            "Employee deleted successfully",
                            null
                    );
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    ApiResponse<Void> response = new ApiResponse<>(
                            false,
                            HttpStatus.NOT_FOUND.value(),
                            "Employee not found",
                            null
                    );
                    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
                });
    }
}