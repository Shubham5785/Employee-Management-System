package com.EMS.EmployeeManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.EMS.EmployeeManagement.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
