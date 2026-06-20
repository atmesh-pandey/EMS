package com.ems.repository;

import com.ems.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);
//    boolean existsByPhone(String phone);
    boolean existsByCompanyCode(String companyCode);

    Employee findByEmail(String email);
    List<Employee> findByDepartment(String department);
}