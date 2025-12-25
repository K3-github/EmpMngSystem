package com.employee.EmpMngSystem.controller;

import com.employee.EmpMngSystem.entity.Employee;
import com.employee.EmpMngSystem.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/create")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
        return ResponseEntity.ok(employeeService.createEmployee(employee));
    }

    @GetMapping("/{empId}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("empId") Long id){
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @PutMapping("/update/{empId}")
    public ResponseEntity<Employee> updateEmployeeById(@PathVariable("empId") Long id, @RequestBody Employee employee){
        return ResponseEntity.ok(employeeService.updateEmployeeById(id,employee));
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees(){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @DeleteMapping("/{empId}")
    public ResponseEntity<Map<String,Boolean>> deleteEmployeeById(@PathVariable("empId") Long id){
        employeeService.deleteEmployeeById(id);
        Map<String,Boolean> response=new HashMap<>();
        response.put("deleted",Boolean.TRUE);
        return ResponseEntity.ok(response);
    }
}
