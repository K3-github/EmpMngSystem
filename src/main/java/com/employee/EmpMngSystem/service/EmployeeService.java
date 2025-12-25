package com.employee.EmpMngSystem.service;

import com.employee.EmpMngSystem.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    Employee getEmployeeById(Long id);

    Employee updateEmployeeById(Long id, Employee employee);

    List<Employee> getAllEmployees();

    void deleteEmployeeById(Long id);
}
