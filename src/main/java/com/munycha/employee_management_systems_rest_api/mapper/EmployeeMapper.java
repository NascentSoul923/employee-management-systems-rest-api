package com.munycha.employee_management_systems_rest_api.mapper;

import com.munycha.employee_management_systems_rest_api.dto.EmployeeDTO;
import com.munycha.employee_management_systems_rest_api.entity.Employee;

public class EmployeeMapper {

    public static EmployeeDTO toDto(Employee employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        return dto;
    }

    public static Employee toEntity(EmployeeDTO dto) {
        Employee employee = new Employee();
        employee.setId(dto.getId());
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        return employee;
    }
}

