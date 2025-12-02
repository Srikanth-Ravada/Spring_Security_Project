package com.example.SpringbootSecurity.controller;

import com.example.SpringbootSecurity.model.Employee;
import com.example.SpringbootSecurity.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/employees")
    public List<Employee> getEmployee(){
        return service.getEmployees();
    }

    @GetMapping("/employees/{id}")
    public Employee getEmployeeById(@PathVariable Long id){
        return service.getEmployeeById(id);
    }

    @PostMapping("/employees")
    public Employee createEmployee(@RequestBody Employee emp){
        return service.createEmployee(emp);
    }

    @PutMapping("/employees/{id}")
    public  Employee updateEmployee(@PathVariable Long id,@RequestBody Employee emp){
        return  service.updateEmployee(id,emp);
    }
    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable Long id){
        service.DeleteEmployee(id);
        return "Employee deleted";
    }

}
