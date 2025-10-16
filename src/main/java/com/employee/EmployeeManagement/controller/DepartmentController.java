package com.employee.EmployeeManagement.controller;


import com.employee.EmployeeManagement.model.Department;
import com.employee.EmployeeManagement.response.ApiResponse;
import com.employee.EmployeeManagement.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@CrossOrigin(origins = "*")

public class DepartmentController {

     @Autowired
    private DepartmentService departmentService;

    // CREATE
    @PostMapping
    public ResponseEntity<ApiResponse<Department>> createDepartment(@RequestBody Department department) {
        Department saved = departmentService.saveDepartment(department);
        ApiResponse<Department> response = new ApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                "Department created successfully",
                saved
        );
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<ApiResponse<List<Department>>> getAllDepartments() {
        List<Department> departments = departmentService.getAllDepartments();
        ApiResponse<List<Department>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Departments fetched successfully",
                departments
        );
        return ResponseEntity.ok(response);
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Department>> getDepartmentById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id)
                .map(department -> {
                    ApiResponse<Department> response = new ApiResponse<>(
                            true,
                            HttpStatus.OK.value(),
                            "Department found",
                            department
                    );
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    ApiResponse<Department> response = new ApiResponse<>(
                            false,
                            HttpStatus.NOT_FOUND.value(),
                            "Department not found",
                            null
                    );
                    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
                });
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Department>> updateDepartment(@PathVariable Long id, @RequestBody Department deptDetails) {
        return departmentService.getDepartmentById(id)
                .map(existing -> {
                    existing.setName(deptDetails.getName());
                    existing.setDescription(deptDetails.getDescription());
                    Department updated = departmentService.saveDepartment(existing);

                    ApiResponse<Department> response = new ApiResponse<>(
                            true,
                            HttpStatus.OK.value(),
                            "Department updated successfully",
                            updated
                    );
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    ApiResponse<Department> response = new ApiResponse<>(
                            false,
                            HttpStatus.NOT_FOUND.value(),
                            "Department not found",
                            null
                    );
                    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
                });
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteDepartment(@PathVariable Long id) {
        return departmentService.getDepartmentById(id)
                .map(department -> {
                    departmentService.deleteDepartment(id);
                    ApiResponse<Void> response = new ApiResponse<>(
                            true,
                            HttpStatus.OK.value(),
                            "Department deleted successfully",
                            null
                    );
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    ApiResponse<Void> response = new ApiResponse<>(
                            false,
                            HttpStatus.NOT_FOUND.value(),
                            "Department not found",
                            null
                    );
                    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
                });
    }
}

