package com.example.SpringbootSecurity.service;

import com.example.SpringbootSecurity.exception.EmployeeNotFoundException;
import com.example.SpringbootSecurity.model.Employee;
import com.example.SpringbootSecurity.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo repo;

    public List<Employee> getEmployees(){
        return repo.findAll();
    }
    public Employee getEmployeeById(Long id){
        return repo.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Book not Found"));
    }
    public Employee createEmployee(Employee emp){
        return repo.save(emp);
    }
    public Employee updateEmployee(Long id, Employee updated){
        Employee existing=getEmployeeById(id);
        existing.setName(updated.getName());
        existing.setDepartment(updated.getDepartment());
        existing.setExperience(updated.getExperience());
        return repo.save(existing);
    }
    public void DeleteEmployee(Long id){
        repo.deleteById(id);
    }
}
