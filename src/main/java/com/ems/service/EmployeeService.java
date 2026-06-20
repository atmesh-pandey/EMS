package com.ems.service;

import com.ems.dto.EmployeeDTO;
import com.ems.dto.EmployeeResponseDTO;
import com.ems.dto.PageResponse;
import jakarta.validation.Valid;

import java.util.List;

public interface EmployeeService {
    EmployeeResponseDTO saveEmployee(EmployeeDTO dto);

    boolean deleteEmployee(Long id);

    EmployeeResponseDTO getEmployeeById(Long id);

    PageResponse<EmployeeResponseDTO> getAllEmployees(int pageNo, int pageSize, String sortBy, String sortDir);

    EmployeeResponseDTO updateEmployee(Long id, EmployeeDTO dto);
}
