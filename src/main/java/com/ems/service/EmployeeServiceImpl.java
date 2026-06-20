package com.ems.service;

import com.ems.dto.EmployeeDTO;
import com.ems.dto.EmployeeResponseDTO;
import com.ems.dto.PageResponse;
import com.ems.entity.Employee;
import com.ems.exception.ResourceNotFoundException;
import com.ems.mapper.EmployeeMapper;
import com.ems.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;
    private EmployeeMapper mapper;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, EmployeeMapper mapper) {
        this.employeeRepository = employeeRepository;
        this.mapper = mapper;
    }

    @Override
    public EmployeeResponseDTO saveEmployee(EmployeeDTO dto) {

        if (employeeRepository.existsByEmail(dto.getEmail())) {
            return null;
        }

        if (employeeRepository.existsByCompanyCode(dto.getCompanyCode())) {
            return null;
        }

        Employee emp = mapper.toEntity(dto);

        Employee saved = employeeRepository.save(emp);

        return mapper.toDTO(saved);
    }

    @Override
    public boolean deleteEmployee(Long id) {

        if (!employeeRepository.existsById(id)) {
            return false;
        }

        employeeRepository.deleteById(id); // hard delete

        return true;
    }

    @Override
    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id: " + id)
                );

        return mapper.toDTO(emp);
    }

    @Override
    public PageResponse<EmployeeResponseDTO> getAllEmployees(int pageNo, int pageSize, String sortBy, String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        Page<Employee> page = employeeRepository.findAll(pageable);

        List<Employee> employeeList = page.getContent();

        List<EmployeeResponseDTO> responseList = new ArrayList<>();

        for (Employee emp : employeeList) {

            EmployeeResponseDTO dto = mapper.toDTO(emp);

            responseList.add(dto);
        }

        // ✅ Set pagination details
        PageResponse<EmployeeResponseDTO> response = new PageResponse<>();
        response.setContent(responseList);
        response.setPageNo(page.getNumber());
        response.setPageSize(page.getSize());
        response.setTotalElements(page.getTotalElements());
        response.setTotalPages(page.getTotalPages());
        response.setLast(page.isLast());

        return response;
    }

    @Override
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeDTO dto) {

        // 1. Find employee by ID
        Employee emp = employeeRepository.findById(id).orElse(null);

        // 2. If not found
        if (emp == null) {
            return null;
        }

        // 3. Update fields
        emp.setFirstName(dto.getFirstName());
        emp.setLastName(dto.getLastName());
        emp.setEmail(dto.getEmail());
        emp.setSalary(dto.getSalary());
        emp.setDepartment(dto.getDepartment());
        emp.setCompanyCode(dto.getCompanyCode());

        // 4. Save updated data
        Employee updated = employeeRepository.save(emp);

        // 5. Convert to response DTO
        EmployeeResponseDTO response = mapper.toDTO(updated);

        return response;
    }


}
