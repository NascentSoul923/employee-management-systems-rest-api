package com.munycha.employee_management_systems_rest_api.service;

import com.munycha.employee_management_systems_rest_api.dto.EmployeeDTO;
import com.munycha.employee_management_systems_rest_api.entity.Employee;
import com.munycha.employee_management_systems_rest_api.exception.ResourceNotFoundException;
import com.munycha.employee_management_systems_rest_api.mapper.EmployeeMapper;
import com.munycha.employee_management_systems_rest_api.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // CREATE
    @Override
    @Transactional
    public EmployeeDTO save(EmployeeDTO employeeDTO) {
        Employee employee = EmployeeMapper.toEntity(employeeDTO);
        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.toDto(savedEmployee);
    }

    // READ by ID
    @Override
    @Transactional
    public EmployeeDTO findById(Integer id) {
        return employeeRepository.findById(id)
                .map(EmployeeMapper::toDto)
                .orElseThrow(()-> new ResourceNotFoundException("Employee with id: "+id+"is not found!!!"));
    }

    // READ all
    @Override
    @Transactional
    public List<EmployeeDTO> findAll() {
        return employeeRepository.findAll()
                .stream()
                .map(EmployeeMapper::toDto)
                .collect(Collectors.toList());
    }

    // UPDATE
    @Override
    @Transactional
    public EmployeeDTO update(EmployeeDTO employeeDTO, Integer id) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    employee.setFirstName(employeeDTO.getFirstName());
                    employee.setLastName(employeeDTO.getLastName());
                    employee.setEmail(employeeDTO.getEmail());
                    Employee updatedEmployee = employeeRepository.save(employee);
                    return EmployeeMapper.toDto(updatedEmployee);
                })
                .orElseThrow(()->new ResourceNotFoundException("Employee with id: "+id+"is not found!!!")); // return null if not found
    }

    // DELETE
    @Override
    @Transactional
    public boolean delete(Integer id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
            return true;  // deletion succeeded
        } else {
            return false; // employee not found
        }
    }
}
