package com.eddy.spring_api.service.impl;

import com.eddy.spring_api.dto.EmployeeDto;
import com.eddy.spring_api.entity.Employee;
import com.eddy.spring_api.exception.ResourceNotFoundException;
import com.eddy.spring_api.mapper.EmployeeMapper;
import com.eddy.spring_api.repository.EmployeeRepository;
import com.eddy.spring_api.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + employeeId));
        return EmployeeMapper.mapToEmployeeDto(employee);
    }
}
