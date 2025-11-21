package com.karandemo1.EmployeeManagementAPI.controller;

import com.karandemo1.EmployeeManagementAPI.entity.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("employee")
public class EmployeeController {

    private Map<Long, Employee> employee = new HashMap<>();

    @GetMapping
    public List<Employee> getAll() {
        return new ArrayList<>(employee.values());
    }

    @PostMapping
    public boolean createEntry(@RequestBody Employee newEmployee) {
        employee.put(newEmployee.getId(),newEmployee);
        return true;
    }

    @GetMapping("id/{employeeId}")
    public Employee getEmployeeById(@PathVariable Long employeeId){
        return employee.get(employeeId);
    }

    @DeleteMapping("id/{employeeId}")
    public Employee deleteEmployeeById(@PathVariable Long employeeId){
        return employee.remove(employeeId);
    }

    @PutMapping("id/{employeeId}")
    public Employee updateEmployeeById(@PathVariable Long employeeId,@RequestBody Employee employeeList ){
        return employee.put(employeeId,employeeList);
    }
}
