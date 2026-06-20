package com.ems.mapper;

import com.ems.dto.EmployeeDTO;
import com.ems.dto.EmployeeResponseDTO;
import com.ems.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeDTO dto) {
        Employee emp = new Employee();
        emp.setFirstName(dto.getFirstName());
        emp.setLastName(dto.getLastName());
        emp.setEmail(dto.getEmail());
        emp.setSalary(dto.getSalary());
        emp.setDepartment(dto.getDepartment());
        emp.setCompanyCode(dto.getCompanyCode());
        return emp;
    }

    public EmployeeResponseDTO toDTO(Employee emp) {
        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        dto.setId(emp.getId());
        dto.setFirstName(emp.getFirstName());
        dto.setLastName(emp.getLastName());
        dto.setEmail(emp.getEmail());
        dto.setSalary(emp.getSalary());
        dto.setDepartment(emp.getDepartment());
        dto.setCompanyCode(emp.getCompanyCode());
        return dto;
    }
}