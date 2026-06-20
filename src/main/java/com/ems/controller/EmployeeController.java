package com.ems.controller;

import com.ems.dto.*;
import com.ems.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/save")
    public ResponseEntity<APIResponse<EmployeeResponseDTO>> createEmployee(
            @Valid @RequestBody EmployeeDTO dto) {

        EmployeeResponseDTO employee = employeeService.saveEmployee(dto);

        if (employee == null) {
            APIResponse<EmployeeResponseDTO> errorResponse = new APIResponse<>();
            errorResponse.setMessage("Email already exists");
            errorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
            errorResponse.setData(null);

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }

        APIResponse<EmployeeResponseDTO> response = new APIResponse<>();
        response.setMessage("Employee created successfully");
        response.setStatus(HttpStatus.CREATED.value());
        response.setData(employee);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<Void>> deleteEmployee(@PathVariable Long id) {

        boolean isDeleted = employeeService.deleteEmployee(id);

        if (!isDeleted) {
            APIResponse<Void> errorResponse = new APIResponse<>();
            errorResponse.setMessage("Employee not found");
            errorResponse.setStatus(HttpStatus.NOT_FOUND.value());
            errorResponse.setData(null);

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }

        APIResponse<Void> response = new APIResponse<>();
        response.setMessage("Employee deleted successfully");
        response.setStatus(HttpStatus.OK.value());
        response.setData(null);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<EmployeeResponseDTO>> getEmployeeById(
            @PathVariable Long id) {

        EmployeeResponseDTO employee = employeeService.getEmployeeById(id);

        if (employee == null) {
            APIResponse<EmployeeResponseDTO> errorResponse = new APIResponse<>();
            errorResponse.setMessage("Employee not found");
            errorResponse.setStatus(HttpStatus.NOT_FOUND.value());
            errorResponse.setData(null);

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }

        APIResponse<EmployeeResponseDTO> response = new APIResponse<>();
        response.setMessage("Employee fetched successfully");
        response.setStatus(HttpStatus.OK.value());
        response.setData(employee);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/get-all")
    public ResponseEntity<APIResponse<PageResponse<EmployeeResponseDTO>>> getAllEmployees(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "5", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
    ) {

        PageResponse<EmployeeResponseDTO> employees = employeeService.getAllEmployees(pageNo, pageSize,sortBy, sortDir);

        if (employees == null || employees.getContent().isEmpty()) {
            APIResponse<PageResponse<EmployeeResponseDTO>> errorResponse = new APIResponse<>();
            errorResponse.setMessage("No employees found");
            errorResponse.setStatus(HttpStatus.NOT_FOUND.value());
            errorResponse.setData(null);

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }

        APIResponse<PageResponse<EmployeeResponseDTO>> response = new APIResponse<>();
        response.setMessage("Employees fetched successfully");
        response.setStatus(HttpStatus.OK.value());
        response.setData(employees);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<EmployeeResponseDTO>> updateEmployee(
            @RequestParam Long id,
            @Valid @RequestBody EmployeeDTO dto) {

        EmployeeResponseDTO employee = employeeService.updateEmployee(id, dto);

        if (employee == null) {
            APIResponse<EmployeeResponseDTO> errorResponse = new APIResponse<>();
            errorResponse.setMessage("Employee not found");
            errorResponse.setStatus(HttpStatus.NOT_FOUND.value());
            errorResponse.setData(null);

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }

        APIResponse<EmployeeResponseDTO> response = new APIResponse<>();
        response.setMessage("Employee updated successfully");
        response.setStatus(HttpStatus.OK.value());
        response.setData(employee);

        return ResponseEntity.ok(response);
    }
}
