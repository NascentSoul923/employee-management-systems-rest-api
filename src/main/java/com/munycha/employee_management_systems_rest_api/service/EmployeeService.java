package com.munycha.employee_management_systems_rest_api.service;

import com.munycha.employee_management_systems_rest_api.dto.EmployeeDTO;


import java.util.List;

public interface EmployeeService {
    EmployeeDTO save(EmployeeDTO employeeDTO);
    EmployeeDTO findById(Integer id);
    List<EmployeeDTO> findAll();
    EmployeeDTO update(EmployeeDTO employeeDTO,Integer id);
    boolean delete(Integer id);

}
