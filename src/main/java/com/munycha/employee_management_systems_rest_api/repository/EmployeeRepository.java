package com.munycha.employee_management_systems_rest_api.repository;

import com.munycha.employee_management_systems_rest_api.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
}
