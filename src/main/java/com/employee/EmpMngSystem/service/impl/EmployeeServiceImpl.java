package com.employee.EmpMngSystem.service.impl;

import com.employee.EmpMngSystem.entity.Employee;
import com.employee.EmpMngSystem.exception.ResourceNotFoundException;
import com.employee.EmpMngSystem.repository.EmployeeRepository;
import com.employee.EmpMngSystem.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Employee does not exist with Id"+ id));
    }

    @Override
    public Employee updateEmployeeById(Long id, Employee employee) {
        Employee employee1=employeeRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Employee does not exist with Id"+ id));
        employee1.setAddress(employee.getAddress());
        employee1.setEmail(employee.getEmail());
        return employeeRepository.save(employee1);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public void deleteEmployeeById(Long id) {
        employeeRepository
                .findById(id)
                        .orElseThrow(()-> new ResourceNotFoundException("Employee does not exist with Id"+ id));
        employeeRepository.deleteById(id);
    }
}
